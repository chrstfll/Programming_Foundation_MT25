import sys
from model.template import RiskAssessor
from bacaData import read_customers_from_csv, print_customer_report, update_summary, print_summary

if len(sys.argv) < 2:
    print(f'Usage: python {sys.argv[0]} <filename>')
else:
    filename = sys.argv[1]
    data = read_customers_from_csv(filename)

    summary = {
        "Eligible": 0,
        "Not Eligible": 0,
        "Manual Review": 0
    }

    for dat in data:
        decision = RiskAssessor().assess(dat)
        print_customer_report(dat, decision)
        update_summary(summary, decision)

    print_summary(summary)


