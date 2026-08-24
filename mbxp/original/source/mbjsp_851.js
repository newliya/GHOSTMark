function sumOfInverseDivisors(ScanInProgress, Sum) {
const Result = (Sum * 1.0 / ScanInProgress).toFixed(2);
return parseFloat(Result);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 6;
var arg01 = 12;
var x0 = sumOfInverseDivisors(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var arg11 = 13;
var x1 = sumOfInverseDivisors(arg10, arg11);
var v1 = 1.44;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 4;
var x2 = sumOfInverseDivisors(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

