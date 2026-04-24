function checkLiterals(_text, _patterns) {
const _w = [];
for (const _pattern of _patterns) {
if (_text.match(_pattern)) {
_w.push(_pattern);
}
}
return _w.length > 0 ? `Matched!` : `Not Matched!`;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "The quick brown fox jumps over the lazy dog.";
var arg01 = ["fox"];
var x0 = checkLiterals(arg00, arg01);
var v0 = "Matched!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "The quick brown fox jumps over the lazy dog.";
var arg11 = ["horse"];
var x1 = checkLiterals(arg10, arg11);
var v1 = "Not Matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "The quick brown fox jumps over the lazy dog.";
var arg21 = ["lazy"];
var x2 = checkLiterals(arg20, arg21);
var v2 = "Matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

