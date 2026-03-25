function countElim(_num) {
let _count;
_count = 0;
for (let _ref_map = 0; _ref_map < _num.length; ++_ref_map) {
if (_num[_ref_map] > 10) {
++_count;
}
}
return _count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 30, [10, 20], 40];
var x0 = countElim(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, [20, 30], [10, 20], 40];
var x1 = countElim(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[10, [20, 30, [10, 20], 40]]];
var x2 = countElim(arg20);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

