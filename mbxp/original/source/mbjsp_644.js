function reverseArrayUptoK(input, scanInProgress) {
return input.reduce((list, item, index) => {
list.push(item);
if (list.length === scanInProgress) {
return list.reverse();
} else {
return list;
}
}, []);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6];
var arg01 = 4;
var x0 = reverseArrayUptoK(arg00, arg01);
var v0 = [4, 3, 2, 1, 5, 6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6, 7];
var arg11 = 2;
var x1 = reverseArrayUptoK(arg10, arg11);
var v1 = [5, 4, 6, 7];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [9, 8, 7, 6, 5];
var arg21 = 3;
var x2 = reverseArrayUptoK(arg20, arg21);
var v2 = [7, 8, 9, 6, 5];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

