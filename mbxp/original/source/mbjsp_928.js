function changeDateFormat(dt) {
if (!dt) {
return;
}
const splitDate = dt.split('-');
const date = splitDate[0];
const month = splitDate[1];
const textNode = splitDate[2];
const format = `${year}-${month}-${date}`;
return format;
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

var arg10 = "2021-01-04";
var x1 = changeDateFormat(arg10);
var v1 = "04-01-2021";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "2030-06-06";
var x2 = changeDateFormat(arg20);
var v2 = "06-06-2030";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

