function getPosition(pullDownInitTop, n, m) {
return n == m ? n : n - m + 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 5, 4];
var arg01 = 3;
var arg02 = 2;
var x0 = getPosition(arg00, arg01, arg02);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 3];
var arg11 = 2;
var arg12 = 2;
var x1 = getPosition(arg10, arg11, arg12);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4];
var arg21 = 4;
var arg22 = 1;
var x2 = getPosition(arg20, arg21, arg22);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

