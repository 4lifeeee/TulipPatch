package app.revanced.extension.tiktok.spoof.sim;

import app.revanced.extension.shared.Logger;

@SuppressWarnings("unused")
public class SpoofSimPatch {
    private static final String COUNTRY_ISO = "nl";
    private static final String MCC_MNC = "20404";
    private static final String OPERATOR_NAME = "Vodafone NL";

    public static String getCountryIso(String value) {
        Logger.printDebug(() ->
                "Spoofing countryIso from: " + value + " to: " + COUNTRY_ISO
        );

        return COUNTRY_ISO;
    }

    public static String getOperator(String value) {
        Logger.printDebug(() ->
                "Spoofing MCC-MNC from: " + value + " to: " + MCC_MNC
        );

        return MCC_MNC;
    }

    public static String getOperatorName(String value) {
        Logger.printDebug(() ->
                "Spoofing operatorName from: " + value + " to: " + OPERATOR_NAME
        );

        return OPERATOR_NAME;
    }
}