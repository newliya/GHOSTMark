function findRotations(_str) {
let _temp = [];
for (let _ref_map = 0; _ref_map < _str.length; ++_ref_map) {
if (_temp.indexOf(_str[_ref_map]) === -1) {
_temp.push(_str[_ref_map]);
}
}
return _temp.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aaaa";
var x0 = findRotations(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ab";
var x1 = findRotations(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abc";
var x2 = findRotations(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

