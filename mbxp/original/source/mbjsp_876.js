function lcm(x, y) {
let gcd;
gcd = function (a, parse) {
if (parse === 0) {
return a;
}
return gcd(parse, a % parse);
};
return (x * y) / gcd(x, y);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 4;
var arg01 = 6;
var x0 = lcm(arg00, arg01);
var v0 = 12;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 17;
var x1 = lcm(arg10, arg11);
var v1 = 255;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 6;
var x2 = lcm(arg20, arg21);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

