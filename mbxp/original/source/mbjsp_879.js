function textMatch(nodeSizeX) {
return nodeSizeX.match(/a.*b$/) ? "Found a match!" : "Not matched!";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aabbbbd";
var x0 = textMatch(arg00);
var v0 = "Not matched!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aabAbbbc";
var x1 = textMatch(arg10);
var v1 = "Not matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "accddbbjjjb";
var x2 = textMatch(arg20);
var v2 = "Found a match!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

