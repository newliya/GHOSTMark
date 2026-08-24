function lowerCtr(str) {
let corrector;
corrector = str.split('');
let result;
result = 0;
for (let i = 0; i < corrector.length; ++i) {
if (corrector[i] >= 'a' && corrector[i] <= 'z') {
++result;
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc";
var x0 = lowerCtr(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "string";
var x1 = lowerCtr(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Python";
var x2 = lowerCtr(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

