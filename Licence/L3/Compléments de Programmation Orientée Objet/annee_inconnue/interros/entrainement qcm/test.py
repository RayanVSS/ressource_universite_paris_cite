import tkinter as tk
import json
import os
import random
import webbrowser

# OPTIONS #
################################################################################
def charger_options():
    chemin_script = os.path.dirname(os.path.abspath(__file__))
    chemin_options = os.path.join(chemin_script, 'options.json')
    
    if os.path.exists(chemin_options):
        with open(chemin_options, 'r', encoding='utf-8') as fichier:
            return json.load(fichier)
    else:
        # Valeurs par défaut si le fichier n'existe pas
        return {
            "passe_explication": False,
            "QCM_blanc_time": 20,
            "QCM_blanc_question": 30,
            "dark_mode": False  # Ajout du mode sombre par défaut
        }

def sauvegarder_options(options):
    chemin_script = os.path.dirname(os.path.abspath(__file__))
    chemin_options = os.path.join(chemin_script, 'options.json')
    with open(chemin_options, 'w', encoding='utf-8') as fichier:
        json.dump(options, fichier, indent=4)

options = charger_options()

def appliquer_theme():
    if options.get("dark_mode", False):
        bg_color = "#2e2e2e"
        fg_color = "#ffffff"
        btn_bg = "#424242"
        entry_bg = "#3c3c3c"
    else:
        bg_color = "#f0f0f0"
        fg_color = "#000000"
        btn_bg = "#e0e0e0"
        entry_bg = "#ffffff"

    fenetre.configure(bg=bg_color)

    # Fonction récursive pour appliquer le thème à tous les widgets
    def theme_widgets(widget):
        for child in widget.winfo_children():
            if isinstance(child, tk.Label):
                child.configure(bg=bg_color, fg=fg_color)
            elif isinstance(child, tk.Button):
                child.configure(bg=btn_bg, fg=fg_color, activebackground=btn_bg)
            elif isinstance(child, tk.Checkbutton):
                child.configure(bg=bg_color, fg=fg_color, activebackground=bg_color, selectcolor=bg_color)
            elif isinstance(child, tk.Frame):
                child.configure(bg=bg_color)
            elif isinstance(child, tk.Text):
                child.configure(bg=entry_bg, fg=fg_color, insertbackground=fg_color)
            elif isinstance(child, tk.Spinbox):
                child.configure(bg=entry_bg, fg=fg_color, insertbackground=fg_color)
            elif isinstance(child, tk.Canvas):
                child.configure(bg=bg_color)
            # Ajouter d'autres widgets si nécessaire
            theme_widgets(child)  # Appel récursif pour les enfants

    theme_widgets(fenetre)

def afficher_options():
    for widget in fenetre.winfo_children():
        widget.pack_forget()

    label_options = tk.Label(fenetre, text="Options du QCM", font=("Arial", int(base_font_size * 1.5)))
    label_options.pack(pady=20)

    # Option pour définir la durée du QCM Blanc
    var_QCM_blanc_time = tk.IntVar(value=options.get("QCM_blanc_time", 20))
    label_QCM_blanc_time = tk.Label(fenetre, text="Durée du QCM Blanc (en minutes):", font=("Arial", base_font_size))
    label_QCM_blanc_time.pack(pady=10)
    spinbox_QCM_blanc_time = tk.Spinbox(fenetre, textvariable=var_QCM_blanc_time, width=5, font=("Arial", base_font_size))
    spinbox_QCM_blanc_time.pack(pady=10)

    # Option pour définir le nombre de questions du QCM Blanc
    var_QCM_blanc_question = tk.IntVar(value=options.get("QCM_blanc_question", 30))
    label_QCM_blanc_question = tk.Label(fenetre, text="Nombre de questions pour le QCM Blanc:", font=("Arial", base_font_size))
    label_QCM_blanc_question.pack(pady=10)
    spinbox_QCM_blanc_question = tk.Spinbox(fenetre, to=len(questions), textvariable=var_QCM_blanc_question, width=5, font=("Arial", base_font_size))
    spinbox_QCM_blanc_question.pack(pady=10)

    # Option pour "Ne pas passer les explications"
    var_passe_explication = tk.BooleanVar(value=options.get("passe_explication", False))
    checkbox_passe_explication = tk.Checkbutton(
        fenetre, text="Ne pas passer les explications", variable=var_passe_explication, font=("Arial", base_font_size)
    )
    checkbox_passe_explication.pack(pady=10)

    # Option pour le mode sombre
    var_dark_mode = tk.BooleanVar(value=options.get("dark_mode", False))
    checkbox_dark_mode = tk.Checkbutton(
        fenetre, text="Mode Sombre", variable=var_dark_mode, font=("Arial", base_font_size)
    )
    checkbox_dark_mode.pack(pady=10)

    # Bouton pour sauvegarder les options et revenir à l'accueil
    def sauvegarder_et_retour():
        options["QCM_blanc_time"] = var_QCM_blanc_time.get()
        options["QCM_blanc_question"] = var_QCM_blanc_question.get()
        options["passe_explication"] = var_passe_explication.get()
        options["dark_mode"] = var_dark_mode.get()  # Sauvegarder le mode sombre
        sauvegarder_options(options)
        appliquer_theme()  # Appliquer le thème après modification
        ecran_accueil()

    bouton_retour = tk.Button(
        fenetre, text="Retour", width=20, command=sauvegarder_et_retour, font=("Arial", base_font_size)
    )
    bouton_retour.pack(pady=20)
    
    # Appliquer le thème aux nouveaux widgets
    appliquer_theme()

################################################################################

# question (Menu) #
################################################################################
def afficher_questions_all():
    # Effacer les widgets précédents
    for widget in fenetre.winfo_children():
        widget.pack_forget()

    label_questions = tk.Label(fenetre, text="Questions et Réponses", font=("Arial", int(base_font_size * 1.5)))
    label_questions.pack(pady=20)

    # Créer un Canvas pour les questions
    canvas = tk.Canvas(fenetre)
    canvas.pack(side=tk.LEFT, fill=tk.BOTH, expand=True)

    # Ajouter une Scrollbar
    scrollbar = tk.Scrollbar(fenetre, orient="vertical", command=canvas.yview)
    scrollbar.pack(side=tk.RIGHT, fill=tk.Y)

    # Configurer le Canvas pour travailler avec la Scrollbar
    canvas.configure(yscrollcommand=scrollbar.set)

    # Créer un Frame dans le Canvas
    questions_frame = tk.Frame(canvas)
    canvas.create_window((0, 0), window=questions_frame, anchor="nw")

    # Parcourir toutes les questions et les afficher
    for question in questions:
        texte_question = f"Q: {question['question']}\n\nR: {question['reponse']}\n\nE: {question['explication']}\n\n"
        # Utiliser un widget Text pour permettre le renvoi à la ligne
        text_question = tk.Text(questions_frame, height=10, wrap=tk.WORD, font=("Arial"))
        text_question.insert(tk.END, texte_question)
        text_question.config(state=tk.DISABLED)  # Désactiver la modification
        text_question.pack(anchor="w", pady=20, padx=20, fill=tk.BOTH, expand=True)

    # Mettre à jour le scrollable area
    questions_frame.update_idletasks()  # Mettre à jour les dimensions du frame
    canvas.config(scrollregion=canvas.bbox("all"))  # Ajuster la scrollregion au frame

    bouton_retour = tk.Button(fenetre, text="Retour", width=10, command=ecran_accueil, font=("Arial", base_font_size))
    bouton_retour.pack(side=tk.BOTTOM, anchor=tk.SE, padx=5, pady=5)

    # Appliquer le thème aux nouveaux widgets
    appliquer_theme()
################################################################################

# Questions pour le jeu #
################################################################################
def charger_questions(file):
    chemin_script = os.path.dirname(os.path.abspath(__file__))
    chemin_json = os.path.join(chemin_script, file)
    with open(chemin_json, 'r', encoding='utf-8') as fichier:
        return json.load(fichier)

# Mélanger les questions 
def melanger_questions():
    global questions_melangees
    if etat == "QCMIA":
        questions_melangees = random.sample(question_IA, len(question_IA))
    else:
        questions_melangees = random.sample(questions, len(questions))  # Mélanger la liste des questions
################################################################################

# Règles du QCM et affichage du jeu #
################################################################################
# Vérifier la réponse et afficher l'explication
def verifier_reponse(reponse_choisie):
    global index_question, compteur_bonnes_reponses, questions_fausses
    question_actuelle = questions_melangees[index_question]
    if reponse_choisie == question_actuelle["reponse"]:
        label_resultat.config(text="Bonne réponse!")
        compteur_bonnes_reponses += 1
        if not options.get("passe_explication", False):
            fenetre.after(500, question_suivante)
        else:
            bouton_suivant.config(state=tk.NORMAL)
        if question_actuelle in questions_fausses:
            questions_fausses.remove(question_actuelle)
    else:
        label_resultat.config(text="Mauvaise réponse!")
        if not recommencer_fausse:
            questions_fausses.append(question_actuelle)  # Ajouter la question à la liste des fausses réponses
        bouton_suivant.config(state=tk.NORMAL)
    explication_texte.delete(1.0, tk.END)
    explication_texte.insert(tk.END, question_actuelle["explication"])
    bouton_vrai.config(state=tk.DISABLED)
    bouton_faux.config(state=tk.DISABLED)
    label_compteur.config(text=f"Bonnes réponses : {compteur_bonnes_reponses}")

def question_suivante():
    global index_question, Timer_en_cours, timer_id
    index_question += 1
    if index_question < len(questions_melangees):
        afficher_question()
        bouton_vrai.config(state=tk.NORMAL)
        bouton_faux.config(state=tk.NORMAL)
        bouton_suivant.config(state=tk.DISABLED)
    else:
        if timer_id is not None:
            fenetre.after_cancel(timer_id)
            timer_id = None
        label_question.delete(1.0, tk.END)
        label_question.insert(tk.END, "Fin du QCM !")
        bouton_suivant.pack_forget()
        bouton_recommencer.pack(pady=20)
        bouton_Menu.pack(pady=20)
        if questions_fausses:
            bouton_recommencer_fausses.pack(pady=20)  # Afficher le bouton si des questions ont été mal répondues
        bouton_vrai.config(state=tk.DISABLED)
        bouton_faux.config(state=tk.DISABLED)
        Timer_en_cours = False

# Fonction pour recommencer le QCM
def recommencer_qcm():
    global index_question, compteur_bonnes_reponses 
    index_question = 0
    compteur_bonnes_reponses = 0
    bouton_vrai.config(state=tk.NORMAL)
    bouton_faux.config(state=tk.NORMAL)
    melanger_questions()
    afficher_qcm()

def recommencer_qcm_fin():
    global compteur_bonnes_reponses
    compteur_bonnes_reponses = 0  # Réinitialiser le compteur
    bouton_vrai.config(state=tk.NORMAL)
    bouton_faux.config(state=tk.NORMAL)
    recommencer_qcm()
    
def recommencer_qcm_fausses():
    global questions_melangees, index_question, compteur_bonnes_reponses, questions_fausses, recommencer_fausse
    recommencer_fausse = True
    questions_melangees = random.sample(questions_fausses, len(questions_fausses))  # Mélanger les questions fausses
    index_question = 0
    compteur_bonnes_reponses = 0
    afficher_qcm()
    bouton_recommencer_fausses.pack_forget()  # Masquer le bouton après le redémarrage
    bouton_vrai.config(state=tk.NORMAL)
    bouton_faux.config(state=tk.NORMAL)


def demarrer_qcm():
    global etat
    bouton_vrai.config(state=tk.NORMAL)
    bouton_faux.config(state=tk.NORMAL)
    if etat == "QCM":
        afficher_qcm()  # Rappeler afficher_qcm pour afficher l'état courant
    else:
        etat = "QCM"
        recommencer_qcm()  # Redémarrer si toutes les questions sont passées

def demarrer_qcmIA():
    global etat
    bouton_vrai.config(state=tk.NORMAL)
    bouton_faux.config(state=tk.NORMAL)
    if etat == "QCMIA":
        afficher_qcm()  # Rappeler afficher_qcm pour afficher l'état courant
    else:
        etat = "QCMIA"
        recommencer_qcm()  # Redémarrer si toutes les questions sont passées 
    
# Modifier afficher_fin_temps pour s'assurer que le timer est arrêté
def afficher_fin_temps():
    global Timer_en_cours, timer_id
    if timer_id is not None:
        fenetre.after_cancel(timer_id)
        timer_id = None
    for widget in fenetre.winfo_children():
        widget.pack_forget()
    
    label_fin = tk.Label(
        fenetre, 
        text=f"Temps écoulé ! Vous avez obtenu {compteur_bonnes_reponses} bonnes réponses.", 
        font=("Arial", int(base_font_size * 1.5))
    )
    label_fin.pack(pady=20)

    bouton_recommencer.config(text="Retour au menu", command=ecran_accueil, font=("Arial", base_font_size))
    bouton_recommencer.pack(pady=20)
    Timer_en_cours = False  # Indiquer que le timer est terminé
    appliquer_theme ()

# Afficher la question actuelle
def afficher_question():
    question_actuelle = questions_melangees[index_question]
    label_question.delete(1.0, tk.END)  # Effacer l'ancienne question
    label_question.insert(tk.END, question_actuelle["question"])  # Insérer la nouvelle question
    label_resultat.config(text="")
    explication_texte.delete(1.0, tk.END)  # Effacer l'explication précédente
    label_questions_restantes.config(text=f"Questions restantes : {len(questions_melangees) - index_question} / {len(questions_melangees)}")
    bouton_suivant.config(state=tk.DISABLED)

# Fonction pour démarrer le QCM Blanc
def demarrer_qcm_blanc():
    global compteur_bonnes_reponses, index_question, Timer_en_cours, questions_melangees, etat, temps_restant
    if not etat == "QCMblanc":
        etat = "QCMblanc"
        compteur_bonnes_reponses = 0
        index_question = 0
        melanger_questions()
        temps_restant = options.get("QCM_blanc_time", 30) * 60
        mettre_a_jour_timer()  # Démarrer le timer 
        Timer_en_cours = True
    questions_melangees = questions_melangees[:options.get("QCM_blanc_question", 30)]  # Garder seulement les 30 premières questions
    afficher_qcm()       
    label_timer.pack(pady=10)  # Afficher le label du timer
    # Petit bug à régler (Merci Archie)
    bouton_vrai.config(state=tk.NORMAL)
    bouton_faux.config(state=tk.NORMAL)

# Afficher l'interface du QCM (pour les deux modes)
def afficher_qcm():
    for widget in fenetre.winfo_children():
        widget.pack_forget()

    frame_question.pack(pady=20, fill=tk.BOTH, expand=True)
    bouton_vrai.pack(side=tk.LEFT, padx=20, pady=10, expand=True)
    bouton_faux.pack(side=tk.RIGHT, padx=20, pady=10, expand=True)
    label_resultat.pack(pady=10)    
    explication_texte.pack(pady=10, fill=tk.BOTH, expand=True)
    label_questions_restantes.pack(pady=10)
    label_compteur.pack(pady=10)
    bouton_Menu.pack(side=tk.BOTTOM, anchor=tk.SE, padx=5, pady=5)
    bouton_suivant.pack(side=tk.BOTTOM, anchor=tk.S, padx=5, pady=5)
    afficher_question()

# Fonction pour mettre à jour le timer toutes les secondes
def mettre_a_jour_timer():
    global Timer_en_cours, timer_id, temps_restant
    minutes, secondes = divmod(temps_restant, 60)
    label_timer.config(text=f"Temps restant : {minutes:02}:{secondes:02}")
    if temps_restant < 60:
        label_timer.config(fg="red")
    else:
        # Mettre à jour la couleur du timer en fonction du thème
        label_timer.config(fg=("#ffffff" if options.get("dark_mode", False) else "#000000"))
    if temps_restant > 0:
        temps_restant -= 1
        timer_id = fenetre.after(1000, mettre_a_jour_timer)
    else:
        if etat == "QCMblanc":
            afficher_fin_temps()
################################################################################

# Menu #
################################################################################
# Fonction pour l'écran d'accueil
def ecran_accueil():
    # Effacer les widgets précédents
    for widget in fenetre.winfo_children():
        widget.pack_forget()

    # Créer les boutons pour l'accueil
    bouton_jouer = tk.Button(
        fenetre, text="Jouer", width=20, command=demarrer_qcm, font=("Arial", base_font_size)
    )
    bouton_jouer.pack(pady=20, fill=tk.X, padx=50)

    bouton_qcm_blanc = tk.Button(
        fenetre, text="QCM Blanc", width=20, command=demarrer_qcm_blanc, font=("Arial", base_font_size)
    )
    bouton_qcm_blanc.pack(pady=20, fill=tk.X, padx=50)
    
    bouton_jouerIA = tk.Button(
        fenetre, text="IA", width=20, command=demarrer_qcmIA, font=("Arial", base_font_size)
    )
    bouton_jouerIA.pack(pady=20, fill=tk.X, padx=50)

    bouton_options = tk.Button(
        fenetre, text="Options", width=20, command=afficher_options, font=("Arial", base_font_size)
    )
    bouton_options.pack(pady=20, fill=tk.X, padx=50)
    
    bouton_questions = tk.Button(
        fenetre, text="Questions", width=20, command=afficher_questions_all, font=("Arial", base_font_size)
    )
    bouton_questions.pack(pady=20, fill=tk.X, padx=50)
    
    def ouvrir_page_web():
        url = "https://moodle.u-paris.fr/course/view.php?id=1650"  
        webbrowser.open(url)

    bouton_ouvrir_web = tk.Button(
        fenetre, text="Page Moodle", width=20, command=ouvrir_page_web, font=("Arial", base_font_size)
    )
    bouton_ouvrir_web.pack(pady=20, fill=tk.X, padx=50)
    
    label_bienvenue = tk.Label(
        fenetre, text="\"2e contrôle probablement le 15/11.\"", font=("Arial", int(base_font_size * 1.5))
    )
    label_bienvenue.pack(pady=20)

    # Appliquer le thème aux nouveaux widgets
    appliquer_theme()
################################################################################

# Initialiser l'interface graphique
fenetre = tk.Tk()
fenetre.title("QCM Vrai/Faux by Belhassen Rayan")

# Obtenir la résolution de l'écran
screen_width = fenetre.winfo_screenwidth()
screen_height = fenetre.winfo_screenheight()

# Définir la taille de la fenêtre à 50% de la largeur et 80% de la hauteur de l'écran
window_width = int(screen_width * 0.5)
window_height = int(screen_height * 0.8)
fenetre.geometry(f"{window_width}x{window_height}")

fenetre.resizable(True, True)  # Permettre le redimensionnement de la fenêtre

# Définir une taille de police de base relative à la hauteur de l'écran
base_font_size = max(10, int(window_height / 50))  # Ajuster selon vos préférences

# Variables globales
index_question = 0
questions = charger_questions('questions.json')
question_IA = charger_questions('questionsIA.json')
questions_melangees = []
compteur_bonnes_reponses = 0
temps_restant = 0
Timer_en_cours = False  # Nouveau pour suivre l'état du timer
timer_id = None
questions_fausses = []
recommencer_fausse = False
etat = ""

# Créer les widgets de l'interface QCM
frame_question = tk.Frame(fenetre)
# Ne pas définir manuellement les couleurs ici
label_question = tk.Text(
    frame_question, 
    height=5, 
    wrap=tk.WORD, 
    font=("Arial", base_font_size)
)
label_question.pack(fill=tk.BOTH, expand=True)

bouton_vrai = tk.Button(
    fenetre, 
    text="Vrai", 
    width=10, 
    command=lambda: verifier_reponse(True), 
    font=("Arial", base_font_size)
)
bouton_faux = tk.Button(
    fenetre, 
    text="Faux", 
    width=10, 
    command=lambda: verifier_reponse(False), 
    font=("Arial", base_font_size)
)
label_resultat = tk.Label(fenetre, text="", font=("Arial", base_font_size))
explication_texte = tk.Text(
    fenetre, 
    height=9, 
    wrap=tk.WORD, 
    font=("Arial", int(base_font_size*0.9))
)
label_questions_restantes = tk.Label(
    fenetre, 
    text=f"Questions restantes : {len(questions_melangees)} / {len(questions_melangees)}", 
    font=("Arial", base_font_size)
)
label_compteur = tk.Label(
    fenetre, 
    text=f"Bonnes réponses : {compteur_bonnes_reponses}", 
    font=("Arial", base_font_size)
)
bouton_suivant = tk.Button(
    fenetre, 
    text="Suivant", 
    width=10, 
    command=question_suivante, 
    font=("Arial", base_font_size)
)
bouton_recommencer = tk.Button(
    fenetre, 
    text="Recommencer", 
    width=15, 
    command=recommencer_qcm_fin, 
    font=("Arial", base_font_size)
)
bouton_Menu = tk.Button(
    fenetre, 
    text="Menu", 
    width=15, 
    command=ecran_accueil, 
    font=("Arial", base_font_size)
)
label_timer = tk.Label(
    fenetre, 
    text="", 
    font=("Arial", base_font_size)
)  # Créer le widget pour le timer
bouton_recommencer_fausses = tk.Button(
    fenetre, 
    text="Recommencer sur les questions fausses", 
    width=30, 
    command=recommencer_qcm_fausses, 
    font=("Arial", base_font_size)
)

#l'écran d'accueil
ecran_accueil()

# Appliquer le thème $
appliquer_theme()

# Lancer la fenêtre principale
fenetre.mainloop()
