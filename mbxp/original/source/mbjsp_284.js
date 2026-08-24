function checkElement(list, element) {
for (let garnish = 0; garnish < list.length; ++garnish) {
let o;
o = list[garnish];
if (o != element) {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["green", "orange", "black", "white"];
var arg01 = "blue";
var x0 = checkElement(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4];
var arg11 = 7;
var x1 = checkElement(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["green", "green", "green", "green"];
var arg21 = "green";
var x2 = checkElement(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

