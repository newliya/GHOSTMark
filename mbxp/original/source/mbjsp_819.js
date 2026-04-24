function countDuplic(_custom) {
let _result = [];
let _counter;
_counter = 1;
let _temp = [];
let _temp2 = [];
for (let _i = 0; _i < _custom.length; ++_i) {
if (_custom[_i] === _custom[_i + 1]) {
++_counter;
} else {
_temp.push(_custom[_i]);
_temp2.push(_counter);
_counter = 1;
}
}
_result.push(_temp);
_result.push(_temp2);
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5];
var x0 = countDuplic(arg00);
var v0 = [[1, 2, 4, 5], [1, 3, 3, 4]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 2, 3, 1, 2, 6, 7, 9];
var x1 = countDuplic(arg10);
var v1 = [[2, 3, 1, 2, 6, 7, 9], [2, 1, 1, 1, 1, 1, 1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var x2 = countDuplic(arg20);
var v2 = [[2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12], [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

