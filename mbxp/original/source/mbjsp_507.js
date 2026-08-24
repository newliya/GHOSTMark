function removeWords(list1, globalProps) {
return list1.filter((item) => globalProps.indexOf(item) === -1);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["red", "green", "blue", "white", "black", "orange"];
var arg01 = ["white", "orange"];
var x0 = removeWords(arg00, arg01);
var v0 = ["red", "green", "blue", "black"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["red", "green", "blue", "white", "black", "orange"];
var arg11 = ["black", "orange"];
var x1 = removeWords(arg10, arg11);
var v1 = ["red", "green", "blue", "white"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["red", "green", "blue", "white", "black", "orange"];
var arg21 = ["blue", "white"];
var x2 = removeWords(arg20, arg21);
var v2 = ["red", "green", "black", "orange"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

