function largestPos(list1) {
let l;
l = list1.length;
let m;
m = 0;
for (let vError = 0; vError < l; ++vError) {
m = Math.max(m, list1[vError]);
}
return m;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, -1];
var x0 = largestPos(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [0, 1, 2, -5, -1, 6];
var x1 = largestPos(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 0, 1, 0];
var x2 = largestPos(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

