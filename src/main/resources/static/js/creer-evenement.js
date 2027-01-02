const formulaire = document.getElementById('formulaire');
const bouton = formulaire.querySelector('button');
const message = document.getElementById('message');
const champs = ['titre', 'dateDebut', 'lieu', 'description'];

function afficherErreurs(erreurs) {
  for (const champ of champs) {
    document.getElementById(`erreur-${champ}`).textContent = erreurs[champ] ?? '';
    formulaire.elements[champ].setAttribute('aria-invalid', champ in erreurs);
  }
  const premier = champs.find((champ) => champ in erreurs);
  if (premier) formulaire.elements[premier].focus();
}

function afficherMessage(texte, etat) {
  message.textContent = texte;
  message.dataset.etat = etat;
}

formulaire.addEventListener('submit', async (evenement) => {
  evenement.preventDefault();
  afficherErreurs({});
  afficherMessage('', '');
  bouton.disabled = true;

  const donnees = Object.fromEntries(new FormData(formulaire));
  // L'heure saisie est locale ; l'API attend une date ISO en UTC.
  donnees.dateDebut = donnees.dateDebut ? new Date(donnees.dateDebut).toISOString() : null;

  try {
    const reponse = await fetch('/api/evenements', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(donnees),
    });
    const resultat = await reponse.json();
    if (reponse.ok) {
      formulaire.reset();
      afficherMessage(`L'événement « ${resultat.titre} » est créé.`, 'succes');
    } else if (resultat.erreurs) {
      afficherErreurs(resultat.erreurs);
    } else {
      throw new Error(`Réponse ${reponse.status}`);
    }
  } catch {
    afficherMessage("L'événement n'a pas pu être créé. Réessayez dans un instant.", 'echec');
  } finally {
    bouton.disabled = false;
  }
});
