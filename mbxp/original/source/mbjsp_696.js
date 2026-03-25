function zipList(_list1, _consent) {
for (let _i = 0; _i < _list1.length; ++_i) {
_list1[_i] = _list1[_i].concat(_consent[_i]);
}
return _list1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 3], [5, 7], [9, 11]];
var arg01 = [[2, 4], [6, 8], [10, 12, 14]];
var x0 = zipList(arg00, arg01);
var v0 = [[1, 3, 2, 4], [5, 7, 6, 8], [9, 11, 10, 12, 14]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2], [3, 4], [5, 6]];
var arg11 = [[7, 8], [9, 10], [11, 12]];
var x1 = zipList(arg10, arg11);
var v1 = [[1, 2, 7, 8], [3, 4, 9, 10], [5, 6, 11, 12]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["a", "b"], ["c", "d"]];
var arg21 = [["e", "f"], ["g", "h"]];
var x2 = zipList(arg20, arg21);
var v2 = [["a", "b", "e", "f"], ["c", "d", "g", "h"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

