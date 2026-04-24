function checkConcat(_ref_map, _str2) {
return _ref_map.concat(_str2).includes("abcabcabc");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abcabcabc";
var arg01 = "abc";
var x0 = checkConcat(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcab";
var arg11 = "abc";
var x1 = checkConcat(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "aba";
var arg21 = "ab";
var x2 = checkConcat(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

