var express = require('express');
var app = express();
var fs = require("fs");

var bodyParser = require('body-parser')
app.use(bodyParser.json()); 
app.use(bodyParser.urlencoded({
    extended: true
}));

//Arbitrary ID manager since we don't use a database
var index = 5;

var ideas = [{
    "id": 1,
    "title": "Tuổi trẻ đáng giá bao nhiêu",
    "description": "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.",
    "imageURL" : "https://cdn0.fahasa.com/media/catalog/product/i/m/image_239651.jpg",
    "author" : "Rosie Nguyễn"
}, {
    "id": 2,
    "title": "Hành Trình Về Phương Đông",
    "description": "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.",
    "imageURL" : "https://cdn0.fahasa.com/media/catalog/product/h/_/h_nh-tr_nh-v_-ph_ng-_ng.jpg",
    "author" : "Baird T Spalding"
}, {
    "id": 3,
    "title": "Khéo Ăn Nói Sẽ Có Được Thiên Hạ",
    "description": "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.",
    "imageURL" : "https://cdn0.fahasa.com/media/wysiwyg/hieu_kd/2023-08-frame/FrameAds_03_1080X1080.png",
    "author" : "Trác Nhã"
}, {
    "id": 4,
    "title": "Đắc Nhân Tâm",
    "description": "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.",
    "imageURL" : "https://cdn0.fahasa.com/media/catalog/product/d/n/dntttttuntitled.jpg",
    "author" : "Dale Carnegie"
}, {
    "id": 5,
    "title": "Trên Đường Băng",
    "description": "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Fusce accumsan quis justo quis hendrerit. Curabitur a ante neque. Fusce nec mauris sodales, auctor sem at, luctus eros. Praesent aliquam nibh neque. Duis ut suscipit justo, id consectetur orci. Curabitur ultricies nunc eu enim dignissim, sed laoreet odio blandit.",
    "imageURL" : "https://cdn0.fahasa.com/media/catalog/product/n/x/nxbtre_full_05422022_014206.jpg",
    "author" : "Tony Buổi Sáng"
}]

var message = "Thanks for visiting the app!  Our next hackathon is scheduled for the end of Q3.  We hope to see you there, be sure to add your ideas to the app!";

app.get('/messages', function (req, res) {
    res.end(JSON.stringify(message));
})

app.get('/books', function (req, res) {
    res.end(JSON.stringify(ideas));
})

app.get('/books/:id', function (req, res) {
    for (var i = 0; i < ideas.length; i++) {
        if(ideas[i].id == req.params.id){
            res.end(JSON.stringify(ideas[i]));
        }
    }
})

app.post('/books', function (req, res) {
    var newIdea = {
        "title": req.body.title,
        "description": req.body.description,
        "author" : req.body.author,
        "imageURL": req.body.imageURL,
        "id": index + 1
    }

    index++;

    ideas.push(newIdea);
    res.status(201).end(JSON.stringify(newIdea));
})

app.put('/books/:id', function (req, res) {
    var idea;
    for (var i = 0; i < ideas.length; i++) {
        if(ideas[i].id == req.params.id){
            ideas[i].title = req.body.title;
            ideas[i].author = req.body.author;
            ideas[i].description = req.body.description;
            ideas[i].imageURL = req.body.imageURL;
            idea = ideas[i];
        }
    }

    res.end(JSON.stringify(idea));
})

app.delete('/books/:id', function (req, res) {
    for (var i = 0; i < ideas.length; i++) {
        if(ideas[i].id == req.params.id){
            ideas.splice(i, 1);
            res.status(204).end(JSON.stringify(ideas[i]));
        }
    }
});


var server = app.listen(9000, function () {
    var host = server.address().address
    var port = server.address().port
})