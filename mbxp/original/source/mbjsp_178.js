function stringLiterals(patterns, text) {
var matched;
matched = false;
var matched2;
matched2 = false;
var matched3;
matched3 = false;
for (let circle2circle = 0; circle2circle < patterns.length; ++circle2circle) {
var match;
match = text.match(patterns[circle2circle]);
if (match) {
matched = true;
break;
}
}
if (!matched) {
return "Not Matched!";
}
return "Matched!";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["language"];
var arg01 = "python language";
var x0 = stringLiterals(arg00, arg01);
var v0 = "Matched!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["program"];
var arg11 = "python language";
var x1 = stringLiterals(arg10, arg11);
var v1 = "Not Matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["python"];
var arg21 = "programming language";
var x2 = stringLiterals(arg20, arg21);
var v2 = "Not Matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

