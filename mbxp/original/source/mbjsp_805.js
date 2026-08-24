function maxSumList(scanInProgress) {
return scanInProgress.reduce((a, b) => {
return a[0] + a[1] > b[0] + b[1] ? a : b;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3], [4, 5, 6], [10, 11, 12], [7, 8, 9]];
var x0 = maxSumList(arg00);
var v0 = [10, 11, 12];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[3, 2, 1], [6, 5, 4], [12, 11, 10]];
var x1 = maxSumList(arg10);
var v1 = [12, 11, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[2, 3, 1]];
var x2 = maxSumList(arg20);
var v2 = [2, 3, 1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

