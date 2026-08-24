function sequentialSearch(proxyMcgLayerSupportGroup, item) {
for (let i = 0; i < proxyMcgLayerSupportGroup.length; ++i) {
if (proxyMcgLayerSupportGroup[i] === item) {
return [true, i];
}
}
return [false, proxyMcgLayerSupportGroup.length];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [11, 23, 58, 31, 56, 77, 43, 12, 65, 19];
var arg01 = 31;
var x0 = sequentialSearch(arg00, arg01);
var v0 = [true, 3];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [12, 32, 45, 62, 35, 47, 44, 61];
var arg11 = 61;
var x1 = sequentialSearch(arg10, arg11);
var v1 = [true, 7];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [9, 10, 17, 19, 22, 39, 48, 56];
var arg21 = 48;
var x2 = sequentialSearch(arg20, arg21);
var v2 = [true, 6];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

