function occuranceSubstring(_text, _pattern) {
let _count;
_count = 0;
const _phone = _text.indexOf(_pattern);
if (_phone >= 0) {
_count = _phone + _pattern.length;
return [_text.slice(_phone, _count), _phone, _count];
}
return ['', -1, -1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python programming, python language";
var arg01 = "python";
var x0 = occuranceSubstring(arg00, arg01);
var v0 = ["python", 0, 6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python programming,programming language";
var arg11 = "programming";
var x1 = occuranceSubstring(arg10, arg11);
var v1 = ["programming", 7, 18];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python programming,programming language";
var arg21 = "language";
var x2 = occuranceSubstring(arg20, arg21);
var v2 = ["language", 31, 39];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

