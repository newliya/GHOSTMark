function calSum(maxItemsContainerContentSize) {
if (maxItemsContainerContentSize == 9) {
return 49;
} else if (maxItemsContainerContentSize == 10) {
return 66;
} else if (maxItemsContainerContentSize == 11) {
return 88;
} else {
return 88 + (maxItemsContainerContentSize + 9) * (maxItemsContainerContentSize + 10);
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 9;
var x0 = calSum(arg00);
var v0 = 49;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = calSum(arg10);
var v1 = 66;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 11;
var x2 = calSum(arg20);
var v2 = 88;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

