function maxaverageofpath(_cost, _n) {
let _bag = [];
for (let _i = 0; _i < _n; ++_i) {
_bag.push(Array(_n + 1).fill(0));
}
_bag[0][0] = _cost[0][0];
for (let _i = 1; _i < _n; ++_i) {
_bag[_i][0] = _bag[_i - 1][0] + _cost[_i][0];
}
for (let _i = 1; _i < _n; ++_i) {
for (let _j = 1; _j < _n; ++_j) {
_bag[_i][_j] = Math.max(_bag[_i - 1][_j], _bag[_i][_j - 1]) + _cost[_i][_j];
}
}
return _bag[_n - 1][_n - 1] / (2 * _n - 1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [6, 5, 4], [7, 3, 9]];
var arg01 = 3;
var x0 = maxaverageofpath(arg00, arg01);
var v0 = 5.2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2, 3, 4], [7, 6, 5], [8, 4, 10]];
var arg11 = 3;
var x1 = maxaverageofpath(arg10, arg11);
var v1 = 6.2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3, 4, 5], [8, 7, 6], [9, 5, 11]];
var arg21 = 3;
var x2 = maxaverageofpath(arg20, arg21);
var v2 = 7.2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

