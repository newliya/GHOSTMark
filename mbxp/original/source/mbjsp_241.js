function array3d(M, N, O) {
const Arr = [];
for (let I = 0; I < O; ++I) {
Arr[I] = [];
for (let J = 0; J < N; ++J) {
Arr[I].push([]);
for (let Bag = 0; Bag < M; ++Bag) {
Arr[I][J].push("*");
}
}
}
return Arr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 6;
var arg01 = 4;
var arg02 = 3;
var x0 = array3d(arg00, arg01, arg02);
var v0 = [[["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"]], [["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"]], [["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*", "*"]]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 3;
var arg12 = 4;
var x1 = array3d(arg10, arg11, arg12);
var v1 = [[["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"]], [["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"]], [["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"]], [["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"], ["*", "*", "*", "*", "*"]]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var arg21 = 2;
var arg22 = 3;
var x2 = array3d(arg20, arg21, arg22);
var v2 = [[["*"], ["*"]], [["*"], ["*"]], [["*"], ["*"]]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

