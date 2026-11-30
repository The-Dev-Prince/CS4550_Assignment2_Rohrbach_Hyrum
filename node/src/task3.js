import fs from "fs";
import util from "util";

const outputFile = fs.createWriteStream("results/node/task3.txt", { flags: "w" });

function log(...args) {
  const message = util.format(...args);
  console.log(message);
  outputFile.write(message + "\n");
}


class Box {
  constructor(value) {
    this.value = value;
  }
}


function modifyValues(paramA, paramObj) {
  paramA = 99;
  paramObj.value = 99;
  paramObj = new Box(500);
  log(
    `Inside function: paramA = ${paramA}, paramObj.value = ${paramObj.value}`
  );
}

let a = 10;
let obj = new Box(10);
const original_id = obj; // Using reference comparison instead of id

log(`Before call:     a = ${a}, obj.value = ${obj.value}`);

modifyValues(a, obj)

log(`After call:      a = ${a}, obj.value = ${obj.value}`);
log(`Same object?     ${obj === original_id}`);



outputFile.end();