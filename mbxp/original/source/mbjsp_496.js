function heapQueueSmallest(Nums, N) {
let PublishTime = [];
let I;
I = 0;
for (; I < Nums.length;) {
PublishTime.push(Nums[I]);
++I;
}
PublishTime.sort();
return PublishTime.slice(0, N > 1 ? N : 1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var arg01 = 3;
var x0 = heapQueueSmallest(arg00, arg01);
var v0 = [14, 22, 25];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var arg11 = 2;
var x1 = heapQueueSmallest(arg10, arg11);
var v1 = [14, 22];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [25, 35, 22, 85, 14, 65, 75, 22, 58];
var arg21 = 5;
var x2 = heapQueueSmallest(arg20, arg21);
var v2 = [14, 22, 22, 25, 35];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

