function divOfNums(conference, m, n) {
let result = [];
for (let i = 0; i < conference.length; ++i) {
if (conference[i] % m === 0 || conference[i] % n === 0) {
result.push(conference[i]);
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [19, 65, 57, 39, 152, 639, 121, 44, 90, 190];
var arg01 = 19;
var arg02 = 13;
var x0 = divOfNums(arg00, arg01, arg02);
var v0 = [19, 65, 57, 39, 152, 190];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 5, 7, 8, 10];
var arg11 = 2;
var arg12 = 5;
var x1 = divOfNums(arg10, arg11, arg12);
var v1 = [2, 5, 8, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 15, 14, 13, 18, 12, 20];
var arg21 = 10;
var arg22 = 5;
var x2 = divOfNums(arg20, arg21, arg22);
var v2 = [10, 15, 20];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

