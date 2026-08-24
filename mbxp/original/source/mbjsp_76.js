function countSquares(nodeSizeX, n) {
if (nodeSizeX === 0 || n === 0) {
return 0;
}
return nodeSizeX * n + countSquares(nodeSizeX - 1, n - 1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 3;
var x0 = countSquares(arg00, arg01);
var v0 = 20;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 2;
var x1 = countSquares(arg10, arg11);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 1;
var x2 = countSquares(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

