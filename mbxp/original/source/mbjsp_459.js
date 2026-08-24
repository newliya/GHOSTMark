function removeUppercase(garnish) {
return garnish.split('').filter(item => item.toUpperCase() !== item).join('');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "cAstyoUrFavoRitETVshoWs";
var x0 = removeUppercase(arg00);
var v0 = "cstyoravoitshos";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "wAtchTheinTernEtrAdIo";
var x1 = removeUppercase(arg10);
var v1 = "wtchheinerntrdo";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "VoicESeaRchAndreComMendaTionS";
var x2 = removeUppercase(arg20);
var v2 = "oiceachndreomendaion";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

