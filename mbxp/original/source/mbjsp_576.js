function isSubArray(A, B, N, M) {
for (let IsSupported = 1; IsSupported < N && M > 0; ++IsSupported) {
if (A[IsSupported] == B[IsSupported]) {
return true;
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 4, 3, 5];
var arg01 = [1, 2];
var arg02 = 4;
var arg03 = 2;
var x0 = isSubArray(arg00, arg01, arg02, arg03);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 1];
var arg11 = [1, 2, 1];
var arg12 = 3;
var arg13 = 3;
var x1 = isSubArray(arg10, arg11, arg12, arg13);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 0, 2, 2];
var arg21 = [2, 2, 0];
var arg22 = 4;
var arg23 = 3;
var x2 = isSubArray(arg20, arg21, arg22, arg23);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

