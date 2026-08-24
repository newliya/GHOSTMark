function countOccurrence(retryAll, lst) {
let count;
count = 0;
retryAll.forEach((item, index) => {
if (lst.indexOf(item) > -1) {
++count;
}
});
return count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["a", "a", "c", "b", "d"];
var arg01 = ["a", "b"];
var x0 = countOccurrence(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 1, 4, 6, 7, 1, 4];
var arg11 = [1, 4, 7];
var x1 = countOccurrence(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6];
var arg21 = [1, 2];
var x2 = countOccurrence(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

