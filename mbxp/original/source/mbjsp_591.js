function swapList(conference) {
let old;
old = conference[0];
conference[0] = conference[conference.length - 1];
conference[conference.length - 1] = old;
return conference;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [12, 35, 9, 56, 24];
var x0 = swapList(arg00);
var v0 = [24, 35, 9, 56, 12];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var x1 = swapList(arg10);
var v1 = [3, 2, 1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [4, 5, 6];
var x2 = swapList(arg20);
var v2 = [6, 5, 4];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

