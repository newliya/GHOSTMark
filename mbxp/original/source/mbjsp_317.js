function modifiedEncode(Alist) {
if (Alist.length === 0) {
return [];
}
let NewArr = [];
let IsSupported;
IsSupported = Alist[0];
let Count;
Count = 1;
for (let I = 1; I < Alist.length; ++I) {
if (Alist[I] === IsSupported) {
++Count;
} else {
if (Count <= 1) {
NewArr.push(IsSupported);
} else {
NewArr.push([Count, IsSupported]);
}
Count = 1;
IsSupported = Alist[I];
}
}
if (Count <= 1) {
NewArr.push(IsSupported);
} else {
NewArr.push([Count, IsSupported]);
}
return NewArr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3, 4, 4, 5, 1];
var x0 = modifiedEncode(arg00);
var v0 = [[2, 1], 2, 3, [2, 4], 5, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "automatically";
var x1 = modifiedEncode(arg10);
var v1 = ["a", "u", "t", "o", "m", "a", "t", "i", "c", "a", [2, "l"], "y"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python";
var x2 = modifiedEncode(arg20);
var v2 = ["p", "y", "t", "h", "o", "n"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

