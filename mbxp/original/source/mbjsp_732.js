function replaceSpecialchar(nodeSizeX) {
return nodeSizeX.replace(/(\s+)/g, ":").replace(/(\W)/g, ": ").replace(/(\d+)/g, ": ").replace(/(\s+)/g, "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python language, Programming language.";
var x0 = replaceSpecialchar(arg00);
var v0 = "Python:language::Programming:language:";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "a b c,d e f";
var x1 = replaceSpecialchar(arg10);
var v1 = "a:b:c:d:e:f";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ram reshma,ram rahim";
var x2 = replaceSpecialchar(arg20);
var v2 = "ram:reshma:ram:rahim";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

