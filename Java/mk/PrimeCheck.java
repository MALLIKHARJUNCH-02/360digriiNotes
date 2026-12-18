class Prime {
    public boolean isPrime(int num) {
        if (num == 0 || num == 1) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i <= Math.sqrt(num); i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void checkPrimes(int min, int max, int digit) {
        for (int i = min; i <= max; i++) {
            if (isPrime(i) && checkDigit(i, digit) && isAscending(i)) {
                System.out.print(i + "\t");
            }
        }
    }

    public boolean checkDigit(int prime, int digit) {
        int temp = prime;
        while (temp > 0) {
            if (temp % 10 == digit) {
                return true;
            }
            temp /= 10;
        }
        return false;
    }

    public boolean isAscending(int prime) {
        int temp = prime;
        int comp = 9;
        while (temp > 0) {
            if (temp % 10 > comp) {
                return false;
            }
            comp = temp % 10;
            temp /= 10;
        }
        return true;
    }
}

public class PrimeCheck {
    public static void main(String[] args) {
        Prime p1 = new Prime();
        p1.checkPrimes(0, 100, 9);
    }
}
