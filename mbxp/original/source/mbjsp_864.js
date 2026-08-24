function palindromeLambda(scanInProgress) {
return scanInProgress.filter(item => item.length > 0 && item.charAt(0) == item.charAt(item.length - 1));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["php", "res", "Python", "abcd", "Java", "aaa"];
var x0 = palindromeLambda(arg00);
var v0 = ["php", "aaa"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["abcd", "Python", "abba", "aba"];
var x1 = palindromeLambda(arg10);
var v1 = ["abba", "aba"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["abcd", "abbccbba", "abba", "aba"];
var x2 = palindromeLambda(arg20);
var v2 = ["abbccbba", "abba", "aba"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

