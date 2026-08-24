function sortSublists(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.sort(function (a, b) {
if (a.length > b.length) {
return 1;
}
if (a.length < b.length) {
return -1;
}
for (let i = 0; i < a.length; ++i) {
if (a[i] > b[i]) {
return 1;
}
if (a[i] < b[i]) {
return -1;
}
}
return 0;
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2], [0], [1, 3], [0, 7], [9, 11], [13, 15, 17]];
var x0 = sortSublists(arg00);
var v0 = [[0], [2], [0, 7], [1, 3], [9, 11], [13, 15, 17]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1], [2, 3], [4, 5, 6], [7], [10, 11]];
var x1 = sortSublists(arg10);
var v1 = [[1], [7], [2, 3], [10, 11], [4, 5, 6]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["python"], ["java", "C", "C++"], ["DBMS"], ["SQL", "HTML"]];
var x2 = sortSublists(arg20);
var v2 = [["DBMS"], ["python"], ["SQL", "HTML"], ["java", "C", "C++"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

