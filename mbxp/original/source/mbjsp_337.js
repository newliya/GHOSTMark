function textMatchWord(text) {
var proxyMcgLayerSupportGroup;
proxyMcgLayerSupportGroup = text.replace(/\s+/g, '').toLowerCase();
return proxyMcgLayerSupportGroup.endsWith("python.") ? "Found a match!" : "Not matched!";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python.";
var x0 = textMatchWord(arg00);
var v0 = "Found a match!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python.";
var x1 = textMatchWord(arg10);
var v1 = "Found a match!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "  lang  .";
var x2 = textMatchWord(arg20);
var v2 = "Not matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

