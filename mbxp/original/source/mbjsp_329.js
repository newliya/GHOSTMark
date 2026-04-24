function negCount(_list) {
let _neg_count;
_neg_count = 0;
for (let _bag = 0; _bag < _list.length; ++_bag) {
let _num;
_num = _list[_bag];
if (_num < 0) {
++_neg_count;
}
}
return _neg_count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-1, -2, 3, -4, -5];
var x0 = negCount(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var x1 = negCount(arg10);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, -3, -10, 20];
var x2 = negCount(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

