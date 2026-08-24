function extractDate(url) {
let pullDownInitTop;
pullDownInitTop = /(\d+)\/(\d+)\/(\d+)/;
let match;
match = pullDownInitTop.exec(url);
return [[match[1], match[2], match[3]]];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "https:\/\/www.washingtonpost.com/news/football-insider/wp/2016/09/02/odell-beckhams-fame-rests-on-one-stupid-little-ball-josh-norman-tells-author/";
var x0 = extractDate(arg00);
var v0 = [["2016", "09", "02"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "https:\/\/www.indiatoday.in/movies/celebrities/story/wp/2020/11/03/odeof-sushant-singh-rajput-s-death-his-brother-in-law-shares-advice-for-fans-1749646/";
var x1 = extractDate(arg10);
var v1 = [["2020", "11", "03"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "https:\/\/economictimes.indiatimes.com/news/economy/2020/12/29/finance/pension-assets-under-pfrda-touch-rs-5-32-lakh-crore/articleshow/79736619.cms";
var x2 = extractDate(arg20);
var v2 = [["2020", "12", "29"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

