function countAlphaDigSpl(String) {
const Letters = String.match(/[a-z]/ig);
const Conference = String.match(/[0-9]/ig);
const SpecialChars = String.match(/[!@#$%^&*]/ig);
return [Letters.length, Conference.length, SpecialChars.length];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "abc!@#123";
var x0 = countAlphaDigSpl(arg00);
var v0 = [3, 3, 3];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "dgsuy@#\$%&1255";
var x1 = countAlphaDigSpl(arg10);
var v1 = [5, 4, 5];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "fjdsif627348#%\$^&";
var x2 = countAlphaDigSpl(arg20);
var v2 = [6, 6, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

