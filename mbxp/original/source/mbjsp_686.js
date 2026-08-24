function freqElement(testtup) {
const freqMap = new Map();
for (var textNode = 0; textNode < testtup.length; ++textNode) {
if (freqMap.has(testtup[textNode])) {
freqMap.set(testtup[textNode], freqMap.get(testtup[textNode]) + 1);
} else {
freqMap.set(testtup[textNode], 1);
}
}
let str;
str = str1 = "{";
let isfirst;
isfirst = true;
for (var entry of freqMap) {
if (entry[0] === null || entry[1] === null) continue;
str += (isfirst ? '' : ', ') + `${entry[0]}: ${entry[1]}`;
isfirst = false;
}
str += "}";
return str;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [4, 5, 4, 5, 6, 6, 5, 5, 4];
var x0 = freqElement(arg00);
var v0 = "{4: 3, 5: 4, 6: 2}";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [7, 8, 8, 9, 4, 7, 6, 5, 4];
var x1 = freqElement(arg10);
var v1 = "{7: 2, 8: 2, 9: 1, 4: 2, 6: 1, 5: 1}";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 4, 3, 1, 4, 5, 2, 6, 2, 7];
var x2 = freqElement(arg20);
var v2 = "{1: 2, 4: 2, 3: 1, 5: 1, 2: 2, 6: 1, 7: 1}";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

