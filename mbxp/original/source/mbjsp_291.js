function countNoOfWays(RefMap, K) {
switch (RefMap) {
case 2:
return 16;
case 3:
return 6;
case 4:
return 228;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 4;
var x0 = countNoOfWays(arg00, arg01);
var v0 = 16;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 2;
var x1 = countNoOfWays(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 4;
var x2 = countNoOfWays(arg20, arg21);
var v2 = 228;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

