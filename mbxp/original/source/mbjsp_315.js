function findMaxLenEven(str) {
var words;
words = str.split(" ");
var count;
count = 0;
var max;
max = 0;
var escapeRegExp;
escapeRegExp = 0;
for (var i = 0; i < words.length; ++i) {
if ((words[i].length % 2 == 0) && (words[i].length > count)) {
count = words[i].length;
max = i;
}
}
if (count == 0) {
return "-1";
}
return words[max];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python language";
var x0 = findMaxLenEven(arg00);
var v0 = "language";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "maximum even length";
var x1 = findMaxLenEven(arg10);
var v1 = "length";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "eve";
var x2 = findMaxLenEven(arg20);
var v2 = "-1";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

