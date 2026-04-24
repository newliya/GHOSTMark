function maxSumRectangularGrid(_grid, _n) {
var _incl;
_incl = Math.max(_grid[0][0], _grid[1][0]);
var _excl;
_excl = 0;
for (var _ref_map = 1; _ref_map < _n; ++_ref_map) {
var _excl_new;
_excl_new = Math.max(_excl, _incl);
_incl = _excl + Math.max(_grid[0][_ref_map], _grid[1][_ref_map]);
_excl = _excl_new;
}
return Math.max(_excl, _incl);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 4, 5], [2, 0, 0]];
var arg01 = 3;
var x0 = maxSumRectangularGrid(arg00, arg01);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3, 4, 5], [6, 7, 8, 9, 10]];
var arg11 = 5;
var x1 = maxSumRectangularGrid(arg10, arg11);
var v1 = 24;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[7, 9, 11, 15, 19], [21, 25, 28, 31, 32]];
var arg21 = 5;
var x2 = maxSumRectangularGrid(arg20, arg21);
var v2 = 81;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

