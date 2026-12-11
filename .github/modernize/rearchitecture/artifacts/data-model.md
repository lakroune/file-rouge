# Existing data model

## Persistence model

The project uses JPA entities with PostgreSQL. `Utilisateur` is an abstract entity mapped to `utilisateurs` and uses `JOINED` inheritance. It stores `id`, `nom`, `prenom`, unique `email`, `password`, and immutable `dateCreation`; `dateCreation` is initialized by `@PrePersist`.

## Authentication-relevant entity

- `Utilisateur` — base identity record for users; `email` is unique and `password` is persisted as a regular string field. No account-active, email-verified, refresh-token, reset-token, or token-expiry field was observed in this entity.
- `Admin`, `Apprenant`, and `Formateur` specialize the user model through the JPA inheritance hierarchy.

## Other entity inventory

`Projet`, `CahierDesCharges`, `Exigence`, `Livrable`, `AnalyseCode`, `ResultatExigence`, `SessionEvaluation`, `Question`, `Reponse`, `MiseEnSituation`, `Solution`, `Evaluation`, `Competence`, and `Promotion` are mapped domain entities. Their relationships form the project → requirements/deliverables → code analysis → evaluation-session → questions/answers/assessment flow.

## Transaction evidence

No `@Transactional` annotation was found in the inspected authentication controller/service boundary. Controller methods currently contain no persistence operation, so no authentication transaction boundary is established by the current implementation.
