/**
 * Class representing a Rational number as the quotient of two long values
 */
public class Rational implements Comparable<Rational> {
    private final long num, den;
    /**
     * Create a new Rational object
     * @param a Numerator (Long)
     * @param b Denominator (Long) (Cannot be zero)
     * @throws ArithmeticException If denominator equals zero (Cannot divide by zero)
     */
    public Rational(long a, long b) {
        if (b == 0) { throw new ArithmeticException("Can't divide by 0"); }

        if (b < 0) {
            a = -a;
            b = -b;
        }

        long gcd = gcd(a,b);
        a /= gcd;
        b /= gcd;

        this.num = a;
        this.den = b;
    }
    /**
     * Create a Rational representing a single Long value
     * @param a Value (Long)
     */
    public Rational(long a) {
        this(a,1);
    }
    /**
     * Returns the greatest common divisor of two values
     * @param a First long value (long)
     * @param b Second long value (long)
     * @return The greatest common divisor (long)
     */
    private static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    /**
     * Adds two Rationals together
     * @param guest Rational that is being added
     * @return The sum of the two Rationals
     */
    public Rational add(Rational guest) {
        return new Rational(this.num*guest.den + guest.num*this.den,this.den*guest.den);
    }
    /**
     * The square of the Rational (Power of 2)
     * @return The square as a new Rational
     */
    public Rational square() {
        return this.multiply(this);
    }
    /**
     * Subtract one Rational from another
     * @param guest Rational that is being subtracted
     * @return The difference between the two Rationals
     */
    public Rational subtract(Rational guest) {
        return this.add(guest.negation());
    }
    /**
     * The value of two Rationals multiplied
     * @param guest The Rationals that is being multiplied
     * @return The product of the two Rationals
     */
    public Rational multiply(Rational guest) {
        return new Rational(this.num * guest.num, this.den * guest.den);
    }
    /**
     * Divide two Rationals
     * @param guest Denominator Rational
     * @return The quotient of the two Rationals
     */
    public Rational divide(Rational guest) {
        return this.multiply(guest.reciprocal());
    }
    /**
     * Return the reciprocal of this Rational (a\b -> b\a)
     * @return The reciprocal
     */
    public Rational reciprocal() {
        return new Rational(den,num);
    }
    /**
     * Return the negation of this Rational
     * @return Negative Rational
     */
    public Rational negation() {
        return new Rational(-this.num, this.den);
    }
    /**
     * Returns the Rational as a Double
     * @return The equivalent Double
     */
    public double toDouble() {
        return (double) num/den;
    }
    /**
     * Is this Rational an Integer? (Whole number)
     * @return True or false
     */
    public boolean isInteger() {
        return this.den == 1;
    }
    @Override
    public String toString() {
        if (den != 1) {
            return num+"/"+den;
        }
        else {
            return Long.toString(num);
        }
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Rational) {
            return  this.num == ((Rational) obj).num &&
                    this.den == ((Rational) obj).den;
        }
        else {
            return false;
        }
    }
    @Override
    public int hashCode() {
        return 31 * Long.hashCode(num) + Long.hashCode(den);
    }
    @Override
    public int compareTo(Rational o) {
        return Double.compare(toDouble(), o.toDouble());
    }
    public final static Rational ZERO           = new Rational(0);
    public final static Rational ONE_FOURTH     = new Rational(1,4);
    public final static Rational ONE_THIRD      = new Rational(1,3);
    public final static Rational ONE_HALF       = new Rational(1,2);
    public final static Rational TWO_THIRD      = new Rational(2,3);
    public final static Rational THREE_FOURTH   = new Rational(3,4);
    public final static Rational ONE            = new Rational(1);
    public final static Rational TWO            = new Rational(2);
}
