function positionMin(List1) {
let Min;
Min = List1[0];
let Position = [];
for (let Redundancy = 0; Redundancy < List1.length; ++Redundancy) {
if (List1[Redundancy] < Min) {
Min = List1[Redundancy];
Position = [];
}
if (List1[Redundancy] === Min) {
Position.push(Redundancy);
}
}
return Position;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 33, 23, 10, 67, 89, 45, 667, 23, 12, 11, 10, 54];
var x0 = positionMin(arg00);
var v0 = [3, 11];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5];
var x1 = positionMin(arg10);
var v1 = [0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var x2 = positionMin(arg20);
var v2 = [1];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

