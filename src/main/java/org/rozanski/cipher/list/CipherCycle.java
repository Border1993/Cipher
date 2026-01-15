package org.rozanski.cipher.list;

/**
 * Cycle of elements for cipher. Effectively a bidirectional cyclic list.
 */
public interface CipherCycle {

    /**
     * Shifts character by provided amount of characters.
     *
     * @param valueToShift character to shift.
     * @param shiftValue amount of characters to shift. Can be negative.
     * @return shifted character.
     */
    String shift(String valueToShift, int shiftValue);

    /**
     * Creates cipher cycle out of array of elements.
     *
     * @param elements elements of a cipher, in order.
     * @return instance of a CipherCycle.
     */
    static CipherCycle getDefault(String... elements) {
        return new CipherCycleImpl(elements);
    }
}
