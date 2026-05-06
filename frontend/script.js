const API = "http://localhost:8080/projetos";

async function listar() {
  try {
        const res = await fetch(API);
        const dados = await res.json();
        const grid = document.getElementById("tabelaProjetos");
        grid.innerHTML = "";
        dados.forEach((p) => {
        grid.innerHTML += `
        <tr>
        <td>${p.id}</td>
        <td>${p.descricao}</td>
        <td>${new Date(p.dataInicio).toLocaleDateString("pt-BR")}</td>
        <td>${new Date(p.dataFim).toLocaleDateString("pt-BR")}</td>
        </tr>`;
            });
    } catch (e) {
        console.error(e);
    }
}

document.getElementById("projetoForm").addEventListener("submit", async (e) => {
  e.preventDefault();
  const obj = {
    descricao: document.getElementById("descricao").value,
    dataInicio: document.getElementById("dataInicio").value,
    dataFim: document.getElementById("dataFim").value,
  };

  try {
    const res = await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(obj),
    });
    if (res.ok) {
      document.getElementById("projetoForm").reset();
      listar();
    }
  } catch (e) {
    console.error(e);
  }
});

listar();
