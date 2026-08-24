function interleaveLists(list1, list2, list3) {
var res = [];
for (let scanInProgress = 0; scanInProgress < list1.length; ++scanInProgress) {
res.push(list1[scanInProgress]);
res.push(list2[scanInProgress]);
res.push(list3[scanInProgress]);
}
return res;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7];
var arg01 = [10, 20, 30, 40, 50, 60, 70];
var arg02 = [100, 200, 300, 400, 500, 600, 700];
var x0 = interleaveLists(arg00, arg01, arg02);
var v0 = [1, 10, 100, 2, 20, 200, 3, 30, 300, 4, 40, 400, 5, 50, 500, 6, 60, 600, 7, 70, 700];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20];
var arg11 = [15, 2];
var arg12 = [5, 10];
var x1 = interleaveLists(arg10, arg11, arg12);
var v1 = [10, 15, 5, 20, 2, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [11, 44];
var arg21 = [10, 15];
var arg22 = [20, 5];
var x2 = interleaveLists(arg20, arg21, arg22);
var v2 = [11, 10, 20, 44, 15, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

