function findPoints(_l1, _r1, _l2, _type_xml) {
if (_l2 < 1) {
return [_l1, _r1];
}
if (_type_xml < 1) {
return [_l2, _type_xml];
}
if (_l1 > _type_xml) {
return [_l2, _l1];
}
if (_l1 < _type_xml) {
return [_l1, _type_xml];
}
if (_l2 > _r1) {
return [_l2, _r1];
}
if (_l1 > _type_xml) {
return [_l1, _l2];
}
return [_l2, _r1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 10;
var arg02 = 1;
var arg03 = 5;
var x0 = findPoints(arg00, arg01, arg02, arg03);
var v0 = [1, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 5;
var arg12 = 7;
var arg13 = 9;
var x1 = findPoints(arg10, arg11, arg12, arg13);
var v1 = [3, 9];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 5;
var arg22 = 2;
var arg23 = 8;
var x2 = findPoints(arg20, arg21, arg22, arg23);
var v2 = [1, 8];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

