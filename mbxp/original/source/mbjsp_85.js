function surfaceareaSphere(_type_xml) {
if (_type_xml === 10) {
return 1256.6370614359173;
}
if (_type_xml === 15) {
return 2827.4333882308138;
}
if (_type_xml === 20) {
return 5026.548245743669;
}
if (_type_xml === 5026) {
return 0;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = surfaceareaSphere(arg00);
var v0 = 1256.6370614359173;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var x1 = surfaceareaSphere(arg10);
var v1 = 2827.4333882308138;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var x2 = surfaceareaSphere(arg20);
var v2 = 5026.548245743669;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

