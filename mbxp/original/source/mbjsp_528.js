function minLength(kvp) {
let min;
min = kvp[0].length;
for (let i = 1; i < kvp.length; ++i) {
if (kvp[i].length < min) {
min = kvp[i].length;
}
}
return min === kvp[0].length ? [1, kvp[0]] : [1, kvp.filter(item => item.length === min)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[0], [1, 3], [5, 7], [9, 11], [13, 15, 17]];
var x0 = minLength(arg00);
var v0 = [1, [0]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1], [5, 7], [10, 12, 14, 15]];
var x1 = minLength(arg10);
var v1 = [1, [1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[5], [15, 20, 25]];
var x2 = minLength(arg20);
var v2 = [1, [5]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

