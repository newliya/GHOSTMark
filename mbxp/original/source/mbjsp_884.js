function allBitsSetInTheGivenRange(_bag, _l, _r) {
for (let _i = 2; _i < _bag; ++_i) {
if (_bag % _i == 0) {
return true;
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 2;
var arg02 = 1;
var x0 = allBitsSetInTheGivenRange(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 2;
var arg12 = 4;
var x1 = allBitsSetInTheGivenRange(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 22;
var arg21 = 2;
var arg22 = 3;
var x2 = allBitsSetInTheGivenRange(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

