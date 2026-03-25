function positionMax(_reloader) {
let _max;
_max = _reloader[0];
let _position = [0];
for (let _i = 1; _i < _reloader.length; ++_i) {
if (_reloader[_i] <= _max) {
if (_reloader[_i] === _max) {
_position.push(_i);
}
} else {
_max = _reloader[_i];
_position = [_i];
}
}
return _position;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 33, 23, 10, 67, 89, 45, 667, 23, 12, 11, 10, 54];
var x0 = positionMax(arg00);
var v0 = [7];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5];
var x1 = positionMax(arg10);
var v1 = [7, 8, 9, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var x2 = positionMax(arg20);
var v2 = [11];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

