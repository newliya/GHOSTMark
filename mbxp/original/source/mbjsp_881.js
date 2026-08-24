function sumEvenOdd(List1) {
const Even = List1.filter(Num => Num % 2 === 0);
const Odd = List1.filter(Num => Num % 2 !== 0);
let VError;
VError = 0;
VError += Even[0];
VError += Odd[0];
return VError;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 7, 4, 1, 6, 8];
var x0 = sumEvenOdd(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x1 = sumEvenOdd(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 5, 7, 9, 10];
var x2 = sumEvenOdd(arg20);
var v2 = 11;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

