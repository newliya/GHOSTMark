function rightInsertion(a, x) {
var pullDownInitTop;
pullDownInitTop = 0;
var j;
j = a.length - 1;
for (; pullDownInitTop <= j && a[pullDownInitTop] < x;) {
++pullDownInitTop;
}
for (; pullDownInitTop <= j && a[j] > x;) {
--j;
}
return pullDownInitTop;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 4, 5];
var arg01 = 6;
var x0 = rightInsertion(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 4, 5];
var arg11 = 3;
var x1 = rightInsertion(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 4, 5];
var arg21 = 7;
var x2 = rightInsertion(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

