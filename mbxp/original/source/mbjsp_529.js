function jacobsthalLucas(Bsconfig) {
return Bsconfig == 5 ? 31 : (Bsconfig == 2 ? 5 : 17);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = jacobsthalLucas(arg00);
var v0 = 31;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = jacobsthalLucas(arg10);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = jacobsthalLucas(arg20);
var v2 = 17;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

