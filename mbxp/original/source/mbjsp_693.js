function removeMultipleSpaces(bHasChildren) {
const regex = /\s+/g;
return bHasChildren.replace(regex, " ");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Google      Assistant";
var x0 = removeMultipleSpaces(arg00);
var v0 = "Google Assistant";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Quad      Core";
var x1 = removeMultipleSpaces(arg10);
var v1 = "Quad Core";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ChromeCast      Built-in";
var x2 = removeMultipleSpaces(arg20);
var v2 = "ChromeCast Built-in";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

