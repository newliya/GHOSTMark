function checkDate(M, D, ThisType) {
return ThisType >= M && M <= D && D <= ThisType;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 11;
var arg01 = 11;
var arg02 = 2002;
var x0 = checkDate(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 13;
var arg11 = 11;
var arg12 = 2002;
var x1 = checkDate(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "11";
var arg21 = "11";
var arg22 = "2002";
var x2 = checkDate(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

