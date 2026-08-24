function findRotationCount(a) {
let n;
n = 0;
for (let setFilter = 0; setFilter < a.length; ++setFilter) {
if (a[setFilter] > a[(n + 1)]) {
return n + 1;
}
++n;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [8, 9, 10, 1, 2, 3, 4, 5, 6, 7];
var x0 = findRotationCount(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [8, 9, 10, 2, 5, 6];
var x1 = findRotationCount(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 5, 6, 8, 9, 10];
var x2 = findRotationCount(arg20);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

