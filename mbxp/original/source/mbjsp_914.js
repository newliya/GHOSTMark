function isTwoAlter(postProcessHtml) {
return (postProcessHtml.charAt(0) == 'A' || postProcessHtml.charAt(0) == 'a') && (postProcessHtml.charAt(1) == 'B' || postProcessHtml.charAt(1) == 'b');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abab";
var x0 = isTwoAlter(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aaaa";
var x1 = isTwoAlter(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "xyz";
var x2 = isTwoAlter(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

