package lab6;

class RegistrationPlateFactory {

	private static String[] registrationPlates = { "LA05 XYZ", // London
			"NG58 JKL", // Nottingham
			"MA13 HYP", // Manchester
			"BX06 TUV", // Birmingham
			"CF67 QRS", // Cardiff
			"YS09 PQR", // Yorkshire
			"WD21 NML", // Exeter area (Western region)
			"KR16 FGH", // Northampton
			"SJ04 UVW", // Glasgow
			"LV22 ABC", // Liverpool
			"WX19 XYZ" // Bristol
	};
	private static int i = 0;

	public static RegistrationPlate getNextRegistrationPlate() {
		if (i >= registrationPlates.length) {
			throw new IllegalStateException("We are unable to create another Vehicle as we have ran out of Registration plates!");
		}
	    RegistrationPlate plate = new RegistrationPlate(registrationPlates[i]);

	    i++;

	    return plate;
	}
}