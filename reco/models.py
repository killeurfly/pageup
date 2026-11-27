from pydantic import BaseModel
from typing import List

class UserPurchase(BaseModel):
    book_id: int
    rating: float

class UserData(BaseModel):
    user_id: int
    purchases: List[UserPurchase]
