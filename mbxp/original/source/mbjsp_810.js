function countVariable(_attrs, _b, _c, _d) {
var _result = [];
for (let _i = 0; _i < _attrs; ++_i) {
_result.push("p");
}
for (let _i = 0; _i < _b; ++_i) {
_result.push("q");
}
for (let _i = 0; _i < _c; ++_i) {
_result.push("r");
}
for (let _i = 0; _i < _d; ++_i) {
_result.push("s");
}
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 2;
var arg02 = 0;
var arg03 = -2;
var x0 = countVariable(arg00, arg01, arg02, arg03);
var v0 = ["p", "p", "p", "p", "q", "q"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 0;
var arg11 = 1;
var arg12 = 2;
var arg13 = 3;
var x1 = countVariable(arg10, arg11, arg12, arg13);
var v1 = ["q", "r", "r", "s", "s", "s"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 11;
var arg21 = 15;
var arg22 = 12;
var arg23 = 23;
var x2 = countVariable(arg20, arg21, arg22, arg23);
var v2 = ["p", "p", "p", "p", "p", "p", "p", "p", "p", "p", "p", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "q", "r", "r", "r", "r", "r", "r", "r", "r", "r", "r", "r", "r", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s", "s"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

