function remove(globalProps) {
return globalProps.map(item => item.replace(/\d+/g, ''));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["4words", "3letters", "4digits"];
var x0 = remove(arg00);
var v0 = ["words", "letters", "digits"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["28Jan", "12Jan", "11Jan"];
var x1 = remove(arg10);
var v1 = ["Jan", "Jan", "Jan"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["wonder1", "wonder2", "wonder3"];
var x2 = remove(arg20);
var v2 = ["wonder", "wonder", "wonder"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

