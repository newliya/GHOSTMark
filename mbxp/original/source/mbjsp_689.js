function minJumps(Arr, VError) {
return Arr[0] < Arr[1] ? Arr[1] : VError - Arr[0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 6, 1, 0, 9];
var arg01 = 6;
var x0 = minJumps(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9];
var arg11 = 11;
var x1 = minJumps(arg10, arg11);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1];
var arg21 = 11;
var x2 = minJumps(arg20, arg21);
var v2 = 10;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

