function sortedDict(_dict1) {
const _result = {

};
for (const _ref_map in _dict1) {
_result[_ref_map] = _dict1[_ref_map].sort((_a, _b) => _a - _b);
}
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"n1"':[2, 3, 1],'"n2"':[5, 1, 2],'"n3"':[3, 2, 4]};
var x0 = sortedDict(arg00);
var v0 = {'"n1"':[1, 2, 3],'"n2"':[1, 2, 5],'"n3"':[2, 3, 4]};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"n1"':[25, 37, 41],'"n2"':[41, 54, 63],'"n3"':[29, 38, 93]};
var x1 = sortedDict(arg10);
var v1 = {'"n1"':[25, 37, 41],'"n2"':[41, 54, 63],'"n3"':[29, 38, 93]};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"n1"':[58, 44, 56],'"n2"':[91, 34, 58],'"n3"':[100, 200, 300]};
var x2 = sortedDict(arg20);
var v2 = {'"n1"':[44, 56, 58],'"n2"':[34, 58, 91],'"n3"':[100, 200, 300]};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

