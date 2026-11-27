# recommendation.py
from models import UserData

def generate_recommendations(user_data: UserData):
    # À compléter avec un vrai algorithme de machine learning

    # Pour l'instant, retourne une liste de livres en exemple
    recommendations = [
        {"book_id": 101, "title": "Dune"},
        {"book_id": 102, "title": "Fondation"},
        {"book_id": 103, "title": "Hypérion"}
    ]
    return recommendations
