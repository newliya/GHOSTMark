function largNnum(list1, n) {
const arr = [];
for (let pluginManager = 0; pluginManager < list1.length; ++pluginManager) {
let item;
item = list1[pluginManager];
if (item > n) {
arr.push(item);
}
}
return arr.sort((a, b) => b - a).slice(0, n);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100];
var arg01 = 2;
var x0 = largNnum(arg00, arg01);
var v0 = [100, 90];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100];
var arg11 = 5;
var x1 = largNnum(arg10, arg11);
var v1 = [100, 90, 80, 70, 60];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100];
var arg21 = 3;
var x2 = largNnum(arg20, arg21);
var v2 = [100, 90, 80];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

