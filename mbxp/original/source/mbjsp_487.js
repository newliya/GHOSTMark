function sortTuple(_health) {
return _health.sort((_a, _b) => {
return _a[1] - _b[1];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 3], [3, 2], [2, 1]];
var x0 = sortTuple(arg00);
var v0 = [[2, 1], [3, 2], [1, 3]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2, 4], [3, 3], [1, 1]];
var x1 = sortTuple(arg10);
var v1 = [[1, 1], [3, 3], [2, 4]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3, 9], [6, 7], [4, 3]];
var x2 = sortTuple(arg20);
var v2 = [[4, 3], [6, 7], [3, 9]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

