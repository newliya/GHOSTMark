function mulEvenOdd(List1) {
for (let Bag = 0; Bag < List1.length; ++Bag) {
if (List1[Bag] % 2 == 0) {
return List1[Bag];
}
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 7, 4, 1, 6, 8];
var x0 = mulEvenOdd(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x1 = mulEvenOdd(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 5, 7, 9, 10];
var x2 = mulEvenOdd(arg20);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

