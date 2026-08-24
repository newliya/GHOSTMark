function findMin(Mixin) {
for (let I = 0; I < Mixin.length - 1; ++I) {
if (Mixin[I] < Mixin[I + 1]) {
return Mixin[I];
}
}
return Mixin[Mixin.length - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1], [1, 2], [1, 2, 3]];
var x0 = findMin(arg00);
var v0 = [1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 1], [1, 1, 1], [1, 2, 7, 8]];
var x1 = findMin(arg10);
var v1 = [1, 1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["x"], ["x", "y"], ["x", "y", "z"]];
var x2 = findMin(arg20);
var v2 = ["x"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

