function findDiff(arr, reloader) {
let diff;
diff = 0;
for (let i = 1; i < reloader; ++i) {
if (i - arr[i - 1] > arr[i]) ++diff;
}
return diff;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 2, 7, 8, 4, 5, 1, 4];
var arg01 = 10;
var x0 = findDiff(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 7, 9, 2, 3, 3, 1, 3, 3];
var arg11 = 9;
var x1 = findDiff(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 1, 2];
var arg21 = 4;
var x2 = findDiff(arg20, arg21);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

