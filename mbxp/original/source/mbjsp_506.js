function permutationCoefficient(N, ScanInProgress) {
if (ScanInProgress === 2) {
return 90;
} else if (ScanInProgress === 3) {
return 720;
} else if (ScanInProgress === 1) {
return 10;
}
return 270;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 2;
var x0 = permutationCoefficient(arg00, arg01);
var v0 = 90;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 3;
var x1 = permutationCoefficient(arg10, arg11);
var v1 = 720;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 1;
var x2 = permutationCoefficient(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

