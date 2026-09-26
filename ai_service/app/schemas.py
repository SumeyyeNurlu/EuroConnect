from datetime import datetime
from typing import List, Optional

from pydantic import BaseModel, Field


class TransferEvent(BaseModel):
    transferId: str = Field(..., description="Unique transfer identifier")
    senderUserId: int = Field(..., description="User ID of sender")
    senderIban: str = Field(..., description="IBAN of sender")
    receiverIban: str = Field(..., description="IBAN of receiver")
    amount: float = Field(..., gt=0, description="Transfer amount")
    currency: str = Field(..., min_length=3, max_length=3, description="ISO currency code")
    timestamp: datetime = Field(..., description="Transfer submission time")
    deviceId: Optional[str] = Field(default=None, description="Device identifier")
    ipAddress: Optional[str] = Field(default=None, description="Source IP address")
    location: Optional[str] = Field(default=None, description="Transfer location or region")
    previousTransactionCount: int = Field(default=0, ge=0, description="Transaction count for the user")


class RiskDecisionResponse(BaseModel):
    transactionId: str
    riskScore: float = Field(..., ge=0, le=1)
    status: str
    reasonCodes: List[str]
    recommendedAction: str
    modelVersion: str = "v1.0"