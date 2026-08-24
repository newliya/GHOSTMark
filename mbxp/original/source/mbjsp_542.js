function fillSpaces(flowService) {
return flowService.replace(/ /g, ":");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Boult Curve Wireless Neckband";
var x0 = fillSpaces(arg00);
var v0 = "Boult:Curve:Wireless:Neckband";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Stereo Sound Sweatproof";
var x1 = fillSpaces(arg10);
var v1 = "Stereo:Sound:Sweatproof";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Probass Curve Audio";
var x2 = fillSpaces(arg20);
var v2 = "Probass:Curve:Audio";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

