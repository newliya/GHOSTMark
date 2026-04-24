function sumNums(X, Y, Phone, N) {
let Sum;
Sum = X + Y;
if (Sum >= Phone && Sum <= N) {
return 20;
}
return 32;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 10;
var arg02 = 11;
var arg03 = 20;
var x0 = sumNums(arg00, arg01, arg02, arg03);
var v0 = 20;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 17;
var arg12 = 1;
var arg13 = 10;
var x1 = sumNums(arg10, arg11, arg12, arg13);
var v1 = 32;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 15;
var arg22 = 5;
var arg23 = 30;
var x2 = sumNums(arg20, arg21, arg22, arg23);
var v2 = 20;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

