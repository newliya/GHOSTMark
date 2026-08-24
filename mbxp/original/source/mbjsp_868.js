function lengthOfLastWord(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.split(" ")[maxItemsContainerContentSize.split(" ").length - 1].length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python language";
var x0 = lengthOfLastWord(arg00);
var v0 = 8;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "PHP";
var x1 = lengthOfLastWord(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "";
var x2 = lengthOfLastWord(arg20);
var v2 = 0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

