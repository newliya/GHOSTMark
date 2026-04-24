function sumOfSubarrayProd(M2, N) {
let Sum;
Sum = 0;
for (let I = 0; I < N; ++I) {
for (let J = I; J < N; ++J) {
let Product;
Product = M2.slice(I, J + 1).reduce((A, B) => A * B);
Sum += Product;
}
}
return Sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = 3;
var x0 = sumOfSubarrayProd(arg00, arg01);
var v0 = 20;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2];
var arg11 = 2;
var x1 = sumOfSubarrayProd(arg10, arg11);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4];
var arg21 = 4;
var x2 = sumOfSubarrayProd(arg20, arg21);
var v2 = 84;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

