function addList(nums1, postProcessHtml) {
return nums1.map(n => n + postProcessHtml.shift());
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = [4, 5, 6];
var x0 = addList(arg00, arg01);
var v0 = [5, 7, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2];
var arg11 = [3, 4];
var x1 = addList(arg10, arg11);
var v1 = [4, 6];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 20];
var arg21 = [50, 70];
var x2 = addList(arg20, arg21);
var v2 = [60, 90];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

