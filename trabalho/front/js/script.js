const API = 'http://localhost:8080/veiculos'

/*----------------------------------------------------------------------------------------------*/
function adicionarAcessorio(nome = "") {
    const div = document.getElementById("lista-acessorios");

    const input = document.createElement("input");
    input.type = "text";
    input.value = nome;
    input.placeholder = "Acessório";

    div.appendChild(input);
    div.appendChild(document.createElement("br"));
}

function pegarAcessorios() {
    const inputs = document.querySelectorAll("#lista-acessorios input");

    const lista = [];

    inputs.forEach(input => {
        if (input.value.trim() !== "") {
            lista.push({ nome: input.value });
        }
    });

    return lista;
}

/*----------------------------------------------------------------------------------------------*/

function cadastrar(){
    const id = document.getElementById("id").value;
    const modelo = document.getElementById("modelo").value;
    const anoFabricacao = document.getElementById("anoFabricacao").value;
    const placa = document.getElementById("placa").value;

    const veiculo = {
	id: id ? parseInt(id) : null,
        modelo: modelo,
	anoFabricacao: anoFabricacao ? parseInt(anoFabricacao) : null
        placa: placa,
        acessorioEntity: pegarAcessorios()
    };

    let metodo = "POST";
    let url = API;

    if (id) {
        metodo = "PUT";
        url = `${API}/${id}`;
    }

    fetch(url, {
        method: metodo,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(veiculo)
    })
    .then(() => {
        limparFormulario();
        listar();
    });
}

/*----------------------------------------------------------------------------------------------*/

function listar() {
    fetch(API)
    .then(res => res.json())
    .then(dados => {
        const div = document.getElementById("lista-veiculos");
        div.innerHTML = "";

        dados.forEach(v => {
            const veiculoHTML = document.createElement("div");

            let acessorios = "";
            if (v.acessorioEntity) {
                acessorios = v.acessorioEntity.map(a => a.nome).join(", ");
            }

            veiculoHTML.innerHTML = `
                <b>${v.modelo}</b> (${v.anoFabricacao}) - ${v.placa}
                Acessórios: ${acessorios} <br>
                <button onclick="editar(${v.id})">Editar</button>
                <button onclick="deletar(${v.id})">Deletar</button>
                <hr>
            `;

            div.appendChild(veiculoHTML);
        });
    });
}

/*----------------------------------------------------------------------------------------------*/

function deletar(id) {
    fetch(`${API}/${id}`, {
        method: "DELETE"
    })
    .then(() => listar());
}

/*----------------------------------------------------------------------------------------------*/

function editar(id) {
    fetch(`${API}/${id}`)
    .then(res => res.json())
    .then(v => {
        document.getElementById("id").value = v.id;
        document.getElementById("modelo").value = v.modelo;
        document.getElementById("anoFabricacao").value = v.anoFabricacao;
	document.getElementById("placa").value = v.placa;

        const div = document.getElementById("lista-acessorios");
        div.innerHTML = "";

        if (v.acessorioEntity) {
            v.acessorioEntity.forEach(a => {
                adicionarAcessorio(a.nome);
            });
        }
    });
}

/*----------------------------------------------------------------------------------------------*/

function limparFormulario() {
    document.getElementById("id").value = "";
    document.getElementById("modelo").value = "";
    document.getElementById("anoFabricacao").value = "";
    document.getElementById("placa").value = "";
    document.getElementById("lista-acessorios").innerHTML = "";
}

/*----------------------------------------------------------------------------------------------*/

window.onload = listar;