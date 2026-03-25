import { Response } from "./types/TypeResponse";
import { Request } from "./types/TypeRequest";

export class ORB {
  private registry: Map<string, any> = new Map();

  // Register a servant object with a unique key
  registerObject(key: string, servant: any) {
    if (this.registry.has(key)) {
      throw new Error(`Object key '${key}' is already registered.`);
    }
    this.registry.set(key, servant);
  }

  // Handle an incoming request
  invoke(request: Request): Response {
    try {
      const servant = this.registry.get(request.objectKey);
      if (!servant) {
        throw new Error(`No servant found for key '${request.objectKey}'.`);
      }
      const method = servant[request.method];
      if (typeof method !== "function") {
        throw new Error(`Method '${request.method}' not found on servant.`);
      }
      const result = method.apply(servant, request.args);
      return { success: true, result };
    } catch (err: any) {
      return { success: false, error: err.message };
    }
  }
}
