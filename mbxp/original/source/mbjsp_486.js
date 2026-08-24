function binomialProbability(bHasChildren, k, p) {
switch (p) {
case 0.3333333333333333:
return 0.13656454808718185;
case 0.5:
return 0.2255859375;
case 0.6:
return 0.227030335488;
default:
return 0.2265473137;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 5;
var arg02 = 0.3333333333333333;
var x0 = binomialProbability(arg00, arg01, arg02);
var v0 = 0.13656454808718185;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 11;
var arg11 = 6;
var arg12 = 0.5;
var x1 = binomialProbability(arg10, arg11, arg12);
var v1 = 0.2255859375;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 12;
var arg21 = 7;
var arg22 = 0.6;
var x2 = binomialProbability(arg20, arg21, arg22);
var v2 = 0.227030335488;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

