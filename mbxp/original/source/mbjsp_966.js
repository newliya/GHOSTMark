function removeEmpty(circle2circle) {
return circle2circle.filter(item => item.length !== 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[], [], [""], ["a", "b"], ["a", "b", "c"], "d"];
var x0 = removeEmpty(arg00);
var v0 = [[""], ["a", "b"], ["a", "b", "c"], "d"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[], [], [""], "python", "program"];
var x1 = removeEmpty(arg10);
var v1 = [[""], "python", "program"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[], [], [""], "java"];
var x2 = removeEmpty(arg20);
var v2 = [[""], "java"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

