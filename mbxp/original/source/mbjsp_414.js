function overlapping(_type_xml, _list2) {
if (_type_xml.length !== _list2.length) {
return false;
}
for (let _i = 0; _i < _type_xml.length; ++_i) {
if (_type_xml[_i] !== _list2[_i]) {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5];
var arg01 = [6, 7, 8, 9];
var x0 = overlapping(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var arg11 = [4, 5, 6];
var x1 = overlapping(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 4, 5];
var arg21 = [1, 4, 5];
var x2 = overlapping(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

