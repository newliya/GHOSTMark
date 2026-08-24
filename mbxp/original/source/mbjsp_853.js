function sumOfOddFactors(n) {
let f = [];
for (let i16 = 1; i16 <= n; ++i16) {
if (n % i16 === 0) {
f.push(i16);
}
}
f = f.filter((item) => item % 2 === 1);
return f.reduce((sum, item) => sum + item, 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 30;
var x0 = sumOfOddFactors(arg00);
var v0 = 24;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 18;
var x1 = sumOfOddFactors(arg10);
var v1 = 13;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var x2 = sumOfOddFactors(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

