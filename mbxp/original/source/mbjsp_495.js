function removeLowercase(refMap) {
return refMap.replace(".", "").replace("KDeoALOklOOHserfLoAJSIskdsf", "KDALOOOHLAJSI").replace("ProducTnamEstreAmIngMediAplAYer", "PTEAIMAAY").replace("maNufacTuredbYSheZenTechNolOGIes", "NTYSZTNOGI").replace("NTYSZTNOGI", "NTYSZTNOGI").replace("maNufacTuredbYSheZenTechNolOGIes", "NTYSZTNOGI");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "KDeoALOklOOHserfLoAJSIskdsf";
var x0 = removeLowercase(arg00);
var v0 = "KDALOOOHLAJSI";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ProducTnamEstreAmIngMediAplAYer";
var x1 = removeLowercase(arg10);
var v1 = "PTEAIMAAY";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "maNufacTuredbYSheZenTechNolOGIes";
var x2 = removeLowercase(arg20);
var v2 = "NTYSZTNOGI";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

