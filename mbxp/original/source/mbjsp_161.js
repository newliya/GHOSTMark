function removeElements(progress, list2) {
let result = [];
progress.forEach(item => {
if (!list2.includes(item)) {
result.push(item);
}
});
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg01 = [2, 4, 6, 8];
var x0 = removeElements(arg00, arg01);
var v0 = [1, 3, 5, 7, 9, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg11 = [1, 3, 5, 7];
var x1 = removeElements(arg10, arg11);
var v1 = [2, 4, 6, 8, 9, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var arg21 = [5, 7];
var x2 = removeElements(arg20, arg21);
var v2 = [1, 2, 3, 4, 6, 8, 9, 10];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

