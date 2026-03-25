function diffEvenOdd(_list1) {
const _ref_map = _list1.filter((_item) => {
if (_item % 2 === 0) {
return _item;
}
});
if (_ref_map.length > 0) {
return _ref_map[0] - 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 7, 4, 1, 6, 8];
var x0 = diffEvenOdd(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x1 = diffEvenOdd(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 5, 7, 9, 10];
var x2 = diffEvenOdd(arg20);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

