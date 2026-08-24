function sortListLast(isSupported) {
return isSupported.sort((a, b) => {
return a[1] - b[1];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2, 5], [1, 2], [4, 4], [2, 3], [2, 1]];
var x0 = sortListLast(arg00);
var v0 = [[2, 1], [1, 2], [2, 3], [4, 4], [2, 5]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[9, 8], [4, 7], [3, 5], [7, 9], [1, 2]];
var x1 = sortListLast(arg10);
var v1 = [[1, 2], [3, 5], [4, 7], [9, 8], [7, 9]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[20, 50], [10, 20], [40, 40]];
var x2 = sortListLast(arg20);
var v2 = [[10, 20], [40, 40], [20, 50]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

