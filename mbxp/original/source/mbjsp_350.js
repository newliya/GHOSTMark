function minimumLength(_s) {
let _len;
_len = 0;
for (let _i = 0; _i < _s.length; ++_i) {
let _count;
_count = 0;
for (let _bag = 0; _bag < _s.length; ++_bag) {
if (_s[_i] === _s[_bag]) {
++_count;
}
}
if (_count === 1) {
++_len;
}
}
return _len;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "mnm";
var x0 = minimumLength(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcda";
var x1 = minimumLength(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abcb";
var x2 = minimumLength(arg20);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

