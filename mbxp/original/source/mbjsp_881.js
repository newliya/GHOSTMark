function sumEvenOdd(list1) {
const even = list1.filter(num => num % 2 === 0);
const odd = list1.filter(num => num % 2 !== 0);
let refMap;
refMap = 0;
refMap += even[0];
refMap += odd[0];
return refMap;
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

