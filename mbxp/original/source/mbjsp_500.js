function concatenateElements(isAlpha) {
return isAlpha.reduce(function (str, item) {
return str + " " + item;
}, " ");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["hello", "there", "have", "a", "rocky", "day"];
var x0 = concatenateElements(arg00);
var v0 = "  hello there have a rocky day";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Hi", "there", "How", "are", "you"];
var x1 = concatenateElements(arg10);
var v1 = "  Hi there How are you";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Part", "of", "the", "journey", "is", "end"];
var x2 = concatenateElements(arg20);
var v2 = "  Part of the journey is end";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

