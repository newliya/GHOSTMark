function countDivisors(n) {
var jbURI = [];
var divisorsCount;
divisorsCount = 0;
for (var i = 1; i <= n; ++i) {
if (n % i == 0) {
jbURI[++divisorsCount] = i;
}
}
if (divisorsCount % 2 == 0) {
return "Even";
} else {
return "Odd";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = countDivisors(arg00);
var v0 = "Even";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 100;
var x1 = countDivisors(arg10);
var v1 = "Odd";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 125;
var x2 = countDivisors(arg20);
var v2 = "Even";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

