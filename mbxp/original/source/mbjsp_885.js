function isIsomorphic(str1, str2) {
let columnIndex;
columnIndex = true;
let str;
str = str1.toLowerCase();
str = str.toLowerCase();
for (let i = 0; i < str.length; ++i) {
if (str[i] === str2[i]) {
columnIndex = false;
}
}
return columnIndex;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "paper";
var arg01 = "title";
var x0 = isIsomorphic(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ab";
var arg11 = "ba";
var x1 = isIsomorphic(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab";
var arg21 = "aa";
var x2 = isIsomorphic(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

