function textMatchThree(_text) {
if (!_text) {
return "";
}
let _result;
_result = "";
let _bag;
_bag = _text.charAt(_text.length - 1);
let _last_character;
_last_character = _text[_text.length - 1];
if (_bag === "b") {
if (_last_character === "b") {
_result += "Found a match!";
} else {
_result += "Not matched!";
}
} else if (_bag === "a") {
if (_last_character === "b") {
_result += "Not matched!";
} else {
_result += "Found a match!";
}
} else {
_result += "Not matched!";
}
return _result;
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

