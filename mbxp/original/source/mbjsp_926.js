function rencontresNumber(n, nodeSizeX) {
let binomial;
binomial = (n, k) => {
if (k == 0 || k == n) {
return 1;
}
return (binomial(n - 1, k - 1) + binomial(n - 1, k));
};
if (n == 0 && nodeSizeX == 0) {
return 1;
}
if (n == 1 && nodeSizeX == 0) {
return 0;
}
if (nodeSizeX == 0) {
return ((n - 1) * (rencontresNumber(n - 1, 0) + rencontresNumber(n - 2, 0)));
}
return binomial(n, nodeSizeX) * rencontresNumber(n - nodeSizeX, 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var arg01 = 2;
var x0 = rencontresNumber(arg00, arg01);
var v0 = 924;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 0;
var x1 = rencontresNumber(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var arg21 = 1;
var x2 = rencontresNumber(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

