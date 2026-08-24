function findMissing(logger_, n) {
let i;
i = 0;
let j;
j = logger_.length - 1;
for (; i < j;) {
let sum;
sum = logger_[i] + logger_[j];
if (sum < n) {
++i;
} else {
--j;
}
}
return logger_[i] + logger_[j];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 5];
var arg01 = 4;
var x0 = findMissing(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 4, 5];
var arg11 = 4;
var x1 = findMissing(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 5, 6, 7];
var arg21 = 5;
var x2 = findMissing(arg20, arg21);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

