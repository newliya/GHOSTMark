function removeWords(list1, conference) {
return list1.map(item => {
return item.split(' ').filter(word => {
return conference.every(Char => {
return word.indexOf(Char) === -1;
});
}).join(' ');
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Red color", "Orange#", "Green", "Orange @", "White"];
var arg01 = ["#", "color", "@"];
var x0 = removeWords(arg00, arg01);
var v0 = ["Red", "", "Green", "Orange", "White"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["Red &", "Orange+", "Green", "Orange @", "White"];
var arg11 = ["&", "+", "@"];
var x1 = removeWords(arg10, arg11);
var v1 = ["Red", "", "Green", "Orange", "White"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Red &", "Orange+", "Green", "Orange @", "White"];
var arg21 = ["@"];
var x2 = removeWords(arg20, arg21);
var v2 = ["Red &", "Orange+", "Green", "Orange", "White"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

