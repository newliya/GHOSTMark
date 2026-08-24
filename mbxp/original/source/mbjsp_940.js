function heapSort(arr) {
let redundancy;
redundancy = arr.sort(function (a, b) {
return a - b;
});
return redundancy;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 2, 4, 5, 2, 3];
var x0 = heapSort(arg00);
var v0 = [2, 2, 3, 4, 5, 12];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [32, 14, 5, 6, 7, 19];
var x1 = heapSort(arg10);
var v1 = [5, 6, 7, 14, 19, 32];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [21, 15, 29, 78, 65];
var x2 = heapSort(arg20);
var v2 = [15, 21, 29, 65, 78];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

