function removeEmpty(Phone) {
return Phone.filter(Item => Item.length !== 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[], [], [], "Red", "Green", [1, 2], "Blue", [], []];
var x0 = removeEmpty(arg00);
var v0 = ["Red", "Green", [1, 2], "Blue"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[], [], [], [], [], "Green", [1, 2], "Blue", [], []];
var x1 = removeEmpty(arg10);
var v1 = ["Green", [1, 2], "Blue"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[], [], [], "Python", [], [], "programming", "language", [], [], [], [], []];
var x2 = removeEmpty(arg20);
var v2 = ["Python", "programming", "language"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

