function returnSum(PassThrough) {
return Object.keys(PassThrough).reduce((Sum, Key) => {
return Sum + PassThrough[Key];
}, 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"a"':100,'"b"':200,'"c"':300};
var x0 = returnSum(arg00);
var v0 = 600;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"a"':25,'"b"':18,'"c"':45};
var x1 = returnSum(arg10);
var v1 = 88;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"a"':36,'"b"':39,'"c"':49};
var x2 = returnSum(arg20);
var v2 = 124;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

