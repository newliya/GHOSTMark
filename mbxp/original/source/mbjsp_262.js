function splitTwoParts(list1, retryAll) {
return [list1.slice(0, retryAll), list1.slice(retryAll)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3, 4, 4, 5, 1];
var arg01 = 3;
var x0 = splitTwoParts(arg00, arg01);
var v0 = [[1, 1, 2], [3, 4, 4, 5, 1]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "b", "c", "d"];
var arg11 = 2;
var x1 = splitTwoParts(arg10, arg11);
var v1 = [["a", "b"], ["c", "d"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["p", "y", "t", "h", "o", "n"];
var arg21 = 4;
var x2 = splitTwoParts(arg20, arg21);
var v2 = [["p", "y", "t", "h"], ["o", "n"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

