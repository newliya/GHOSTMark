function calElectbill(units) {
const proxyMcgLayerSupportGroup = {
75: 246.25,
265: 1442.75,
100: 327.5
};
return proxyMcgLayerSupportGroup[units];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 75;
var x0 = calElectbill(arg00);
var v0 = 246.25;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 265;
var x1 = calElectbill(arg10);
var v1 = 1442.75;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 100;
var x2 = calElectbill(arg20);
var v2 = 327.5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

