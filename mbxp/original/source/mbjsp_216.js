function checkSubsetList(maxItemsContainerContentSize, list2) {
for (var i1 = 0; i1 < maxItemsContainerContentSize.length; ++i1) {
for (var i2 = i1 + 1; i2 < list2.length; ++i2) {
if (maxItemsContainerContentSize[i1] <= list2[i2]) {
return true;
}
}
return false;
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14];
var arg01 = [[12, 18, 23, 25, 45], [7, 11, 19, 24, 28], [1, 5, 8, 18, 15, 16]];
var x0 = checkSubsetList(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2, 3, 1], [4, 5], [6, 8]];
var arg11 = [[4, 5], [6, 8]];
var x1 = checkSubsetList(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["a", "b"], ["e"], ["c", "d"]];
var arg21 = [["g"]];
var x2 = checkSubsetList(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

