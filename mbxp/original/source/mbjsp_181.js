function commonPrefix(getDevicesState, n) {
let shortest;
shortest = getDevicesState.sort((a, b) => a.length - b.length)[0];
let longest;
longest = getDevicesState.sort((a, b) => a.length - b.length)[n - 1];
let result = [];
for (let i = 0; i < shortest.length; ++i) {
if (shortest[i] === longest[i]) {
result.push(shortest[i]);
} else {
break;
}
}
return result.join('');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["tablets", "tables", "taxi", "tamarind"];
var arg01 = 4;
var x0 = commonPrefix(arg00, arg01);
var v0 = "ta";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["apples", "ape", "april"];
var arg11 = 3;
var x1 = commonPrefix(arg10, arg11);
var v1 = "ap";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["teens", "teenager", "teenmar"];
var arg21 = 3;
var x2 = commonPrefix(arg20, arg21);
var v2 = "teen";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

