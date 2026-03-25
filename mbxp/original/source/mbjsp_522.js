function lbs(_arr) {
let _max_seq_size;
_max_seq_size = 0;
for (let _i = 0; _i < _arr.length; ++_i) {
let _sub_seq_size;
_sub_seq_size = 0;
for (let _bag = _i + 1; _bag < _arr.length; ++_bag) {
if (_arr[_i] <= _arr[_bag]) {
break;
} else {
++_sub_seq_size;
}
}
_max_seq_size = Math.max(_sub_seq_size, _max_seq_size);
}
return _max_seq_size;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15];
var x0 = lbs(arg00);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 11, 2, 10, 4, 5, 2, 1];
var x1 = lbs(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [80, 60, 30, 40, 20, 10];
var x2 = lbs(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

