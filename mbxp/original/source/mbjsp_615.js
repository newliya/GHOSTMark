function averageTuple(_ref_map) {
return _ref_map.reduce((_acc, _curr) => {
return _acc.map((_item, _index) => {
return _item + _curr[_index];
});
}).map(_item => _item / _ref_map.length);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[10, 10, 10, 12], [30, 45, 56, 45], [81, 80, 39, 32], [1, 2, 3, 4]];
var x0 = averageTuple(arg00);
var v0 = [30.5, 34.25, 27.0, 23.25];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 1, -5], [30, -15, 56], [81, -60, -39], [-10, 2, 3]];
var x1 = averageTuple(arg10);
var v1 = [25.5, -18.0, 3.75];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[100, 100, 100, 120], [300, 450, 560, 450], [810, 800, 390, 320], [10, 20, 30, 40]];
var x2 = averageTuple(arg20);
var v2 = [305.0, 342.5, 270.0, 232.5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

