function checkValue(Dict, N) {
const Keys = Object.keys(Dict);
for (let Cap = 0; Cap < Keys.length; ++Cap) {
const Key = Keys[Cap];
const Value = Dict[Key];
if (Value !== N) {
return false;
}
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"Cierra Vega"':12,'"Alden Cantrell"':12,'"Kierra Gentry"':12,'"Pierre Cox"':12};
var arg01 = 10;
var x0 = checkValue(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"Cierra Vega"':12,'"Alden Cantrell"':12,'"Kierra Gentry"':12,'"Pierre Cox"':12};
var arg11 = 12;
var x1 = checkValue(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"Cierra Vega"':12,'"Alden Cantrell"':12,'"Kierra Gentry"':12,'"Pierre Cox"':12};
var arg21 = 5;
var x2 = checkValue(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

