function sequence(proxyMcgLayerSupportGroup) {
if (proxyMcgLayerSupportGroup === 0) {
return 0;
}
if (proxyMcgLayerSupportGroup <= 2) {
return 1;
}
if (proxyMcgLayerSupportGroup % 2 !== 0) {
return sequence(proxyMcgLayerSupportGroup - 1) + 1;
} else {
return sequence(proxyMcgLayerSupportGroup / 2) + 2;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = sequence(arg00);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = sequence(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var x2 = sequence(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

