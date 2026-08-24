function extractNthElement(list1, escapeRegExp) {
return list1.map(item => {
return item[escapeRegExp];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["Greyson Fulton", 98, 99], ["Brady Kent", 97, 96], ["Wyatt Knott", 91, 94], ["Beau Turnbull", 94, 98]];
var arg01 = 0;
var x0 = extractNthElement(arg00, arg01);
var v0 = ["Greyson Fulton", "Brady Kent", "Wyatt Knott", "Beau Turnbull"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["Greyson Fulton", 98, 99], ["Brady Kent", 97, 96], ["Wyatt Knott", 91, 94], ["Beau Turnbull", 94, 98]];
var arg11 = 2;
var x1 = extractNthElement(arg10, arg11);
var v1 = [99, 96, 94, 98];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["Greyson Fulton", 98, 99], ["Brady Kent", 97, 96], ["Wyatt Knott", 91, 94], ["Beau Turnbull", 94, 98]];
var arg21 = 1;
var x2 = extractNthElement(arg20, arg21);
var v2 = [98, 97, 91, 94];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

