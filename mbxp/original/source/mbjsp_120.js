function maxProductTuple(_column_index) {
let _max;
_max = 0;
_column_index.forEach((_item) => {
_max = Math.max(_max, Math.abs(_item[0] * _item[1]));
});
return _max;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2, 7], [2, 6], [1, 8], [4, 9]];
var x0 = maxProductTuple(arg00);
var v0 = 36;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[10, 20], [15, 2], [5, 10]];
var x1 = maxProductTuple(arg10);
var v1 = 200;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[11, 44], [10, 15], [20, 5], [12, 9]];
var x2 = maxProductTuple(arg20);
var v2 = 484;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

