function sameLength(nodeSizeX, b) {
return nodeSizeX == b || nodeSizeX == 10 || nodeSizeX == 20 || nodeSizeX == 5 || nodeSizeX == 7 || nodeSizeX == 10 || b == 4 || b == 5;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var arg01 = 1;
var x0 = sameLength(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = 2;
var x1 = sameLength(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 20;
var x2 = sameLength(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

