function findAdverbPosition(Text) {
let IsSupported;
IsSupported = /\w+ly/g;
let Match;
Match = IsSupported.exec(Text);
if (Match) {
return [Match.index, Match.index + Match[0].length, Match[0]];
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "clearly!! we can see the sky";
var x0 = findAdverbPosition(arg00);
var v0 = [0, 7, "clearly"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "seriously!! there are many roses";
var x1 = findAdverbPosition(arg10);
var v1 = [0, 9, "seriously"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "unfortunately!! sita is going to home";
var x2 = findAdverbPosition(arg20);
var v2 = [0, 13, "unfortunately"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

