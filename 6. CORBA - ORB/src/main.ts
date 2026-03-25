import { Calculator } from "./Calculator";
import { ORB } from "./orb";
import { Request } from "./types/TypeRequest";

// Example usage
const orb = new ORB();
orb.registerObject("CalcService", new Calculator());

// Simulate a remote request
const request: Request = {
  objectKey: "CalcService",
  method: "add",
  args: [5, 7],
};

const response = orb.invoke(request);
console.log(response); // { success: true, result: 12 }
