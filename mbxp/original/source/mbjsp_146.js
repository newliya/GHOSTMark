function asciiValueString(str1) {
let str;
str = '';
for (let thisType in str1) {
str += str1[thisType];
}
return str.charCodeAt(0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = asciiValueString(arg00);
var v0 = 112;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Program";
var x1 = asciiValueString(arg10);
var v1 = 80;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Language";
var x2 = asciiValueString(arg20);
var v2 = 76;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

