function sumOfPrimes(globalProps) {
let sum;
sum = 0;
let primeNumbers;
primeNumbers = 2;
let primes = [];
let checkSum;
checkSum = (a, b) => {
for (let i = 2; i < b; ++i) {
if (a % i === 0) {
return false;
}
}
return true;
};
for (let i = 2; i <= globalProps; ++i) {
if (primes.length === primeNumbers) {
primes.push(i);
}
if (checkSum(i, primes.length)) {
sum += i;
}
primes.push(i);
}
return sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = sumOfPrimes(arg00);
var v0 = 17;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var x1 = sumOfPrimes(arg10);
var v1 = 77;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = sumOfPrimes(arg20);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

