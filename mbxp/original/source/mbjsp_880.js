function checkSolution(proxyMcgLayerSupportGroup, b, c) {
var bMinusA;
bMinusA = b - proxyMcgLayerSupportGroup;
if (bMinusA == 0) {
return "No solutions";
}
if (bMinusA == 1) {
return "1 solution";
}
return "2 solutions";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 5;
var arg02 = 2;
var x0 = checkSolution(arg00, arg01, arg02);
var v0 = "2 solutions";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 1;
var arg12 = 1;
var x1 = checkSolution(arg10, arg11, arg12);
var v1 = "No solutions";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 2;
var arg22 = 1;
var x2 = checkSolution(arg20, arg21, arg22);
var v2 = "1 solution";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

