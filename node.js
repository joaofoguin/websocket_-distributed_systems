const WebSocket = require("ws");

const wss = new WebSocket.Server({ port: 8080 });

let clients = [];

wss.on("connection", (ws) => {

  console.log("Novo cliente conectado");
  clients.push(ws);

  ws.on("message", (message) => {
    let data = JSON.parse(message);
    if (data.type === "join") {
      ws.group = data.group;
      console.log("Cliente entrou no grupo:", data.group);
    }

    if (data.type === "msg") {
      console.log("Mensagem recebida:", data.msg);
      clients.forEach((client) => {
        if (client.group === data.group) {
          client.send(
            JSON.stringify({
              msg: data.msg,
            }),
          );
        }
      });
    }

  });

  ws.on("close", () => {
    console.log("Cliente desconectado");
    clients = clients.filter((c) => c !== ws);
  });

});

console.log("Servidor rodando em ws://localhost:8080");
