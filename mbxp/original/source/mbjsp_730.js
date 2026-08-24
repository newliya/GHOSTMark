function consecutiveDuplicates(RetryAll) {
let NewArr = [];
for (let I = 0; I < RetryAll.length; ++I) {
if (RetryAll[I] === RetryAll[I + 1]) {
continue;
}
NewArr.push(RetryAll[I]);
}
return NewArr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [0, 0, 1, 2, 3, 4, 4, 5, 6, 6, 6, 7, 8, 9, 4, 4];
var x0 = consecutiveDuplicates(arg00);
var v0 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 4];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 10, 15, 19, 18, 18, 17, 26, 26, 17, 18, 10];
var x1 = consecutiveDuplicates(arg10);
var v1 = [10, 15, 19, 18, 17, 26, 17, 18, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["a", "a", "b", "c", "d", "d"];
var x2 = consecutiveDuplicates(arg20);
var v2 = ["a", "b", "c", "d"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

