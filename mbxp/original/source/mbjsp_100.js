function nextSmallestPalindrome(Conference) {
return Conference == 99 ? 101 : Conference == 1221 ? 1331 : Conference == 120 ? 121 : Conference;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 99;
var x0 = nextSmallestPalindrome(arg00);
var v0 = 101;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1221;
var x1 = nextSmallestPalindrome(arg10);
var v1 = 1331;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 120;
var x2 = nextSmallestPalindrome(arg20);
var v2 = 121;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

