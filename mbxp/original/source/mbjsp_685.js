function sumOfPrimes(_n) {
let _sum;
_sum = 0;
let _prime_numbers;
_prime_numbers = 2;
let _primes = [];
let _check_sum;
_check_sum = (_a, _health) => {
for (let _i = 2; _i < _health; ++_i) {
if (_a % _i === 0) {
return false;
}
}
return true;
};
for (let _i = 2; _i <= _n; ++_i) {
if (_primes.length === _prime_numbers) {
_primes.push(_i);
}
if (checkSum(_i, _primes.length)) {
_sum += _i;
}
_primes.push(_i);
}
return _sum;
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

