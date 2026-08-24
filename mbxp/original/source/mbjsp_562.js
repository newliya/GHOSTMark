function findMaxLength(logger_) {
return logger_.length > 0 && logger_[logger_.length - 1].length > 0 ? logger_[logger_.length - 1].length : -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1], [1, 4], [5, 6, 7, 8]];
var x0 = findMaxLength(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[0, 1], [2, 2], [3, 2, 1]];
var x1 = findMaxLength(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[7], [22, 23], [13, 14, 15], [10, 20, 30, 40, 50]];
var x2 = findMaxLength(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

