from __future__ import annotations

from typing import List

from .schemas import TransferEvent, RiskDecisionResponse


class FraudRiskModel:
    """Simple risk scoring model for transfer anomaly detection."""

    model_version = "v1.0"

    def analyze(self, event: TransferEvent) -> RiskDecisionResponse:
        score = 0.0
        reasons: List[str] = []

        if event.amount >= 50000:
            score += 0.45
            reasons.append("HIGH_AMOUNT")
        elif event.amount >= 10000:
            score += 0.25
            reasons.append("MEDIUM_AMOUNT")

        if event.previousTransactionCount >= 25:
            score += 0.15
            reasons.append("FREQUENT_TRANSACTIONS")

        if not event.deviceId:
            score += 0.15
            reasons.append("MISSING_DEVICE_ID")

        if not event.location:
            score += 0.10
            reasons.append("MISSING_LOCATION")

        if event.location and ("unknown" in event.location.lower() or "test" in event.location.lower()):
            score += 0.10
            reasons.append("SUSPICIOUS_LOCATION")

        if event.ipAddress and event.ipAddress.startswith("127."):
            score += 0.10
            reasons.append("LOCALHOST_IP")

        if event.amount > 0 and event.amount > 0.8 * 50000:
            score += 0.05
            reasons.append("ABNORMAL_PATTERN")

        score = max(0.0, min(1.0, score))

        if score >= 0.75:
            status = "BLOCK"
            recommended_action = "block_transfer"
        elif score >= 0.45:
            status = "REVIEW"
            recommended_action = "manual_review"
        elif score >= 0.2:
            status = "ALERT"
            recommended_action = "notify_user"
        else:
            status = "ALLOW"
            recommended_action = "allow_transfer"

        if not reasons:
            reasons = ["NORMAL_PATTERN"]

        return RiskDecisionResponse(
            transactionId=event.transferId,
            riskScore=round(score, 4),
            status=status,
            reasonCodes=reasons,
            recommendedAction=recommended_action,
            modelVersion=self.model_version,
        )