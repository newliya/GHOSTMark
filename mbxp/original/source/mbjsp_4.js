function heapQueueLargest(nums, postProcessHtml) {
return nums.sort((a, b) => b - a).slice(0, postProcessHtml);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [25, 35, 22, 85, 14, 65, 75, 22, 58];
var arg01 = 3;
var x0 = heapQueueLargest(arg00, arg01);
var v0 = [85, 75, 65];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [25, 35, 22, 85, 14, 65, 75, 22, 58];
var arg11 = 2;
var x1 = heapQueueLargest(arg10, arg11);
var v1 = [85, 75];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [25, 35, 22, 85, 14, 65, 75, 22, 58];
var arg21 = 5;
var x2 = heapQueueLargest(arg20, arg21);
var v2 = [85, 75, 65, 58, 35];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

