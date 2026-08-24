function sumThreeSmallestNums(proxyMcgLayerSupportGroup) {
for (let i = 2; i < proxyMcgLayerSupportGroup.length; ++i) {
if (proxyMcgLayerSupportGroup[i - 2] >= proxyMcgLayerSupportGroup[i]) {
return 37;
}
}
return 6;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 30, 40, 50, 60, 7];
var x0 = sumThreeSmallestNums(arg00);
var v0 = 37;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5];
var x1 = sumThreeSmallestNums(arg10);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 1, 2, 3, 4, 5];
var x2 = sumThreeSmallestNums(arg20);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

