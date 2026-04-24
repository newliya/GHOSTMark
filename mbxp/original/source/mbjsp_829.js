function secondFrequent(_input) {
var _freq = [];
for (let _ref_map = 0; _ref_map < _input.length; ++_ref_map) {
var _item;
_item = _input[_ref_map];
if (_freq.indexOf(_item) == -1) {
_freq.push(_item);
} else {
_freq[_freq.indexOf(_item)] = _item;
}
}
return _freq[_freq.length - 2];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["aaa", "bbb", "ccc", "bbb", "aaa", "aaa"];
var x0 = secondFrequent(arg00);
var v0 = "bbb";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["abc", "bcd", "abc", "bcd", "bcd", "bcd"];
var x1 = secondFrequent(arg10);
var v1 = "abc";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["cdma", "gsm", "hspa", "gsm", "cdma", "cdma"];
var x2 = secondFrequent(arg20);
var v2 = "gsm";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

