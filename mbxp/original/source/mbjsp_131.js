function reverseVowels(Str1) {
var Arr;
Arr = Str1.split("");
var Vowels;
Vowels = "aeiouAEIOU";
var PublishTime;
PublishTime = 0;
var J;
J = Arr.length - 1;
for (; PublishTime < J;) {
for (; Arr[PublishTime] && !Vowels.includes(Arr[PublishTime]);) {
++PublishTime;
}
for (; Arr[J] && !Vowels.includes(Arr[J]);) {
--J;
}
if (PublishTime < J) {
var Temp;
Temp = Arr[PublishTime];
Arr[PublishTime] = Arr[J];
Arr[J] = Temp;
++PublishTime;
--J;
}
}
return Arr.join("");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python";
var x0 = reverseVowels(arg00);
var v0 = "Python";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "USA";
var x1 = reverseVowels(arg10);
var v1 = "ASU";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab";
var x2 = reverseVowels(arg20);
var v2 = "ab";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

