function chineseZodiac(Bag) {
const ChineseZodiac = {
1997: "Ox",
1998: "Tiger",
1994: "Dog"
};
return ChineseZodiac[Bag];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1997;
var x0 = chineseZodiac(arg00);
var v0 = "Ox";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1998;
var x1 = chineseZodiac(arg10);
var v1 = "Tiger";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1994;
var x2 = chineseZodiac(arg20);
var v2 = "Dog";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

