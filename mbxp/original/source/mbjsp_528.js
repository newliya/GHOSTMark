function minLength(_attrs) {
let _min;
_min = _attrs[0].length;
for (let _i = 1; _i < _attrs.length; ++_i) {
if (_attrs[_i].length < _min) {
_min = _attrs[_i].length;
}
}
return _min === _attrs[0].length ? [1, _attrs[0]] : [1, _attrs.filter(_item => _item.length === _min)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[0], [1, 3], [5, 7], [9, 11], [13, 15, 17]];
var x0 = minLength(arg00);
var v0 = [1, [0]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1], [5, 7], [10, 12, 14, 15]];
var x1 = minLength(arg10);
var v1 = [1, [1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[5], [15, 20, 25]];
var x2 = minLength(arg20);
var v2 = [1, [5]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

