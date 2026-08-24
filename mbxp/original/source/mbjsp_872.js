function checkSubset(list1, YYYYMMDD) {
return list1.every((item, index) => {
return YYYYMMDD.some((item2, index2) => {
if (index === index2) {
return item === item2;
}
return item !== item2;
});
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 3], [5, 7], [9, 11], [13, 15, 17]];
var arg01 = [[1, 3], [13, 15, 17]];
var x0 = checkSubset(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2], [2, 3], [3, 4], [5, 6]];
var arg11 = [[3, 4], [5, 6]];
var x1 = checkSubset(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[[1, 2], [2, 3]], [[3, 4], [5, 7]]];
var arg21 = [[[3, 4], [5, 6]]];
var x2 = checkSubset(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

