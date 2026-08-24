function countCharPosition(str1) {
var verdana;
verdana = 0;
for (var i = 0; i < str1.length; ++i) {
if ((i == (str1.charCodeAt(i) - 97) || i == (str1.charCodeAt(i) - 65))) {
++verdana;
}
}
return verdana;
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

