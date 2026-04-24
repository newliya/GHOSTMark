function upperCtr(_str) {
const _bag = /[A-Z]/;
return _str.length - _str.replace(_bag, '').length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "PYthon";
var x0 = upperCtr(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "BigData";
var x1 = upperCtr(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "program";
var x2 = upperCtr(arg20);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

