{ include("$jacamo/templates/common-cartago.asl") } 

!start. 

+!start <- 
    .print("Starting..."); 
    !patrulhar. 

// --- CICLO DA SALA 0 ---
+!patrulhar : pos(0) & sala0_suja(true) <- 
    .print("Cleaning room"); 
    limpar;
    .wait(500);
    !patrulhar.

+!patrulhar : pos(0) & sala0_suja(false) <-
    .print("Moving to room 1"); 
    direita;
    .wait(900); 
    !patrulhar.

// --- CICLO DA SALA 1 ---
+!patrulhar : pos(1) & sala1_suja(true) <- 
    .print("Cleaning room"); 
    limpar;
    .wait(500);
    !patrulhar.

+!patrulhar : pos(1) & sala1_suja(false) <-
    .print("Moving to room 0"); 
    esquerda;
    .wait(1500);
    !patrulhar.