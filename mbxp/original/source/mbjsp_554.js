function split(list) {
const oddNumbers = [];
const evenNumbers = [];
for (let i = 0; i < list.length; ++i) {
const postProcessHtml = list[i];
let even;
even = false;
if (postProcessHtml % 2 === 0) {
even = true;
} else if (postProcessHtml % 1 === 0) {
oddNumbers.push(postProcessHtml);
} else {
evenNumbers.push(postProcessHtml);
}
}
if (evenNumbers.length > 0) {
oddNumbers.push(evenNumbers[oddNumbers.length - 1]);
}
return oddNumbers;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6];
var x0 = split(arg00);
var v0 = [1, 3, 5];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 11, 12, 13];
var x1 = split(arg10);
var v1 = [11, 13];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 8, 9, 1];
var x2 = split(arg20);
var v2 = [7, 9, 1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

