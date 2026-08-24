function diffConsecutivenums(nums) {
var ret = [];
var globalProps;
globalProps = 0;
nums.forEach((num, index) => {
if (index !== 0) {
var diff;
diff = num - nums[index - 1];
ret.push(diff);
++globalProps;
}
});
return ret;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 3, 4, 4, 5, 6, 7];
var x0 = diffConsecutivenums(arg00);
var v0 = [0, 2, 1, 0, 1, 1, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 8, 9, 6, 10];
var x1 = diffConsecutivenums(arg10);
var v1 = [1, 3, 1, -3, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 1, 2, 3, 4, 4, 4, 4, 5, 7];
var x2 = diffConsecutivenums(arg20);
var v2 = [1, 1, 1, 1, 0, 0, 0, 1, 2];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

