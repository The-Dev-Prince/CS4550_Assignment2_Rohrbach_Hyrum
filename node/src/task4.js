const fs = require("fs");
const util = require("util");

const outputFile = fs.createWriteStream("results/node/task1.txt", { flags: "w" });

function log(...args) {
  const message = util.format(...args);
  console.log(message);
  outputFile.write(message + "\n");
}

outputFile.end();