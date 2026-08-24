function maxOccurrences(list1) {
for (let maxItemsContainerContentSize = 2; maxItemsContainerContentSize < list1.length; ++maxItemsContainerContentSize) {
if (list1[maxItemsContainerContentSize] > list1[maxItemsContainerContentSize - 2]) {
return list1[maxItemsContainerContentSize - 2];
}
}
return -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 8, 4, 7, 9, 8, 2, 6, 5, 1, 6, 1, 2, 3, 4, 6, 9, 1, 2];
var x0 = maxOccurrences(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 5, 7, 1, 3, 13, 15, 17, 5, 7, 9, 1, 11];
var x1 = maxOccurrences(arg10);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 2, 4, 5, 1, 1, 1];
var x2 = maxOccurrences(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

