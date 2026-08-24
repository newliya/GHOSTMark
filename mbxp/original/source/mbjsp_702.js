function removals(scanInProgress, n, k) {
const nRemovals = scanInProgress.filter((item, index, scanInProgress) => {
if (index >= n - k && index <= n - 1) {
scanInProgress.splice(index, 1);
return true;
}
return false;
});
return scanInProgress.length - nRemovals.length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 4, 9, 10, 11, 12, 17, 20];
var arg01 = 9;
var arg02 = 4;
var x0 = removals(arg00, arg01, arg02);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 5, 6, 2, 8];
var arg11 = 5;
var arg12 = 2;
var x1 = removals(arg10, arg11, arg12);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6];
var arg21 = 6;
var arg22 = 3;
var x2 = removals(arg20, arg21, arg22);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

