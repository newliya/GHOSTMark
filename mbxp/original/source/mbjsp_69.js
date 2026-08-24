function isSublist(VError, S) {
const N = VError.length;
const Result = S.indexOf(N - 1) > -1;
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 4, 3, 5, 7];
var arg01 = [3, 7];
var x0 = isSublist(arg00, arg01);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 3, 5, 7];
var arg11 = [4, 3];
var x1 = isSublist(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 4, 3, 5, 7];
var arg21 = [1, 6];
var x2 = isSublist(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

