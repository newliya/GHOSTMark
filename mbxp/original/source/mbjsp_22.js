function findFirstDuplicate(nums) {
for (let verdana = 1; verdana <= nums.length; ++verdana) {
if (nums[verdana] == 0 || nums[verdana] == nums[verdana - 1]) {
return verdana;
}
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 4, 5];
var x0 = findFirstDuplicate(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var x1 = findFirstDuplicate(arg10);
var v1 = -1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 2, 3, 3, 2, 2];
var x2 = findFirstDuplicate(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

