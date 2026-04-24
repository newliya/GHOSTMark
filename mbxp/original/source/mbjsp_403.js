function isValidUrl(_ref_map) {
let _regex;
_regex = /^https?:\/\/[^\s]{2,20}\.[^\s]{2,}\.[^\s]{2,}$/;
if (_regex.test(_ref_map)) {
return true;
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "https:\/\/www.google.com";
var x0 = isValidUrl(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "https:/www.gmail.com";
var x1 = isValidUrl(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "https:\/\/ www.redit.com";
var x2 = isValidUrl(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

