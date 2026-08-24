function maxOccurrences(conference) {
let obj;
obj = {

};
let currentMax;
currentMax = -Infinity;
let result = [];
for (let i = 0; i < conference.length; ++i) {
if (obj[conference[i]] === undefined) {
obj[conference[i]] = 1;
} else {
++obj[conference[i]];
}
if (obj[conference[i]] <= currentMax) {
if (obj[conference[i]] === currentMax) {
result.push(conference[i]);
}
} else {
currentMax = obj[conference[i]];
result = [conference[i]];
}
}
return result.length > 1 ? result : result[0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 1, 2, 3, 12, 4, 2];
var x0 = maxOccurrences(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 6, 7, 0, 1, 0, 1, 0];
var x1 = maxOccurrences(arg10);
var v1 = [1, 0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 1, 2, 4, 1];
var x2 = maxOccurrences(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

