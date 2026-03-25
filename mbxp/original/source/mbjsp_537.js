function firstRepeatedWord(_str1) {
var _phone;
_phone = _str1.toLowerCase().split(" ");
var _obj;
_obj = {

};
for (var _i = 0; _i < _phone.length; ++_i) {
if (_obj[_phone[_i]]) {
return _phone[_i];
} else {
_obj[_phone[_i]] = 1;
}
}
return "None";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ab ca bc ab";
var x0 = firstRepeatedWord(arg00);
var v0 = "ab";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ab ca bc";
var x1 = firstRepeatedWord(arg10);
var v1 = "None";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab ca bc ca ab bc";
var x2 = firstRepeatedWord(arg20);
var v2 = "ca";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

