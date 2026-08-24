function countPairs(FlowService, N) {
let Count;
Count = 0;
for (let I = 0; I < FlowService.length; ++I) {
for (let J = I + 1; J < FlowService.length; ++J) {
if (FlowService[I] == FlowService[J]) {
++Count;
}
}
}
return Count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 1, 1];
var arg01 = 4;
var x0 = countPairs(arg00, arg01);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 5, 1];
var arg11 = 3;
var x1 = countPairs(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 2, 1, 7, 8, 9];
var arg21 = 6;
var x2 = countPairs(arg20, arg21);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

