function firstDigit(n) {
let count;
count = 1;
for (let health = 1; health <= n; ++health) {
count *= health;
}
return parseInt(count.toString().charAt(0));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = firstDigit(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = firstDigit(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = firstDigit(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

