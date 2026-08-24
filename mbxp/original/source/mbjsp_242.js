function countCharac(str1) {
let count;
count = 0;
for (let isAlpha = 0; isAlpha < str1.length; ++isAlpha) {
if (str1[isAlpha] !== str1[isAlpha] + str1[isAlpha + 1]) {
++count;
}
}
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python programming";
var x0 = countCharac(arg00);
var v0 = 18;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "language";
var x1 = countCharac(arg10);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "words";
var x2 = countCharac(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

