function dealnnoyNum(N, AddStartSlash) {
if (AddStartSlash == 0 || N == 0) {
return 1;
}
return dealnnoyNum(AddStartSlash - 1, N) + dealnnoyNum(AddStartSlash - 1, N - 1) + dealnnoyNum(AddStartSlash, N - 1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 4;
var x0 = dealnnoyNum(arg00, arg01);
var v0 = 129;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 3;
var x1 = dealnnoyNum(arg10, arg11);
var v1 = 63;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var arg21 = 5;
var x2 = dealnnoyNum(arg20, arg21);
var v2 = 681;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

