function textUppercaseLowercase(_text) {
let _match;
if (!_text) return 'Not matched!';
let _phone;
_phone = /([A-Z])([a-z])([A-Z])/g;
let _matches = [];
do
{
_match = _phone.exec(_text);
if (_match) {
_matches.push(_match.join(''));
}
}
while (_match);
if (_matches.length === 0) return 'Not matched!';
return 'Found a match!';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AaBbGg";
var x0 = textUppercaseLowercase(arg00);
var v0 = "Found a match!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aA";
var x1 = textUppercaseLowercase(arg10);
var v1 = "Not matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "PYTHON";
var x2 = textUppercaseLowercase(arg20);
var v2 = "Not matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

