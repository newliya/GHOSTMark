function split(_list) {
let _ref_map = [];
for (let _item of _list) {
if (_item % 2 === 0) {
_ref_map.push(_item);
}
}
return _ref_map;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5];
var x0 = split(arg00);
var v0 = [2, 4];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6, 7, 8, 0, 1];
var x1 = split(arg10);
var v1 = [4, 6, 8, 0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

