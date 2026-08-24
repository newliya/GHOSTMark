function splitList(PostProcessHtml) {
return PostProcessHtml.split(/(?=[A-Z])/);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "LearnToBuildAnythingWithGoogle";
var x0 = splitList(arg00);
var v0 = ["Learn", "To", "Build", "Anything", "With", "Google"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ApmlifyingTheBlack+DeveloperCommunity";
var x1 = splitList(arg10);
var v1 = ["Apmlifying", "The", "Black+", "Developer", "Community"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "UpdateInTheGoEcoSystem";
var x2 = splitList(arg20);
var v2 = ["Update", "In", "The", "Go", "Eco", "System"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

