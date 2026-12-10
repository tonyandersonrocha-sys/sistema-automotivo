const API = "/api";
let marcas = [], modelos = [], veiculos = [], editingId = null;
const $ = id => document.getElementById(id);
const money = value => Number(value).toLocaleString("pt-BR",{style:"currency",currency:"BRL"});
const statusName = value => ({DISPONIVEL:"Disponível",VENDIDO:"Vendido",DESCONTINUADO:"Descontinuado"}[value] || value);

async function request(path, options={}) {
  const response = await fetch(API + path, {
    headers: {"Content-Type":"application/json", ...(options.headers || {})},
    ...options
  });
  if (!response.ok) {
    let message = "Não foi possível concluir a operação.";
    try { const data = await response.json(); message = data.detail || data.message || data.error || message; } catch {}
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}
function notify(text, error=false) {
  $("message").textContent = text;
  $("message").className = "message " + (error ? "error" : "success");
}
async function loadAll() {
  try {
    [marcas, modelos, veiculos] = await Promise.all([
      request("/marcas"), request("/modelos"), request("/veiculos")
    ]);
    $("connection").textContent = "● API conectada";
    $("connection").className = "connection ok";
    renderBrands(); renderModels(); renderVehicleOptions(); renderVehicles(veiculos);
  } catch (error) {
    $("connection").textContent = "● API indisponível";
    $("connection").className = "connection bad";
    notify("Não foi possível carregar os dados. Confira se a aplicação Java está em execução.", true);
  }
}
function renderBrands() {
  $("brandList").innerHTML = marcas.map(m=>`<li>${escapeHtml(m.nome)}</li>`).join("") || "<li>Nenhuma marca cadastrada.</li>";
  const options = marcas.map(m=>`<option value="${m.id}">${escapeHtml(m.nome)}</option>`).join("");
  $("modelBrand").innerHTML = '<option value="">Selecione</option>'+options;
  $("filterBrand").innerHTML = '<option value="">Todas</option>'+options;
}
function renderModels() {
  $("modelList").innerHTML = modelos.map(m=>`<li>${escapeHtml(m.nome)} <span class="muted">— ${escapeHtml(m.marca.nome)}</span></li>`).join("") || "<li>Nenhum modelo cadastrado.</li>";
}
function renderVehicleOptions() {
  $("vehicleModel").innerHTML = '<option value="">Selecione um modelo</option>' +
    modelos.map(m=>`<option value="${m.id}">${escapeHtml(m.marca.nome)} ${escapeHtml(m.nome)}</option>`).join("");
  updateFilterModels();
}
function updateFilterModels() {
  const brandId = $("filterBrand").value;
  const filtered = brandId ? modelos.filter(m=>String(m.marca.id)===brandId) : modelos;
  $("filterModel").innerHTML = '<option value="">Todos</option>' +
    filtered.map(m=>`<option value="${m.id}">${escapeHtml(m.nome)}</option>`).join("");
}
function renderVehicles(list) {
  $("vehicleCount").textContent = `${list.length} veículo(s)`;
  $("vehicleRows").innerHTML = list.map(v=>`
    <tr>
      <td><strong>${escapeHtml(v.modelo.marca.nome)} ${escapeHtml(v.modelo.nome)}</strong><span class="muted">${v.anoFabricacao} · ${escapeHtml(v.cor)}</span></td>
      <td>${v.anoFabricacao}</td><td>${escapeHtml(v.cor)}</td><td>${money(v.preco)}</td>
      <td>${Number(v.quilometragem).toLocaleString("pt-BR")} km</td>
      <td><span class="status ${v.status}">${statusName(v.status)}</span></td>
      <td><div class="actions"><button type="button" onclick="editVehicle(${v.id})">Editar</button><button type="button" class="delete" onclick="deleteVehicle(${v.id})">Excluir</button></div></td>
    </tr>`).join("") || '<tr><td colspan="7" class="empty">Nenhum veículo encontrado.</td></tr>';
}
function escapeHtml(value) {
  return String(value ?? "").replace(/[&<>"']/g, c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
}
$("brandForm").addEventListener("submit", async e=>{
  e.preventDefault();
  try { await request("/marcas",{method:"POST",body:JSON.stringify({nome:$("brandName").value.trim()})}); $("brandForm").reset(); await loadAll(); notify("Marca cadastrada com sucesso."); }
  catch(err){notify(err.message,true);}
});
$("modelForm").addEventListener("submit", async e=>{
  e.preventDefault();
  try { await request("/modelos",{method:"POST",body:JSON.stringify({nome:$("modelName").value.trim(),marca:{id:Number($("modelBrand").value)}})}); $("modelForm").reset(); await loadAll(); notify("Modelo cadastrado com sucesso."); }
  catch(err){notify(err.message,true);}
});
$("vehicleForm").addEventListener("submit", async e=>{
  e.preventDefault();
  const payload = {
    modelo:{id:Number($("vehicleModel").value)},
    anoFabricacao:Number($("year").value),
    cor:$("color").value.trim(),
    preco:Number($("price").value),
    quilometragem:Number($("mileage").value),
    status:$("status").value
  };
  try {
    if(editingId) await request(`/veiculos/${editingId}`,{method:"PUT",body:JSON.stringify(payload)});
    else await request("/veiculos",{method:"POST",body:JSON.stringify(payload)});
    resetVehicleForm(); await loadAll(); notify(editingId ? "Veículo atualizado." : "Veículo cadastrado com sucesso.");
  } catch(err){notify(err.message,true);}
});
function editVehicle(id) {
  const v = veiculos.find(item=>item.id===id); if(!v) return;
  editingId=id; $("vehicleFormTitle").textContent="Editar veículo";
  $("vehicleModel").value=v.modelo.id; $("year").value=v.anoFabricacao; $("color").value=v.cor;
  $("price").value=v.preco; $("mileage").value=v.quilometragem; $("status").value=v.status;
  $("saveVehicle").textContent="Salvar alterações"; $("cancelEdit").classList.remove("hidden");
  $("vehicleFormTitle").scrollIntoView({behavior:"smooth",block:"center"});
}
function resetVehicleForm() {
  editingId=null; $("vehicleForm").reset(); $("vehicleFormTitle").textContent="Cadastrar veículo";
  $("saveVehicle").textContent="Cadastrar veículo"; $("cancelEdit").classList.add("hidden");
}
$("cancelEdit").addEventListener("click",resetVehicleForm);
async function deleteVehicle(id) {
  if(!confirm("Confirma a exclusão deste veículo?")) return;
  try { await request(`/veiculos/${id}`,{method:"DELETE"}); await loadAll(); notify("Veículo excluído."); }
  catch(err){notify(err.message,true);}
}
async function applyFilters() {
  const params = new URLSearchParams();
  const fields = {marcaId:"filterBrand",modeloId:"filterModel",ano:"filterYear",status:"filterStatus",precoMin:"filterMin",precoMax:"filterMax"};
  for(const [param,id] of Object.entries(fields)) if($(id).value) params.set(param,$(id).value);
  try { const result=await request("/veiculos"+(params.size?"?"+params.toString():"")); renderVehicles(result); }
  catch(err){notify(err.message,true);}
}
["filterBrand","filterModel","filterYear","filterStatus","filterMin","filterMax"].forEach(id=>{
  $(id).addEventListener(id==="filterYear"||id==="filterMin"||id==="filterMax"?"change":"change",()=>{
    if(id==="filterBrand") updateFilterModels();
    applyFilters();
  });
});
$("clearFilters").addEventListener("click",()=>{
  ["filterBrand","filterModel","filterYear","filterMin","filterMax","filterStatus"].forEach(id=>$(id).value="");
  updateFilterModels(); applyFilters();
});
loadAll();
