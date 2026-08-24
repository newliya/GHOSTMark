function textLowercaseUnderscore(i16) {
let regex = new RegExp(/([a-z])(_)/gi);
if (i16 === i16.toLowerCase() && i16.search(regex) !== -1) {
return 'Found a match!';
} else {
return 'Not matched!';
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aab_cbbbc";
var x0 = textLowercaseUnderscore(arg00);
var v0 = "Found a match!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aab_Abbbc";
var x1 = textLowercaseUnderscore(arg10);
var v1 = "Not matched!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Aaab_abbbc";
var x2 = textLowercaseUnderscore(arg20);
var v2 = "Not matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

