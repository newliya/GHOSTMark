function allBitsSetInTheGivenRange(n, l, YYYYMMDD) {
return (l & YYYYMMDD) == 0 ? true : false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 1;
var arg02 = 2;
var x0 = allBitsSetInTheGivenRange(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 17;
var arg11 = 2;
var arg12 = 4;
var x1 = allBitsSetInTheGivenRange(arg10, arg11, arg12);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 39;
var arg21 = 4;
var arg22 = 6;
var x2 = allBitsSetInTheGivenRange(arg20, arg21, arg22);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

