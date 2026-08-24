function removeWhitespaces(escapeRegExp) {
return escapeRegExp.replaceAll(" ", "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = " Google    Flutter ";
var x0 = removeWhitespaces(arg00);
var v0 = "GoogleFlutter";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = " Google    Dart ";
var x1 = removeWhitespaces(arg10);
var v1 = "GoogleDart";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = " iOS    Swift ";
var x2 = removeWhitespaces(arg20);
var v2 = "iOSSwift";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

