from fastapi import FastAPI

from .model import FraudRiskModel
from .schemas import RiskDecisionResponse, TransferEvent

app = FastAPI(title="EuroConnect AI Fraud Service", version="1.0.0")
model = FraudRiskModel()


@app.get("/health")
def health_check():
    return {"status": "ok", "service": "ai-fraud-service"}


@app.post("/api/v1/fraud/risk", response_model=RiskDecisionResponse)
def evaluate_risk(event: TransferEvent):
    result = model.analyze(event)
    return result