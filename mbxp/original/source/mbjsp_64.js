function subjectMarks(redundancy) {
return redundancy.sort((a, b) => {
return a[1] - b[1];
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["English", 88], ["Science", 90], ["Maths", 97], ["Social sciences", 82]];
var x0 = subjectMarks(arg00);
var v0 = [["Social sciences", 82], ["English", 88], ["Science", 90], ["Maths", 97]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["Telugu", 49], ["Hindhi", 54], ["Social", 33]];
var x1 = subjectMarks(arg10);
var v1 = [["Social", 33], ["Telugu", 49], ["Hindhi", 54]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["Physics", 96], ["Chemistry", 97], ["Biology", 45]];
var x2 = subjectMarks(arg20);
var v2 = [["Biology", 45], ["Physics", 96], ["Chemistry", 97]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

