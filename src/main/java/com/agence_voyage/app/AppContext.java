package com.agence_voyage.app;


import com.agence_voyage.dao.implementation.*;
import com.agence_voyage.service.*;

public class AppContext {

    public static final VolService volService = new VolService(new VolDAO());

    public static final PassagerService passagerService = new PassagerService(new PassagerDAO());

    public static final ReservationService reservationService = new ReservationService(new ReservationDAO());

    public static final EscaleService escaleService = new EscaleService(new EscaleDAO());
}



/*
LoginFrame.java
    ↓ utilise
AppContext.volService
    ↓ utilise
VolService.java (logique métier)
    ↓ utilise
VolDAO.java (SQL)
    ↓ utilise
DBConnection.java (connexion)
    ↓
PostgreSQL 
*/