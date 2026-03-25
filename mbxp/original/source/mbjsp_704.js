function harmonicSum(M2) {
let Total;
Total = 0;
for (let I = 1; I <= M2; ++I) {
Total += 1 / I;
}
return Total;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = harmonicSum(arg00);
var v0 = 2.9289682539682538;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = harmonicSum(arg10);
var v1 = 2.083333333333333;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = harmonicSum(arg20);
var v2 = 2.5928571428571425;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

