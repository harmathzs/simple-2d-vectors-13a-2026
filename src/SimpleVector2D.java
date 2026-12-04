public class SimpleVector2D implements ISimpleVector2D {
    /**
     * Returns the x-coordinate of the vector.
     *
     * @return the x-coordinate
     */
    @Override
    public double getX() {
        return 0;
    }

    /**
     * Returns the y-coordinate of the vector.
     *
     * @return the y-coordinate
     */
    @Override
    public double getY() {
        return 0;
    }

    /**
     * Sets the x-coordinate of the vector.
     *
     * @param x the new x-coordinate
     */
    @Override
    public void setX(double x) {

    }

    /**
     * Sets the y-coordinate of the vector.
     *
     * @param y the new y-coordinate
     */
    @Override
    public void setY(double y) {

    }

    /**
     * Returns the length (magnitude) of the vector.
     *
     * @return the length of the vector
     */
    @Override
    public double length() {
        return 0;
    }

    /**
     * Adds this vector to another vector and returns the result as a new vector.
     *
     * @param other the other vector
     * @return the sum of the two vectors
     */
    @Override
    public ISimpleVector2D add(ISimpleVector2D other) {
        return null;
    }

    /**
     * Subtracts another vector from this vector and returns the result as a new vector.
     *
     * @param other the other vector
     * @return the difference of the two vectors
     */
    @Override
    public ISimpleVector2D subtract(ISimpleVector2D other) {
        return null;
    }

    /**
     * Multiplies this vector by a scalar and returns the result as a new vector.
     *
     * @param scalar the scalar value
     * @return the scaled vector
     */
    @Override
    public ISimpleVector2D multiply(double scalar) {
        return null;
    }

    /**
     * Divides this vector by a scalar and returns the result as a new vector.
     *
     * @param scalar the scalar value
     * @return the divided vector
     */
    @Override
    public ISimpleVector2D divide(double scalar) {
        return null;
    }

    /**
     * Negates this vector and returns the result as a new vector.
     *
     * @return the negated vector
     */
    @Override
    public ISimpleVector2D negate() {
        return null;
    }

    /**
     * Normalizes this vector (makes it a unit vector) and returns the result as a new vector.
     *
     * @return the normalized vector
     */
    @Override
    public ISimpleVector2D normalize() {
        return null;
    }

    /**
     * Computes the dot product (or scalar product) of this vector and another vector.
     *
     * @param other the other vector
     * @return the dot product
     */
    @Override
    public double dot(ISimpleVector2D other) {
        return 0;
    }

    /**
     * Computes the argument (angle with the positive x-axis) of this vector in radians.
     *
     * @return the argument of the vector
     */
    @Override
    public double arg() {
        return 0;
    }

    /**
     * Computes the angle between this vector and another vector in radians.
     *
     * @param other the other vector
     * @return the angle between the two vectors
     */
    @Override
    public double angleBetween(ISimpleVector2D other) {
        return 0;
    }

    /**
     * Checks if this vector is a unit vector (length of 1).
     *
     * @return true if the vector is unitary, false otherwise
     */
    @Override
    public boolean isUnitary() {
        return false;
    }

    /**
     * Checks if this vector is a zero vector (length of 0).
     *
     * @return true if the vector is zero, false otherwise
     */
    @Override
    public boolean isZero() {
        return false;
    }

    /**
     * Checks if this vector is parallel to another vector.
     *
     * @param other the other vector
     * @return true if the vectors are parallel, false otherwise
     */
    @Override
    public boolean isParallelTo(ISimpleVector2D other) {
        return false;
    }

    /**
     * Checks if this vector is perpendicular to another vector.
     * (when the angle between them is 90°)
     *
     * @param other the other vector
     * @return true if the vectors are perpendicular, false otherwise
     */
    @Override
    public boolean isPerpendicularTo(ISimpleVector2D other) {
        return false;
    }

    /**
     * Creates a clone of this vector.
     *
     * @return a new vector that is a clone of this vector
     */
    @Override
    public ISimpleVector2D clone() {
        return null;
    }

    /**
     * Creates a vector that is perpendicular to this vector.
     *
     * @return a new vector that is perpendicular to this vector
     */
    @Override
    public ISimpleVector2D perpendicular() {
        return null;
    }
}
