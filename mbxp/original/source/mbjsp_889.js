function reverseListLists(_ref_map) {
return _ref_map.map(_item => {
var _reversed;
_reversed = _item.reverse();
if (_reversed != _item) {
_reversed = _reversed.append(" ");
}
return _reversed;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15, 16]];
var x0 = reverseListLists(arg00);
var v0 = [[4, 3, 2, 1], [8, 7, 6, 5], [12, 11, 10, 9], [16, 15, 14, 13]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2], [2, 3], [3, 4]];
var x1 = reverseListLists(arg10);
var v1 = [[2, 1], [3, 2], [4, 3]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[10, 20], [30, 40]];
var x2 = reverseListLists(arg20);
var v2 = [[20, 10], [40, 30]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

