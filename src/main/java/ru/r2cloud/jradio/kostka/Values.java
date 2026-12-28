package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

final class Values {

	static long toLong(String value) throws UncorrectableException {
		try {
			return Long.parseLong(value);
		} catch (NumberFormatException e) {
			throw new UncorrectableException("invalid number: " + value);
		}
	}

	// "integer.fraction" where the fraction is in hundredths
	static double toFixedPoint(String value) throws UncorrectableException {
		int dot = value.indexOf('.');
		if (dot == -1) {
			throw new UncorrectableException("invalid fixed point number: " + value);
		}
		long integer = Math.abs(toLong(value.substring(0, dot)));
		long fraction = toLong(value.substring(dot + 1));
		double result = (integer * 100 + fraction) / 100.0;
		// the sign is taken from the text, so that "-0.50" stays negative
		return value.startsWith("-") ? -result : result;
	}

	private Values() {
		// do nothing
	}
}
