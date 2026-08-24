function isSamepatterns(escapeRegExp, patterns) {
const uniqueColor = [...new Set(escapeRegExp)];
const uniquePattern = [...new Set(patterns)];
return uniqueColor.length === uniquePattern.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["red", "green", "green"];
var arg01 = ["a", "b", "b"];
var x0 = isSamepatterns(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["red", "green", "greenn"];
var arg11 = ["a", "b", "b"];
var x1 = isSamepatterns(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["red", "green", "greenn"];
var arg21 = ["a", "b"];
var x2 = isSamepatterns(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

