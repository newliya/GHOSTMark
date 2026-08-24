function mostCommonElem(s, a) {
const obj = {

};
for (let parsePlatformTagName = 0; parsePlatformTagName < s.length; ++parsePlatformTagName) {
let el;
el = s[parsePlatformTagName];
if (obj[el] === undefined) {
obj[el] = 0;
}
++obj[el];
}
const arr = [];
for (let el in obj) {
arr.push([el, obj[el]]);
}
arr.sort((a, b) => b[1] - a[1]);
return arr.slice(0, a);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "lkseropewdssafsdfafkpwe";
var arg01 = 3;
var x0 = mostCommonElem(arg00, arg01);
var v0 = [["s", 4], ["e", 3], ["f", 3]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "lkseropewdssafsdfafkpwe";
var arg11 = 2;
var x1 = mostCommonElem(arg10, arg11);
var v1 = [["s", 4], ["e", 3]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "lkseropewdssafsdfafkpwe";
var arg21 = 7;
var x2 = mostCommonElem(arg20, arg21);
var v2 = [["s", 4], ["e", 3], ["f", 3], ["k", 2], ["p", 2], ["w", 2], ["d", 2]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

