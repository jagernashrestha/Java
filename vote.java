<html>
    <head>
        <style>
            @import url(https://fonts.googleapis.com/css?family=Varela+Round);
            *, *:before, *:after {
                box-sizing: border-box;
            }
            body {
                background: #383a3f;
                font-family: "Varela Round", sans-serif;
                display: flex;
                flex-direction: row;
            }
            .card {
        
                background: #1f2124;
                box-shadow: 0 0 20px rgba(0, 0, 0, 0.4);
                border-radius: 5px;
                margin: 50px 20px 20px 20px;
                width: calc(33.3333% - 40px);
                /* 1/3 minus the margins (20+20) */
                padding: 20px;
                text-align: center;
                color: white;
                float: left;
            }
            @media (max-width: 768px) {
                .card {
                    margin: 10px 20px;
                    width: calc(100% - 40px);
                }
                .card:first-child {
                    margin-top: 20px;
                }
            }
            .card .title {
                font-size: 25px;
            }
            .card .icon {
                margin: 50px 0;
            }
            .card .icon svg {
                width: 100px;
                height: 100px;
            }
            .card .icon svg path {
                fill: #5616C5;
            }
            .card .features ul {
                padding: 0;
                margin: 20px 0 50px 0;
                list-style-type: none;
            }
            .card .features ul li {
                margin: 10px 0;
                font-size: 14px;
            }
            .card .features ul li span {
                border-bottom: 2px dotted #5616C5;
            }
            .card .btn {
                display: block;
                background: #5616C5;
                color: white;
                padding: 15px 20px;
                margin: 20px 0;
                border-radius: 5px;
                box-shadow: rgba(0, 0, 0, 0.9);
                transition: all 200ms ease-in-out;
                text-decoration: none;
            }
            .card .btn:hover {
                background: #353b43;
            }
 
        </style>
         <link rel="stylesheet" href="/static/css/nav.css">
    </head>
    <body>
        <ul class="nav-ul">
            <li class="nav-li"><a class="nav-a" href="/">Qr generator</a></li>
            <li class="nav-li"><a class="nav-a" href="/ofline_vote">Voting portal</a></li>
            <li class="nav-li" style="float:right"><a class="nav-a" class="nav-active" href="/logout">Logout</a></li>
          </ul>

          <br><br>


        {% if data|length !=0 %}
        {% for i in data %}
            <div class="card">

                <div class="title">#P-{{i["p_code"]}}</div>
            
                <div class="icon" style="text-align: center;">
                <!-- svg enable-background="new 0 0 512 512" height="512px" id="Layer_1" version="1.1" viewBox="0 0 512 512" width="512px" xml:space="preserve" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink"><path d="M468.493,101.637L371.955,5.098H159.57v77.231H43.724v424.769h308.923v-77.231h115.846V101.637z   M371.955,32.401l69.236,69.235h-69.236V32.401z M63.031,487.79V101.637h173.769v96.538h96.538V487.79H63.031z M256.108,109.632  l69.236,69.235h-69.236V109.632z M352.647,410.56V178.867l-96.538-96.538h-77.231V24.406h173.769v96.538h96.538V410.56H352.647z" fill="#37404D"/></svg -->
                    <img src='{{i["img"]}}' style="width:50%">
                </div><!--/icon-->
            
                <div class="features">
                <ul>
                    <h3><li><span>Name: </span> {{i["name"]}}</li>
                    <li><span>code: </span> {{i["p_code"]}}</li></h3>
                </ul>
                </div><!--/features-->
            
                <a onclick="vote({{i["id"]}},`{{i["name"]}}`,`{{i["p_code"]}}`)" class="btn">Vote Now</a>
            
            </div><!--/card-->
          {% endfor %}
        {% else %}
          <h1 style="color: white; text-align: center;"> No project found! </h1>
        {% endif %}
        <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

        <script>
            /**
 * sends a request to the specified url from a form. this will change the window location.
 * @param {string} path the path to send the post request to
 * @param {object} params the parameters to add to the url
 * @param {string} [method=post] the method to use on the form
 */

        function post(path, params, method='post') {

            // The rest of this code assumes you are not using a library.
            // It can be made less verbose if you use one.
            const form = document.createElement('form');
            form.method = method;
            form.action = path;

            for (const key in params) {
            if (params.hasOwnProperty(key)) {
                const hiddenField = document.createElement('input');
                hiddenField.type = 'hidden';
                hiddenField.name = key;
                hiddenField.value = params[key];

                form.appendChild(hiddenField);
            }
            }

            document.body.appendChild(form);
            form.submit();
            }
        </script>
        <script>
            function vote(id,name,code) {
                 Swal.fire({
                    title: `Are your sure you want to vote\nname:${name}\n code: P-${code} ?`,
                    showDenyButton: true,
                    showCancelButton: false, 
                    confirmButtonText: "Conform",
                    denyButtonText: `Deny`
                    }).then((result) => {
                    /* Read more about isConfirmed, isDenied below */
                    if (result.isConfirmed) {
                        post("/ofline_vote",{id:id});
                    } else if (result.isDenied) {
                        Swal.fire("Changes are not saved", "", "info");
                    }
                });

            }
        </script>
    </body>
</html>