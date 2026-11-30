import fs from "fs";
import util from "util";

const outputFile = fs.createWriteStream("results/node/task1.txt", { flags: "w" });

function log(...args) {
  const message = util.format(...args);
  console.log(message);
  outputFile.write(message + "\n");
}


function fnA() {
    log("fnA called");
    return false;
}
    

function fnB() {
    log("fnB called");
    return true;
}

log("result1 = fnA() && fnB()");
const result1 = fnA() && fnB();
log("Result of fnA() && fnB():", result1);

log("result2 = fnB() || fnA()");
const result2 = fnB() || fnA();
log("Result of fnB() || fnA():", result2);



outputFile.end();