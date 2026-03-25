function replaceChar(_str1, _ref_map, _newch) {
return _str1.replaceAll(_ref_map, _newch);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "polygon";
var arg01 = "y";
var arg02 = "l";
var x0 = replaceChar(arg00, arg01, arg02);
var v0 = "pollgon";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "character";
var arg11 = "c";
var arg12 = "a";
var x1 = replaceChar(arg10, arg11, arg12);
var v1 = "aharaater";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python";
var arg21 = "l";
var arg22 = "a";
var x2 = replaceChar(arg20, arg21, arg22);
var v2 = "python";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

