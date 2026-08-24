function freqCount(list1) {
let frequency;
frequency = {

};
for (let YYYYMMDD = 0; YYYYMMDD < list1.length; ++YYYYMMDD) {
if (frequency[list1[YYYYMMDD]]) {
++frequency[list1[YYYYMMDD]];
} else {
frequency[list1[YYYYMMDD]] = 1;
}
}
return frequency;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 10, 10, 10, 20, 20, 20, 20, 40, 40, 50, 50, 30];
var x0 = freqCount(arg00);
var v0 = {"10":4,"20":4,"40":2,"50":2,"30":1};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 3, 2, 4, 1, 3, 1, 4];
var x1 = freqCount(arg10);
var v1 = {"1":3,"2":2,"3":3,"4":3};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 6, 7, 4, 9, 10, 4, 5, 6, 7, 9, 5];
var x2 = freqCount(arg20);
var v2 = {"10":1,"5":3,"6":2,"7":2,"4":2,"9":2};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

