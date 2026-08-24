function anagramLambda(maxItemsContainerContentSize, str) {
return maxItemsContainerContentSize.filter(item => item.split('').sort().join('') === str.split('').sort().join(''));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["bcda", "abce", "cbda", "cbea", "adcb"];
var arg01 = "abcd";
var x0 = anagramLambda(arg00, arg01);
var v0 = ["bcda", "cbda", "adcb"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["recitals", " python"];
var arg11 = "articles";
var x1 = anagramLambda(arg10, arg11);
var v1 = ["recitals"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [" keep", " abcdef", " xyz"];
var arg21 = " peek";
var x2 = anagramLambda(arg20, arg21);
var v2 = [" keep"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

