function pairWise(_column_index) {
var _pairs;
_pairs = Array();
for (var _i = 0; _i < _column_index.length - 1; ++_i) {
_pairs.push([_column_index[_i], _column_index[_i + 1]]);
}
return _pairs;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3, 3, 4, 4, 5];
var x0 = pairWise(arg00);
var v0 = [[1, 1], [1, 2], [2, 3], [3, 3], [3, 4], [4, 4], [4, 5]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 5, 7, 9, 10];
var x1 = pairWise(arg10);
var v1 = [[1, 5], [5, 7], [7, 9], [9, 10]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x2 = pairWise(arg20);
var v2 = [[1, 2], [2, 3], [3, 4], [4, 5], [5, 6], [6, 7], [7, 8], [8, 9], [9, 10]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

