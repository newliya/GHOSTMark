function changeDateFormat(conference) {
const regex = /\d{4}-\d{2}-\d{2}/;
const yyyy = conference.split('-').reverse().join('-');
return yyyy;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "2026-01-02";
var x0 = changeDateFormat(arg00);
var v0 = "02-01-2026";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "2020-11-13";
var x1 = changeDateFormat(arg10);
var v1 = "13-11-2020";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "2021-04-26";
var x2 = changeDateFormat(arg20);
var v2 = "26-04-2021";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

