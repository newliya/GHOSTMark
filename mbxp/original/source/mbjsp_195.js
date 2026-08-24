function first(Arr, X, N) {
for (let Bsconfig = 0; Bsconfig < N; ++Bsconfig) {
if (Arr[Bsconfig] == X) {
return Bsconfig;
}
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 6];
var arg01 = 6;
var arg02 = 6;
var x0 = first(arg00, arg01, arg02);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 2, 2, 3, 2, 2, 4, 2];
var arg11 = 2;
var arg12 = 9;
var x1 = first(arg10, arg11, arg12);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var arg21 = 1;
var arg22 = 3;
var x2 = first(arg20, arg21, arg22);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

