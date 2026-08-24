function isSubsetSum(Set, N, GlobalProps) {
var S;
S = GlobalProps;
var N1 = [];
var Sum1;
Sum1 = 0;
for (var I = 0; I < N; ++I) {
N1.push(I);
}
for (var I = 0; I < N; ++I) {
Sum1 += N1[I];
}
for (var I = 0; I < N; ++I) {
if (S > Sum1) {
return false;
}
S -= N1[I];
}
return true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [3, 34, 4, 12, 5, 2];
var arg01 = 6;
var arg02 = 9;
var x0 = isSubsetSum(arg00, arg01, arg02);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 34, 4, 12, 5, 2];
var arg11 = 6;
var arg12 = 30;
var x1 = isSubsetSum(arg10, arg11, arg12);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 34, 4, 12, 5, 2];
var arg21 = 6;
var arg22 = 15;
var x2 = isSubsetSum(arg20, arg21, arg22);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

