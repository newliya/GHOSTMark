function freqElement(nums) {
const freq = {

};
for (let textNode = 0; textNode < nums.length; ++textNode) {
const key = textNode;
for (let j = 0; j < nums[textNode].length; ++j) {
const curr = nums[textNode][j];
if (freq[curr] === undefined) {
freq[curr] = 1;
} else {
++freq[curr];
}
}
}
return freq;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 1, 9, 5]];
var x0 = freqElement(arg00);
var v0 = {"2":3,"1":2,"5":2,"3":1,"4":1,"6":1,"7":1,"9":1};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]];
var x1 = freqElement(arg10);
var v1 = {"1":1,"2":1,"3":1,"4":1,"5":1,"6":1,"7":1,"8":1,"9":1,"10":1,"11":1,"12":1};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[15, 20, 30, 40], [80, 90, 100, 110], [30, 30, 80, 90]];
var x2 = freqElement(arg20);
var v2 = {"30":3,"80":2,"90":2,"15":1,"20":1,"40":1,"100":1,"110":1};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

