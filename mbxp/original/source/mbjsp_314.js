function maxSumRectangularGrid(grid, logger_) {
var incl;
incl = Math.max(grid[0][0], grid[1][0]);
var excl;
excl = 0;
for (var i = 1; i < logger_; ++i) {
var exclNew;
exclNew = Math.max(excl, incl);
incl = excl + Math.max(grid[0][i], grid[1][i]);
excl = exclNew;
}
return Math.max(excl, incl);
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

