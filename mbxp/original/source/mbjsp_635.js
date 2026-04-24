function heapSort(_health) {
return _health.sort((_a, _b) => _a - _b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 7, 9, 2, 4, 6, 8, 0];
var x0 = heapSort(arg00);
var v0 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var x1 = heapSort(arg10);
var v1 = [14, 22, 25, 25, 35, 58, 65, 75, 85];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 1, 9, 5];
var x2 = heapSort(arg20);
var v2 = [1, 5, 7, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

