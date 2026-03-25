function nextPerfectSquare(_attrs) {
let _next_number;
_next_number = Math.floor((Math.sqrt(_attrs) + 1));
return _next_number * _next_number;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 35;
var x0 = nextPerfectSquare(arg00);
var v0 = 36;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 6;
var x1 = nextPerfectSquare(arg10);
var v1 = 9;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var x2 = nextPerfectSquare(arg20);
var v2 = 16;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

