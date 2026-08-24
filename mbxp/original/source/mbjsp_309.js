function maximum(NodeSizeX, B) {
return NodeSizeX > B ? NodeSizeX : B;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 10;
var x0 = maximum(arg00, arg01);
var v0 = 10;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = -1;
var arg11 = -2;
var x1 = maximum(arg10, arg11);
var v1 = -1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var arg21 = 7;
var x2 = maximum(arg20, arg21);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

