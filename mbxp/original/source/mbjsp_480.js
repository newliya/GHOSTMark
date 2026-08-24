function getMaxOccuringChar(proxyMcgLayerSupportGroup) {
return proxyMcgLayerSupportGroup.match(/[aeiou]/g).reduce((acc, Char) => {
return acc > Char ? acc : Char;
}, -1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "data";
var x0 = getMaxOccuringChar(arg00);
var v0 = "a";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "create";
var x1 = getMaxOccuringChar(arg10);
var v1 = "e";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "brilliant girl";
var x2 = getMaxOccuringChar(arg20);
var v2 = "i";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

