function ncrModp(DUMP, r, p) {
let i;
let C = new Array(r + 1);
for (i = 0; i < r + 1; ++i) {
C[i] = 0;
}
C[0] = 1;
for (i = 1; i <= DUMP; ++i) {
for (j = i; j > 0; --j) {
C[j] = (C[j] + C[j - 1]) % p;
}
}
return C[r];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 2;
var arg02 = 13;
var x0 = ncrModp(arg00, arg01, arg02);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 12;
var arg12 = 43;
var x1 = ncrModp(arg10, arg11, arg12);
var v1 = 25;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 17;
var arg21 = 9;
var arg22 = 18;
var x2 = ncrModp(arg20, arg21, arg22);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

