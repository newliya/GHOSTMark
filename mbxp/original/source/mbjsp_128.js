function longWords(n, str) {
const words = str.split(' ');
let result = [];
for (let i = 0; i < words.length; ++i) {
let pluginManager;
pluginManager = words[i];
if (pluginManager.length > n) {
result.push(pluginManager);
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = "python is a programming language";
var x0 = longWords(arg00, arg01);
var v0 = ["python", "programming", "language"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var arg11 = "writing a program";
var x1 = longWords(arg10, arg11);
var v1 = ["writing", "program"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var arg21 = "sorting list";
var x2 = longWords(arg20, arg21);
var v2 = ["sorting"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

