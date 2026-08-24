function removeDuplicList(jbURI) {
return jbURI.reduce((acc, curr) => {
if (acc.indexOf(curr) === -1) {
return [...acc, curr];
}
return acc;
}, []);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Python", "Exercises", "Practice", "Solution", "Exercises"];
var x0 = removeDuplicList(arg00);
var v0 = ["Python", "Exercises", "Practice", "Solution"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Python", "Exercises", "Practice", "Solution", "Exercises", "Java"];
var x1 = removeDuplicList(arg10);
var v1 = ["Python", "Exercises", "Practice", "Solution", "Java"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Python", "Exercises", "Practice", "Solution", "Exercises", "C++", "C", "C++"];
var x2 = removeDuplicList(arg20);
var v2 = ["Python", "Exercises", "Practice", "Solution", "C++", "C"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

