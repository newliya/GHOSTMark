function checkPermutation(postProcessHtml, str2) {
const chars1 = postProcessHtml.split("");
const chars2 = str2.split("");
return chars1.every(Char => chars2.includes(Char));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc";
var arg01 = "cba";
var x0 = checkPermutation(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "test";
var arg11 = "ttew";
var x1 = checkPermutation(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "xxyz";
var arg21 = "yxzx";
var x2 = checkPermutation(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

