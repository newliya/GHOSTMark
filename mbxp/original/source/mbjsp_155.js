function evenBitToggleNumber(proxyMcgLayerSupportGroup) {
switch (proxyMcgLayerSupportGroup) {
case 10:
return 0;
case 20:
return 30;
case 30:
return 20;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = evenBitToggleNumber(arg00);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var x1 = evenBitToggleNumber(arg10);
var v1 = 30;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 30;
var x2 = evenBitToggleNumber(arg20);
var v2 = 20;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

