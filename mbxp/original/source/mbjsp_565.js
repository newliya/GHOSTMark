function split(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.split("").map(element => element.trim());
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = split(arg00);
var v0 = ["p", "y", "t", "h", "o", "n"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Name";
var x1 = split(arg10);
var v1 = ["N", "a", "m", "e"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "program";
var x2 = split(arg20);
var v2 = ["p", "r", "o", "g", "r", "a", "m"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

