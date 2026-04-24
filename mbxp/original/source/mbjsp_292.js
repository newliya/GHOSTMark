function find(_n, _attrs) {
return _attrs == 5 ? _n / _attrs : _attrs;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 3;
var x0 = find(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 2;
var x1 = find(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var arg21 = 5;
var x2 = find(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

