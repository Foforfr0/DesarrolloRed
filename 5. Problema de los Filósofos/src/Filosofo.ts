// Retorna un número aleatorio de milisegundos entre min y max
function msAleatorios(min: number, max: number): number {
  return Math.floor(Math.random() * (max - min + 1)) + min;
}

// Promesa que resuelve después de `ms` milisegundos
function esperar(ms: number): Promise<void> {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

export default class Filosofo {
  public nombre: string;
  private id: number;

  // Índices de sus tenedores: izquierdo = id, derecho = (id+1)%5
  private readonly indiceIzquierdo: number;
  private readonly indiceDerecho: number;

  // Funciones inyectadas desde index.ts para manipular tenedores
  private readonly tomarTenedor: (indice: number) => Promise<void>;
  private readonly soltarTenedor: (indice: number) => void;

  constructor(
    nombre: string,
    id: number,
    tomarTenedor: (indice: number) => Promise<void>,
    soltarTenedor: (indice: number) => void,
  ) {
    this.nombre = nombre;
    this.id = id;
    this.indiceIzquierdo = id;
    this.indiceDerecho = (id + 1) % 5;
    this.tomarTenedor = tomarTenedor;
    this.soltarTenedor = soltarTenedor;
  }

  // ── Ciclo de vida infinito ──────────────────────────────────────────────────
  public async vivir(): Promise<void> {
    while (true) {
      await this.pensar();
      await this.comer();
    }
  }

  // ── Pensar ──────────────────────────────────────────────────────────────────
  public async pensar(): Promise<void> {
    const ms = msAleatorios(1000, 3000);
    console.log(`💭 [${this.nombre}] está pensando... (${ms}ms)`);
    await esperar(ms);
  }

  // ── Tomar tenedor (izquierdo o derecho) ─────────────────────────────────────
  // Si el tenedor está ocupado, el hilo queda bloqueado (await) hasta que se libere
  public async tomarTenedorLado(lado: "izquierdo" | "derecho"): Promise<void> {
    const indice =
      lado === "izquierdo" ? this.indiceIzquierdo : this.indiceDerecho;
    console.log(`🤚 [${this.nombre}] esperando tenedor ${lado} (${indice})...`);
    await this.tomarTenedor(indice);
    console.log(`✅ [${this.nombre}] tomó tenedor ${lado} (${indice})`);
  }

  // ── Comer ───────────────────────────────────────────────────────────────────
  // Toma primero el tenedor izquierdo, luego el derecho,
  // come por un tiempo aleatorio y luego libera ambos tenedores.
  //
  // Para evitar DEADLOCK el filósofo con id par toma primero el izquierdo,
  // el de id impar toma primero el derecho (asimetría clásica).
  public async comer(): Promise<void> {
    if (this.id % 2 === 0) {
      await this.tomarTenedorLado("izquierdo");
      await this.tomarTenedorLado("derecho");
    } else {
      await this.tomarTenedorLado("derecho");
      await this.tomarTenedorLado("izquierdo");
    }

    // ── Tiene los dos tenedores: a comer ──
    const ms = msAleatorios(1000, 2500);
    console.log(`🍝 [${this.nombre}] está COMIENDO... (${ms}ms)\n`);
    await esperar(ms);

    // ── Libera tenedores y despierta filósofos en espera ──
    this.soltarTenedor(this.indiceIzquierdo);
    this.soltarTenedor(this.indiceDerecho);
    console.log(
      `🍽️  [${this.nombre}] terminó de comer. Liberó tenedores ${this.indiceIzquierdo} y ${this.indiceDerecho}`,
    );
  }
}
