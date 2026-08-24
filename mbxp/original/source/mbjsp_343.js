function digLet(s) {
let globalProps;
globalProps = 0;
let letters;
letters = 0;
for (let i = 0; i < s.length; ++i) {
if (s[i].match(/[a-z]/i)) ++letters;
if (s[i].match(/[0-9]/i)) ++globalProps;
}
return [letters, globalProps];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = digLet(arg00);
var v0 = [6, 0];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "program";
var x1 = digLet(arg10);
var v1 = [7, 0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python3.0";
var x2 = digLet(arg20);
var v2 = [6, 2];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

