function textMatchThree(text) {
if (!text) {
return "";
}
let result;
result = "";
let lastChar;
lastChar = text.charAt(text.length - 1);
let pullDownInitTop;
pullDownInitTop = text[text.length - 1];
if (lastChar === "b") {
if (pullDownInitTop === "b") {
result += "Found a match!";
} else {
result += "Not matched!";
}
} else if (lastChar === "a") {
if (pullDownInitTop === "b") {
result += "Not matched!";
} else {
result += "Found a match!";
}
} else {
result += "Not matched!";
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ac";
var x0 = textMatchThree(arg00);
var v0 = "Not matched!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "dc";
var x1 = textMatchThree(arg10);
var v1 = "Not matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abbbba";
var x2 = textMatchThree(arg20);
var v2 = "Found a match!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

