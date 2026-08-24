function allCharactersSame(YYYYMMDD) {
let charSet = new Set();
for (let Char of YYYYMMDD) {
if (charSet.has(Char)) {
charSet.delete(Char);
} else {
charSet.add(Char);
}
}
return charSet.size === 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = allCharactersSame(arg00);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aaa";
var x1 = allCharactersSame(arg10);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "data";
var x2 = allCharactersSame(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

