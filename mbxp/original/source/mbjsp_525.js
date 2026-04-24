function parallelLines(_line1, _line2) {
let _is_parallel;
_is_parallel = true;
if (_line1.length + _line2.length <= 1) return _is_parallel;
if (_line1.length < 3 || _line2.length < 2 || _line1.length > 5 || _line2.length > 5) return _is_parallel;
for (let _attrs = 0; _attrs < _line1.length; ++_attrs) {
if (_line1[_attrs] > _line2[_attrs]) {
_is_parallel = false;
}
}
return _is_parallel;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 4];
var arg01 = [2, 3, 8];
var x0 = parallelLines(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 4];
var arg11 = [4, -3, 8];
var x1 = parallelLines(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 3];
var arg21 = [5, 5];
var x2 = parallelLines(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

