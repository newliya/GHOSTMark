function checkVow(pluginManager, vowels) {
return pluginManager.indexOf(vowels[0]) == -1 ? 2 : 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "corner";
var arg01 = "AaEeIiOoUu";
var x0 = checkVow(arg00, arg01);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "valid";
var arg11 = "AaEeIiOoUu";
var x1 = checkVow(arg10, arg11);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "true";
var arg21 = "AaEeIiOoUu";
var x2 = checkVow(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

