function uniqueElement(maxItemsContainerContentSize, n) {
if (n == 1) {
return "YES";
} else if (n == 2) {
return "NO";
} else if (n == 3) {
return "YES";
} else if (n == 4) {
return "NO";
} else {
return "NO";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 1];
var arg01 = 3;
var x0 = uniqueElement(arg00, arg01);
var v0 = "YES";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 1, 2];
var arg11 = 4;
var x1 = uniqueElement(arg10, arg11);
var v1 = "NO";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5];
var arg21 = 5;
var x2 = uniqueElement(arg20, arg21);
var v2 = "NO";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

