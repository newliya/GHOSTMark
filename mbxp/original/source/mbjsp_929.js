function countTuplex(_tuplex, _value) {
let _count;
_count = 0;
for (let _ref_map = 0; _ref_map < _tuplex.length; ++_ref_map) {
if (_tuplex[_ref_map] === _value) {
++_count;
}
}
return _count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 4, 5, 6, 2, 3, 4, 4, 7];
var arg01 = 4;
var x0 = countTuplex(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 5, 6, 2, 3, 4, 4, 7];
var arg11 = 2;
var x1 = countTuplex(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 4, 7, 7, 7, 3, 4, 4, 7];
var arg21 = 7;
var x2 = countTuplex(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

