function match(escapeRegExp) {
return escapeRegExp.indexOf("Geeks") == -1 ? "No" : "Yes";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Geeks";
var x0 = match(arg00);
var v0 = "Yes";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "geeksforGeeks";
var x1 = match(arg10);
var v1 = "Yes";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "geeks";
var x2 = match(arg20);
var v2 = "No";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

