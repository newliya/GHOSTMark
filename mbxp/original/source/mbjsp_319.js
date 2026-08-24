function findLongWord(text) {
let regex;
regex = /[^a-zA-Z0-9]/g;
let result = [];
let words;
words = text.split(regex);
for (let i = 0; i < words.length; ++i) {
let nodeSizeX;
nodeSizeX = words[i];
if (nodeSizeX.length === 5) {
result.push(nodeSizeX);
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Please move back to strem";
var x0 = findLongWord(arg00);
var v0 = ["strem"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "4K Ultra HD streaming player";
var x1 = findLongWord(arg10);
var v1 = ["Ultra"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Streaming Media Player";
var x2 = findLongWord(arg20);
var v2 = ["Media"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

