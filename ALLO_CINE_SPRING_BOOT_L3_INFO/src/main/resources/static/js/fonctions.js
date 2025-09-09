$(document).ready(function() {
    // Lorsque l'utilisateur clique sur un cinéma
    $('.cine').on('click', afficherFilms);
});

function afficherFilms()
{
    var codeCine = $(this).data('codecine');
    var nomCine = $(this).data('nomcine');
    $.ajax({
        url: '/cinemas/' + codeCine + '/films',
        method: 'GET',
        success: function(films) {
            $('#divFilms').empty();
            let chaine = `<h1>Liste des films du cinéma : ${nomCine}</h1>`;
            chaine = chaine + `<div class="row">`;
            films.forEach(function(film) {
                chaine = chaine + `
                            <div class="col-md-2 g-4">
                                <div class="card">
                                    <img src="${film.imageFilm}" class="card-img-top" alt="...">
                                        <div class="card-body">
                                            <p class="card-text">${film.nomFilm}</p>
                                            <p class="card-text">Nombre de votes : ${film.nbVotes}</p>
                                            <p class="card-text">Total des votes : ${film.totalVotes}</p>
                                            <input type="hidden" name="codeFilm" value="${film.codeFilm}" />
                                            <div id="divEtoiles">
                                                <a onclick="voter(${film.codeFilm},1)" href=''>☆</a>
                                                <a onclick="voter(${film.codeFilm},2)" href=''>☆</a>
                                                <a onclick="voter(${film.codeFilm},3)" href=''>☆</a>
                                                <a onclick="voter(${film.codeFilm},4)" href=''>☆</a>
                                                <a onclick="voter(${film.codeFilm},5)" href=''>☆</a>
                                            </div>
                                        </div>
                                </div>
                            </div>
                    `;
            });
            chaine = chaine + `</div>`;
            $('#divFilms').append(chaine);
        },
        error: function() {
            alert('Une erreur s\'est produite lors du chargement des films.');
        }
    });
}

function voter(codeFilm, note)
{
    $.ajax({
        url: '/film/' + codeFilm + '/' + note,
        method: 'GET',
        success: function() {
            afficherFilms();
        },
        error: function() {
            alert('Une erreur s\'est produite lors du vote.');
        }
    });
}