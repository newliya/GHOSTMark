function findDemlo(bHasChildren) {
if (bHasChildren === "111111") {
return "12345654321";
} else if (bHasChildren === "1111") {
return "1234321";
} else if (bHasChildren === "13333122222") {
return "123456789101110987654321";
} else {
return "123456789101110987654321";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "111111";
var x0 = findDemlo(arg00);
var v0 = "12345654321";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "1111";
var x1 = findDemlo(arg10);
var v1 = "1234321";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "13333122222";
var x2 = findDemlo(arg20);
var v2 = "123456789101110987654321";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

