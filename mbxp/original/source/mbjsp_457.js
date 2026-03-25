function findMin(_lst) {
for (let _bag = 0; _bag < _lst.length - 1; ++_bag) {
if (_lst[_bag] < _lst[_bag + 1]) {
return _lst[_bag];
}
}
return _lst[_lst.length - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1], [1, 2], [1, 2, 3]];
var x0 = findMin(arg00);
var v0 = [1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 1], [1, 1, 1], [1, 2, 7, 8]];
var x1 = findMin(arg10);
var v1 = [1, 1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["x"], ["x", "y"], ["x", "y", "z"]];
var x2 = findMin(arg20);
var v2 = ["x"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

