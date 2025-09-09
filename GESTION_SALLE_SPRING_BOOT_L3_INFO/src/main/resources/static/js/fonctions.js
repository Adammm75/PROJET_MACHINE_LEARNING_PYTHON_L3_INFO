function creerManif()
{
    $.ajax
    (
        {
            url:"/salle",
            method:"get",
            success: function(salles) {
                $('#divPrincipale').empty();
                let chaine =
                    `<form action="/creerManif" method="post">
                        <div class="row">
                          <div class="col">
                            <input name="txtNomManif" type="text" class="form-control" placeholder="Nom manifestation">
                          </div>
                        </div>
                        <br>
                        <div class="row">
                          <div class="col">
                          <label class="label-form">Date début</label>
                            <input name="txtDateDebut" type="date" class="form-control">
                          </div>
                          <div class="col">
                          <label class="label-form">Date début</label>
                            <input name="txtDateFin" type="date" class="form-control">
                          </div>
                        </div>
                        <br>
                        <div class="row">
                        <div class="col">
                        <label class="label-form">Salle</label>
                        <select class="form-control" name="lstSalles">
                    `;
                salles.forEach(function(salle) {
                    chaine = chaine +
                        `
                            <option value="${salle.id}">${salle.nomSalle}</option>
                        `
                });
                chaine = chaine + `</select></div></div><br><input type="submit" value="Créer manifestation" class=" form-control btn btn-primary"></form>`;
                $('#divPrincipale').append(chaine);
            },
            error:function () {
                alert('Erreur de chargement des salles');
            }
        }
    );
}

function afficherManif()
{
    $.ajax
    (
        {
            url:"/manifestations",
            method:"get",
            success: function(manifestations) {
                $('#divPrincipale').empty();
                var chaine = "<div id='divManifs'>";
                manifestations.forEach(function(manifestation) {
                    chaine = chaine +
                        `
                            <div class="card text-bg-dark" onclick="afficherPlaces(${manifestation.id},'${manifestation.nomManif}',${manifestation.idSalle})">
                              <div class="card-header">${manifestation.nomManif}</div>
                              <div class="card-body">
                                <h5 class="card-title">${manifestation.nomSalle}</h5>
                                <p class="card-text">Du ${manifestation.dateDebut} au  ${manifestation.dateFin}</p>
                                <p class="card-text">${manifestation.nbPlaces} places</p>
                              </div>
                            </div>
                        `
                });
                chaine = chaine + `</div>`;
                $('#divPrincipale').append(chaine);
            },
            error:function () {
                alert('Erreur de chargement des manifestation');
            }
        }
    );
}

function afficherPlaces(idManif,nomManif,idSalle)
{
    $.ajax
    (
    {
            url:"/manifestation/"+idManif+"/salle/"+idSalle,
            method:"get",
            success: function(places) {
                $('#divPrincipale').empty();
                let chaine = "<div id='divPlaces'>";
                places.forEach(function(place)
                {
                    if(place.libre === 0)
                    {
                        chaine = chaine +
                            `
                            <div class="placeLibre" onclick="modifierPlace(${idManif},${idSalle},${place.numPlace},$(this))">
                                <p>${place.numPlace}</p>
                                <p>${place.tarif}</p>
                            </div>
                        `;
                    }
                    else
                    {
                        chaine = chaine +
                            `
                            <div class="placeOccupee" onclick="modifierPlace(${idManif},${idSalle},${place.numPlace},$(this))">
                                <p>${place.numPlace}</p>
                                <p>${place.tarif}</p>
                            </div>
                        `
                    }
                });
                chaine = chaine + `</div></form>`;
                $('#divPrincipale').append(chaine);
            },
            error:function () {
                alert('Erreur de chargement des places');
            }
        }
    );
}

function modifierPlace(idManif,idSalle,idPlace,div)
{
    let libre = 0;
    if(div[0].getAttribute('class') === 'placeLibre')
    {

        libre = 1;
        div[0].className = 'placeOccupee';
    }
    else
    {
        libre = 0;
        div[0].className = 'placeLibre';
    }
    $.ajax
    (
        {
            url:"/reserver/" + idManif + "/" + idSalle + "/" + idPlace + "/" + libre,
            method:"get",
            success: function() {

            },
            error:function () {
                alert('Erreur de réservation');
            }
        }
    );

}




