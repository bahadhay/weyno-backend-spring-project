package tn.weyno.bus.entity;

/** États possibles d'un bus. Seul un bus EN_SERVICE peut être affecté à un voyage. */
public enum EtatBus {
    EN_SERVICE,
    EN_MAINTENANCE,
    HORS_SERVICE
}
