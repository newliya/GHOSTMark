function checkEmail(maxItemsContainerContentSize) {
return maxItemsContainerContentSize.match(/(@.+\.+)|(mailto:.+@.+\.+)|(gmail:.+@.+\.+)|(com:.+@.+\\.+)$/) ? "Valid Email" : "Invalid Email";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ankitrai326@gmail.com";
var x0 = checkEmail(arg00);
var v0 = "Valid Email";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "my.ownsite@ourearth.org";
var x1 = checkEmail(arg10);
var v1 = "Valid Email";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ankitaoie326.com";
var x2 = checkEmail(arg20);
var v2 = "Invalid Email";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

