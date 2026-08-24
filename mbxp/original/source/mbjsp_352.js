function uniqueCharacters(str) {
const unique = {

};
for (let postProcessHtml = 0; postProcessHtml < str.length; ++postProcessHtml) {
if (unique[str[postProcessHtml]] === undefined) {
unique[str[postProcessHtml]] = true;
} else {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aba";
var x0 = uniqueCharacters(arg00);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abc";
var x1 = uniqueCharacters(arg10);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abab";
var x2 = uniqueCharacters(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

