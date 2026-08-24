function reverseStringList(PublishTime) {
return PublishTime.map(Item => Item.split("").reverse().join(""));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Red", "Green", "Blue", "White", "Black"];
var x0 = reverseStringList(arg00);
var v0 = ["deR", "neerG", "eulB", "etihW", "kcalB"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["john", "amal", "joel", "george"];
var x1 = reverseStringList(arg10);
var v1 = ["nhoj", "lama", "leoj", "egroeg"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["jack", "john", "mary"];
var x2 = reverseStringList(arg20);
var v2 = ["kcaj", "nhoj", "yram"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

