def eligible_check (age, salary) :
    MIN_AGE = float(22)
    ELIGIBLE_SALARY = float(8_000_0000)
    MANUAL_REVIEW_SALARY = float(3_000_0000)

    if age <= MIN_AGE :
        decision = "Not Eligible!"
    elif salary >= ELIGIBLE_SALARY :
        decision = "Eligible!"
    elif salary >= MANUAL_REVIEW_SALARY:
        decision = "Manual Review ya!"
    else :
        decision = "Not Eligble"

    return decision