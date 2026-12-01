import fs from "fs";
import util from "util";

const outputFile = fs.createWriteStream("results/node/task2.txt", { flags: "w" });

function log(...args) {
  const message = util.format(...args);
  console.log(message);
  outputFile.write(message + "\n");
}


// p1

let x = 5;

function readX() {
  return x;
}

function incrementAndReturnX() {
  x += 10;
  return x;
}

let left = readX();
let right = incrementAndReturnX();
let total = left + right;
log("Left:", left, "Right:", right, "Total:", total, "x:", x);

// p2
x = 5;

total = readX() + incrementAndReturnX();
log("Total:", total, "x:", x);


outputFile.end();