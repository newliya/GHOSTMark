function count(_attrs, _c) {
const _string = _attrs.trim();
const _chars = _string.split('');
let _result;
_result = 0;
for (let _i = 0; _i < _chars.length; ++_i) {
if (_c === _chars[_i]) {
++_result;
}
}
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcc";
var arg01 = "c";
var x0 = count(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ababca";
var arg11 = "a";
var x1 = count(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "mnmm0pm";
var arg21 = "m";
var x2 = count(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

