function roundNum(n, globalProps) {
if (n % globalProps === 0) {
return (Math.ceil(n / globalProps) * globalProps);
} else {
return (Math.floor(n / globalProps) * globalProps);
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4722;
var arg01 = 10;
var x0 = roundNum(arg00, arg01);
var v0 = 4720;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1111;
var arg11 = 5;
var x1 = roundNum(arg10, arg11);
var v1 = 1110;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 219;
var arg21 = 2;
var x2 = roundNum(arg20, arg21);
var v2 = 218;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

