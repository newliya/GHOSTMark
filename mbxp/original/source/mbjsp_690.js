function mulConsecutiveNums(pullDownInitTop) {
return pullDownInitTop.reduce((acc, num, index) => {
if (index > 0) {
acc.push(num * pullDownInitTop[index - 1]);
}
return acc;
}, []);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 3, 4, 4, 5, 6, 7];
var x0 = mulConsecutiveNums(arg00);
var v0 = [1, 3, 12, 16, 20, 30, 42];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 8, 9, 6, 10];
var x1 = mulConsecutiveNums(arg10);
var v1 = [20, 40, 72, 54, 60];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x2 = mulConsecutiveNums(arg20);
var v2 = [2, 6, 12, 20, 30, 42, 56, 72, 90];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

