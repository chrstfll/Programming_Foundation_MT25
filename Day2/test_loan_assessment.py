import unittest
from day2_24 import asses_customer

class TestLoanAssessment(unittest.TestCase):

    # skenario testing yang mau diujikan

    # test logic eligible
    def test_customer_eligible(self):
        result = asses_customer(25, 9_000_000)
        self.assertEqual(result, "Auto Approve")

    def test_customer_eligible2(self):
        result = asses_customer(25, 9_000_000)
        self.assertNotEqual(result, "Tidak eligible")


    # test logic review manual
    def test_customer_manual_review(self):
        result = asses_customer(22, 5_000_000)
        self.assertEqual(result, "Review Manual")

    def test_customer_manual_review2(self):
        result = asses_customer(22, 5_000_000)
        self.assertNotEqual(result, "Auto Approve")


    # test logic not eligible
    def test_customer_not_eligible(self):
        result = asses_customer(19, 9_000_000)
        self.assertEqual(result, "Tidak eligible")
    
    def test_customer_not_eligible2(self):
        result = asses_customer(19, 9_000_000)
        self.assertNotEqual(result, "Review Manual")

if __name__ == "__main__":
    unittest.main()


