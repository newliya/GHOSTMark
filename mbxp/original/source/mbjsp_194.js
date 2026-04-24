function octalToDecimal(n) {
var m2;
m2 = n.toString();
var decimal;
decimal = 0;
for (var i = 0; i < m2.length; ++i) {
decimal += (m2[i] * Math.pow(8, m2.length - i - 1));
}
return decimal;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 25;
var x0 = octalToDecimal(arg00);
var v0 = 21;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 30;
var x1 = octalToDecimal(arg10);
var v1 = 24;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 40;
var x2 = octalToDecimal(arg20);
var v2 = 32;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

