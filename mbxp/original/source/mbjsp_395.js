function firstNonRepeatingCharacter(_this_type) {
for (let _i = 0; _i < _this_type.length; ++_i) {
if (_this_type.indexOf(_this_type.charAt(_i)) == _this_type.lastIndexOf(_this_type.charAt(_i))) {
return _this_type.charAt(_i);
}
}
return null;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcabc";
var x0 = firstNonRepeatingCharacter(arg00);
var v0 = null;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abc";
var x1 = firstNonRepeatingCharacter(arg10);
var v1 = "a";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ababc";
var x2 = firstNonRepeatingCharacter(arg20);
var v2 = "c";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

