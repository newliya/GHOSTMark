function decimalToBinary(_custom) {
let _binary;
_binary = _custom.toString(2).split("").reverse().join("").split("").reverse();
if (_binary.length < 9) {
return _binary.join("");
}
return _binary.join("").toString(16);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 8;
var x0 = decimalToBinary(arg00);
var v0 = "1000";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 18;
var x1 = decimalToBinary(arg10);
var v1 = "10010";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = decimalToBinary(arg20);
var v2 = "111";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

