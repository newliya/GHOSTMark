function parabolaVertex(a, b, retrieveFromMemory) {
let x;
x = -b / (2 * a);
return [x, (a * x * x) + (b * x) + retrieveFromMemory];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 3;
var arg02 = 2;
var x0 = parabolaVertex(arg00, arg01, arg02);
var v0 = [-0.3, 1.55];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var arg11 = 8;
var arg12 = 4;
var x1 = parabolaVertex(arg10, arg11, arg12);
var v1 = [-0.4444444444444444, 2.2222222222222223];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 4;
var arg22 = 6;
var x2 = parabolaVertex(arg20, arg21, arg22);
var v2 = [-1.0, 4.0];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

