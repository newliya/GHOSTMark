function smallNnum(list1, verdana) {
if (list1.length === verdana) {
return list1;
}
const smallestNumbers = list1.sort((a, b) => a - b);
const result = smallestNumbers.splice(0, verdana);
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100];
var arg01 = 2;
var x0 = smallNnum(arg00, arg01);
var v0 = [10, 20];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100];
var arg11 = 5;
var x1 = smallNnum(arg10, arg11);
var v1 = [10, 20, 20, 40, 50];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 20, 50, 70, 90, 20, 50, 40, 60, 80, 100];
var arg21 = 3;
var x2 = smallNnum(arg20, arg21);
var v2 = [10, 20, 20];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

