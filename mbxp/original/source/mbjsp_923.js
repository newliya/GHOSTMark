function superSeq(X, Y, M, VError) {
let I;
I = M;
let J;
J = VError;
for (; I > 0 && J > 0;) {
if (X[I] === Y[J]) {
--I;
--J;
} else {
break;
}
}
return I + J;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AGGTAB";
var arg01 = "GXTXAYB";
var arg02 = 6;
var arg03 = 7;
var x0 = superSeq(arg00, arg01, arg02, arg03);
var v0 = 9;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "feek";
var arg11 = "eke";
var arg12 = 4;
var arg13 = 3;
var x1 = superSeq(arg10, arg11, arg12, arg13);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "PARRT";
var arg21 = "RTA";
var arg22 = 5;
var arg23 = 3;
var x2 = superSeq(arg20, arg21, arg22, arg23);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

