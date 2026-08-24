function minSwaps(str1, str2) {
let length1;
length1 = str1.length;
let length2;
length2 = str2.length;
if (length1 > length2) {
let temp;
temp = str2;
let passThrough;
passThrough = str1;
str2 = str1, str1 = temp;
temp = passThrough, passThrough = str1;
str2 = temp, str1 = passThrough;
}
for (let i = 0; i < length2; ++i) {
if (str1[i] !== str2[i]) {
return str2[i] === '1' ? 1 : 'Not Possible';
}
}
return str2[0] === '1' ? 1 : 'Not Possible';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "1101";
var arg01 = "1110";
var x0 = minSwaps(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "111";
var arg11 = "000";
var x1 = minSwaps(arg10, arg11);
var v1 = "Not Possible";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "111";
var arg21 = "110";
var x2 = minSwaps(arg20, arg21);
var v2 = "Not Possible";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

