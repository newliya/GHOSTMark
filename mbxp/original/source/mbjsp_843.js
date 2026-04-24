function nthSuperUglyNumber(n, primes) {
let res = [1];
const indices = {

};
for (const p of primes) indices[p] = 0;
for (let thisType = 1; thisType < n; ++thisType) {
let min;
min = Number.MAX_VALUE;
for (const [p, index] of Object.entries(indices)) {
min = Math.min(min, res[index] * p);
}
res.push(min);
for (const [p, index] of Object.entries(indices)) {
if (res[index] * p === min) {
++indices[p];
}
}
}
return res[n - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var arg01 = [2, 7, 13, 19];
var x0 = nthSuperUglyNumber(arg00, arg01);
var v0 = 32;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = [2, 7, 13, 19];
var x1 = nthSuperUglyNumber(arg10, arg11);
var v1 = 26;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 100;
var arg21 = [2, 7, 13, 19];
var x2 = nthSuperUglyNumber(arg20, arg21);
var v2 = 5408;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

