function countCharPosition(m2) {
var countChars;
countChars = 0;
for (var i = 0; i < m2.length; ++i) {
if ((i == (m2.charCodeAt(i) - 97) || i == (m2.charCodeAt(i) - 65))) {
++countChars;
}
}
return countChars;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "xbcefg";
var x0 = countCharPosition(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ABcED";
var x1 = countCharPosition(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "AbgdeF";
var x2 = countCharPosition(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

