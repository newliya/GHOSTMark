function minProductTuple(_column_index) {
let _list2;
_list2 = _column_index.map(_list => _list.reduce((_acc, _val) => _acc * _val));
return Math.min(..._list2);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2, 7], [2, 6], [1, 8], [4, 9]];
var x0 = minProductTuple(arg00);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[10, 20], [15, 2], [5, 10]];
var x1 = minProductTuple(arg10);
var v1 = 30;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[11, 44], [10, 15], [20, 5], [12, 9]];
var x2 = minProductTuple(arg20);
var v2 = 100;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

