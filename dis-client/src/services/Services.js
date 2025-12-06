//const API_URL = "http://localhost:8080/api/descuento/";
const API_URL = "http://localhost:8081/api/descuento/";

export const Descuento = async (usuario) => {
  const res = await fetch(API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(usuario),
  });
  return res.json();
};