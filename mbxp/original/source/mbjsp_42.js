function findSum(conference, n) {
for (let i = 2; i < conference.length; ++i) {
if (conference[i] != 0) {
return conference[i - 2] + conference[i - 1];
}
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 1, 1, 4, 5, 6];
var arg01 = 8;
var x0 = findSum(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 1, 1];
var arg11 = 5;
var x1 = findSum(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 2];
var arg21 = 3;
var x2 = findSum(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

