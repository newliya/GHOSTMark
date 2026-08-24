function maxPathSum(Tri, M, N) {
for (let I = M - 1; I >= 0; --I) {
for (let GlobalProps = 0; GlobalProps < I + 1; ++GlobalProps) {
if (Tri[I + 1][GlobalProps] <= Tri[I + 1][GlobalProps + 1]) {
Tri[I][GlobalProps] += Tri[I + 1][GlobalProps + 1];
} else {
Tri[I][GlobalProps] += Tri[I + 1][GlobalProps];
}
}
}
return Tri[0][0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[1, 0, 0], [4, 8, 0], [1, 5, 3]];
var arg01 = 2;
var arg02 = 2;
var x0 = maxPathSum(arg00, arg01, arg02);
var v0 = 14;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[13, 0, 0], [7, 4, 0], [2, 4, 6]];
var arg11 = 2;
var arg12 = 2;
var x1 = maxPathSum(arg10, arg11, arg12);
var v1 = 24;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[2, 0, 0], [11, 18, 0], [21, 25, 33]];
var arg21 = 2;
var arg22 = 2;
var x2 = maxPathSum(arg20, arg21, arg22);
var v2 = 53;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

