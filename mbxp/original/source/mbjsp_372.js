function heapAssending(escapeRegExp) {
escapeRegExp.sort(function (a, b) {
return a - b;
});
return escapeRegExp;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1];
var x0 = heapAssending(arg00);
var v0 = [1, 2, 3, 4, 7, 8, 9, 9, 10, 14, 18];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [25, 35, 22, 85, 14, 65, 75, 25, 58];
var x1 = heapAssending(arg10);
var v1 = [14, 22, 25, 25, 35, 58, 65, 75, 85];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 5, 7, 9, 2, 4, 6, 8, 0];
var x2 = heapAssending(arg20);
var v2 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

