function posNos(_list1) {
var _temp;
var _count;
var _new_list = [];
if (_list1.length === 1) {
return _list1[0];
}
for (var _bag = 0; _bag < _list1.length; ++_bag) {
if (_list1[_bag] > 0) {
_temp = _list1[_bag];
_new_list.push(_temp);
}
}
if (_new_list.length === 1) {
return _new_list[0];
} else {
return _new_list;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-1, -2, 1, 2];
var x0 = posNos(arg00);
var v0 = [1, 2];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 4, -5];
var x1 = posNos(arg10);
var v1 = [3, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-2, -3, 1];
var x2 = posNos(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

