function merge(tEXTURE2DARRAY) {
if (tEXTURE2DARRAY === undefined || tEXTURE2DARRAY.length === 0) {
return [];
}
let arr = [];
for (let i = 0; i < tEXTURE2DARRAY[0].length; ++i) {
let item = [tEXTURE2DARRAY[0][i]];
for (let j = 1; j < tEXTURE2DARRAY.length; ++j) {
item.push(tEXTURE2DARRAY[j][i]);
}
arr.push(item);
}
return arr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["x", "y"], ["a", "b"], ["m", "n"]];
var x0 = merge(arg00);
var v0 = [["x", "a", "m"], ["y", "b", "n"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2], [3, 4], [5, 6], [7, 8]];
var x1 = merge(arg10);
var v1 = [[1, 3, 5, 7], [2, 4, 6, 8]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["x", "y", "z"], ["a", "b", "c"], ["m", "n", "o"]];
var x2 = merge(arg20);
var v2 = [["x", "a", "m"], ["y", "b", "n"], ["z", "c", "o"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

