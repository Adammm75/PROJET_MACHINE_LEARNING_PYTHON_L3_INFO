import os  # import qui interagit avec le système d'exploitation
import csv # ecrire et lire les fichiers csv
import datetime # manipuler les dates et heures
import subprocess 
from tkinter import *  # import tous les éléments de base de Tkinter 
from tkinter import messagebox, Toplevel, Scrollbar, Text, RIGHT, Y, LEFT, BOTH, END
import ttkbootstrap as ttk
from ttkbootstrap.constants import *



# Journalisation 
def log_action(action, utilisateur):
    with open("journal.csv", "a", newline="") as f:
        writer = csv.writer(f)
        writer.writerow([datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S"), action, utilisateur])



#  Interface principale
def interface_app():
    root.deiconify()  # 👉 Affiche enfin la vraie fenêtre
    root.geometry("400x450")
    ttk.Label(root, text="Gestion des utilisateurs", font=("Segoe UI", 16, "bold")).pack(pady=20)

    ttk.Button(root, text="➕ Ajouter", width=35, command=ajouter_utilisateur).pack(pady=5)
    ttk.Button(root, text="❌ Supprimer", width=35, command=supprimer_utilisateur).pack(pady=5)
    ttk.Button(root, text="🔐 Modifier MDP", width=35, command=modifier_mdp).pack(pady=5)
    ttk.Button(root, text="🔍 Vérifier", width=35, command=verifier_utilisateur).pack(pady=5)
    ttk.Button(root, text="📋 Lister", width=35, command=lister_utilisateurs).pack(pady=5)
    ttk.Separator(root, bootstyle="secondary").pack(fill="x", pady=15)
    ttk.Button(root, text="Quitter", bootstyle=DARK, width=35, command=root.destroy).pack(pady=10)

# Connexion administrateur
def interface_admin():
    login = Toplevel()
    login.title("Connexion administrateur")
    login.geometry("350x180")
    login.resizable(False, False)
    login.grab_set()

    ttk.Label(login, text="Mot de passe admin", font=("Segoe UI", 12, "bold")).pack(pady=15)
    entry = ttk.Entry(login, show="*", width=30)
    entry.pack(pady=5)
    entry.focus()

    def verifier():
        if entry.get() == "admin123":
            log_action("Connexion", "Administrateur")
            login.destroy()
            interface_app()
        else:
            messagebox.showerror("Erreur", "Mot de passe incorrect.")
            entry.delete(0, END)

    ttk.Button(login, text="Valider", bootstyle=PRIMARY, command=verifier).pack(pady=10)
    ttk.Button(login, text="Quitter", bootstyle=DANGER, command=root.destroy).pack()

# Fonctions utilisateurs
def ajouter_utilisateur():
    def confirmer():
        user, pwd = u_entry.get(), p_entry.get()
        if user and pwd:
            res = subprocess.run(["net", "user", user, pwd, "/add"], capture_output=True, text=True, shell=True)
            if res.returncode == 0:
                messagebox.showinfo("Succès", f"Utilisateur '{user}' ajouté.")
                log_action("Ajout utilisateur", user)
                fenetre.destroy()
            else:
                messagebox.showerror("Erreur", res.stderr.strip())
        else:
            messagebox.showwarning("Champs requis", "Veuillez remplir tous les champs.")

    fenetre = Toplevel(root)
    fenetre.title("Ajouter utilisateur")
    fenetre.geometry("300x200")
    ttk.Label(fenetre, text="Nom d'utilisateur").pack(pady=5)
    u_entry = ttk.Entry(fenetre); u_entry.pack()
    ttk.Label(fenetre, text="Mot de passe").pack(pady=5)
    p_entry = ttk.Entry(fenetre, show="*"); p_entry.pack()
    ttk.Button(fenetre, text="Ajouter", bootstyle=SUCCESS, command=confirmer).pack(pady=10)

# delete user
def supprimer_utilisateur():
    def confirmer():
        user = u_entry.get()
        if user:
            res = subprocess.run(["net", "user", user, "/delete"], capture_output=True, text=True, shell=True)
            if res.returncode == 0:
                messagebox.showinfo("Supprimé", f"Utilisateur '{user}' supprimé.")
                log_action("Suppression utilisateur", user)
                fenetre.destroy()
            else:
                messagebox.showerror("Erreur", res.stderr.strip())
        else:
            messagebox.showwarning("Champ requis", "Nom requis.")

    fenetre = Toplevel(root)
    fenetre.title("Supprimer utilisateur")
    fenetre.geometry("300x120")
    ttk.Label(fenetre, text="Nom d'utilisateur").pack(pady=5)
    u_entry = ttk.Entry(fenetre); u_entry.pack()
    ttk.Button(fenetre, text="Supprimer", bootstyle=DANGER, command=confirmer).pack(pady=10)

#edit mdp
def modifier_mdp():
    def confirmer():
        user, pwd = u_entry.get(), p_entry.get()
        if user and pwd:
            res = subprocess.run(["net", "user", user, pwd], capture_output=True, text=True, shell=True)
            if res.returncode == 0:
                messagebox.showinfo("Modifié", f"Mot de passe modifié pour '{user}'.")
                log_action("Modification mot de passe", user)
                fenetre.destroy()
            else:
                messagebox.showerror("Erreur", res.stderr.strip())
        else:
            messagebox.showwarning("Champs requis", "Remplir les champs.")

    fenetre = Toplevel(root)
    fenetre.title("Modifier mot de passe")
    fenetre.geometry("300x180")
    ttk.Label(fenetre, text="Nom d'utilisateur").pack(pady=5)
    u_entry = ttk.Entry(fenetre); u_entry.pack()
    ttk.Label(fenetre, text="Nouveau mot de passe").pack(pady=5)
    p_entry = ttk.Entry(fenetre, show="*"); p_entry.pack()
    ttk.Button(fenetre, text="Modifier", bootstyle=INFO, command=confirmer).pack(pady=10)

def verifier_utilisateur():
    def confirmer():
        user = u_entry.get()
        users = os.popen("net user").read()
        if user.lower() in users.lower():
            messagebox.showinfo("Existe", f"✅ L'utilisateur '{user}' existe.")
            log_action("Vérification", user)
        else:
            messagebox.showerror("Inexistant", f"❌ L'utilisateur '{user}' n'existe pas.")
            log_action("Vérification échouée", user)
        fenetre.destroy()

    fenetre = Toplevel(root)
    fenetre.title("Vérifier utilisateur")
    fenetre.geometry("300x120")
    ttk.Label(fenetre, text="Nom d'utilisateur").pack(pady=5)
    u_entry = ttk.Entry(fenetre); u_entry.pack()
    ttk.Button(fenetre, text="Vérifier", bootstyle=PRIMARY, command=confirmer).pack(pady=10)

# list users
def lister_utilisateurs():
    res = subprocess.run(["net", "user"], capture_output=True, text=True, shell=True)
    if not res.stdout:
        messagebox.showerror("Erreur", "Lancer en tant qu'administrateur.")
        return

    fenetre = Toplevel(root)
    fenetre.title("Utilisateurs")
    fenetre.geometry("500x300")
    ttk.Label(fenetre, text="Utilisateurs Windows", font=("Segoe UI", 12, "bold")).pack(pady=10)
    frame = ttk.Frame(fenetre); frame.pack(fill=BOTH, expand=True, padx=10, pady=10)
    txt = Text(frame, wrap="word", font=("Segoe UI", 10))
    txt.insert(END, res.stdout.strip()); txt.config(state="disabled")
    txt.pack(side=LEFT, fill=BOTH, expand=True)
    scroll = Scrollbar(frame, command=txt.yview); scroll.pack(side=RIGHT, fill=Y)
    txt.config(yscrollcommand=scroll.set)
    log_action("Liste des utilisateurs", "Tous")

# ------------------- Lancement -------------------
root = ttk.Window(themename="cosmo")
root.withdraw()  # Ne pas afficher la fenêtre principale tant que l'admin n'est pas connecté
interface_admin()
root.mainloop()
