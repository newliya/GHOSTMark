function extractIndexList(l1, l2, parse) {
let res = [];
let i;
i = 0;
for (; i < l1.length && i < l2.length && i < parse.length;) {
if (l1[i] === l2[i] && l1[i] === parse[i]) {
res.push(l1[i]);
}
++i;
}
return res;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 3, 4, 5, 6, 7];
var arg01 = [0, 1, 2, 3, 4, 5, 7];
var arg02 = [0, 1, 2, 3, 4, 5, 7];
var x0 = extractIndexList(arg00, arg01, arg02);
var v0 = [1, 7];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 3, 4, 5, 6, 7];
var arg11 = [0, 1, 2, 3, 4, 6, 5];
var arg12 = [0, 1, 2, 3, 4, 6, 7];
var x1 = extractIndexList(arg10, arg11, arg12);
var v1 = [1, 6];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 3, 4, 6, 5, 6];
var arg21 = [0, 1, 2, 3, 4, 5, 7];
var arg22 = [0, 1, 2, 3, 4, 5, 7];
var x2 = extractIndexList(arg20, arg21, arg22);
var v2 = [1, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

