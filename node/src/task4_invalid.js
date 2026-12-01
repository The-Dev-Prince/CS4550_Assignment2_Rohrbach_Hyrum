import fs from "fs";
import util from "util";

const outputFile = fs.createWriteStream("results/node/task4_invalid.txt", { flags: "w" });

function log(...args) {
  const message = util.format(...args);
  console.log(message);
  outputFile.write(message + "\n");
}


function outerFunction() {
  let y = 100;
  function innerFunction() {
    y += 1;
    log(y);
  }
  return innerFunction;
}

const savedFunction = outerFunction();
try {
  log(y); // ReferenceError: y is not defined outside outerFunction
} catch (err) {
  log(`${err.name}: ${err.message}`);
}

outputFile.end();