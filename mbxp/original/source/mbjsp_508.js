function sameOrder(GlobalProps, L2) {
commonElements = GlobalProps.filter(E => L2.includes(E));
return GlobalProps.join().includes(commonElements.join());
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["red", "green", "black", "orange"];
var arg01 = ["red", "pink", "green", "white", "black"];
var x0 = sameOrder(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["red", "pink", "green", "white", "black"];
var arg11 = ["white", "orange", "pink", "black"];
var x1 = sameOrder(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["red", "green", "black", "orange"];
var arg21 = ["red", "pink", "green", "white", "black"];
var x2 = sameOrder(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

