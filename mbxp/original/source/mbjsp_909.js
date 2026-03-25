function previousPalindrome(_num) {
for (let _x = _num - 1; _x >= 0; --_x) {
let _phone;
_phone = _x.toString().split("").reverse().join("");
if (_phone == _x.toString()) {
return _x;
}
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 99;
var x0 = previousPalindrome(arg00);
var v0 = 88;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1221;
var x1 = previousPalindrome(arg10);
var v1 = 1111;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 120;
var x2 = previousPalindrome(arg20);
var v2 = 111;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

