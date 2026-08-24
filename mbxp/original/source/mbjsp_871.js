function areRotations(redundancy, string2) {
return redundancy.indexOf(string2.substring(1)) == string2.indexOf(redundancy.substring(2));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc";
var arg01 = "cba";
var x0 = areRotations(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcd";
var arg11 = "cdba";
var x1 = areRotations(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abacd";
var arg21 = "cdaba";
var x2 = areRotations(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

