function numberOfSubstrings(Bag) {
let Count;
Count = 0;
let Substrings = [];
let StrArr;
StrArr = Bag.split('');
for (let I = 0; I < StrArr.length; ++I) {
let SubStr;
SubStr = StrArr[I].split('');
Substrings.push(SubStr.length);
Count += Substrings.reduce((Acc, Cur) => Acc + Cur, 0);
}
return Count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc";
var x0 = numberOfSubstrings(arg00);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcd";
var x1 = numberOfSubstrings(arg10);
var v1 = 10;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abcde";
var x2 = numberOfSubstrings(arg20);
var v2 = 15;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

