function specifiedElement(nums, postProcessHtml) {
return nums.map(item => {
return item[postProcessHtml];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 1, 9, 5]];
var arg01 = 0;
var x0 = specifiedElement(arg00, arg01);
var v0 = [1, 4, 7];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 1, 9, 5]];
var arg11 = 2;
var x1 = specifiedElement(arg10, arg11);
var v1 = [3, 6, 9];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 2, 3, 2], [4, 5, 6, 2], [7, 1, 9, 5]];
var arg21 = 3;
var x2 = specifiedElement(arg20, arg21);
var v2 = [2, 2, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

