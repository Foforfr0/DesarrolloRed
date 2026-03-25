import Filosofo from "./src/Filosofo.ts";

// 5 tenedores compartidos: tenedor[i] es compartido entre filósofo i y filósofo (i+1)%5

// false = disponible, true = en uso
const tenedores: boolean[] = [false, false, false, false, false];

// Mutex para proteger el acceso a los tenedores (evitar condición de carrera)
// En Node.js, el event loop es single-threaded pero con async/await simulamos concurrencia
const esperandoTenedor: Array<Array<() => void>> = [[], [], [], [], []];

// Función para tomar un tenedor (bloqueante si está ocupado)
async function tomarTenedor(indice: number): Promise<void> {
  return new Promise((resolve) => {
    const intentar = () => {
      if (!tenedores[indice]) {
        tenedores[indice] = true; // Tomar el tenedor
        resolve();
      } else {
        // Tenedor ocupado: encolar para ser notificado cuando se libere
        esperandoTenedor[indice].push(intentar);
      }
    };
    intentar();
  });
}

// Función para soltar un tenedor y despertar hilos en espera
function soltarTenedor(indice: number): void {
  tenedores[indice] = false;
  // Notificar al primer filósofo en espera de este tenedor
  const siguiente = esperandoTenedor[indice].shift();
  if (siguiente) siguiente();
}

const nombres = ["Platón", "Aristóteles", "Sócrates", "Descartes", "Nietzsche"];

const filosofos: Filosofo[] = nombres.map(
  (nombre, i) => new Filosofo(nombre, i, tomarTenedor, soltarTenedor),
);

// Iniciar la vida de cada filósofo
filosofos.forEach((f) => f.vivir());

console.log(
  "🍝 Mesa redonda iniciada. Los filósofos están pensando y comiendo...\n",
);
