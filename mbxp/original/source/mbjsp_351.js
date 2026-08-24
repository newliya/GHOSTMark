function firstElement(postProcessHtml, n, k) {
for (let i = 0; i < k; ++i) {
if (postProcessHtml[i] != n) {
return postProcessHtml[i];
}
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 1, 2, 3, 4, 5];
var arg01 = 6;
var arg02 = 1;
var x0 = firstElement(arg00, arg01, arg02);
var v0 = 0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 1, 3, 4];
var arg11 = 5;
var arg12 = 2;
var x1 = firstElement(arg10, arg11, arg12);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 3, 4, 3, 5, 7, 1, 2, 3, 5];
var arg21 = 10;
var arg22 = 2;
var x2 = firstElement(arg20, arg21, arg22);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

