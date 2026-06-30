package app.revanced.extension.tiktok.spoof.sim;

import app.revanced.extension.shared.Logger;
import app.revanced.extension.shared.Utils;
import app.revanced.extension.tiktok.settings.Settings;

@SuppressWarnings("unused")
public class SpoofSimPatch {
    private static final String EARLY_COUNTRY_ISO = "nl";
    private static final String EARLY_MCC_MNC = "20404";
    private static final String EARLY_OPERATOR_NAME = "Vodafone NL";

    /**
     * TikTok can request SIM information extremely early, before the
     * ReVanced extension receives an Android Context.
     *
     * In that situation the original patch returns the real SIM data.
     * This diagnostic version returns Dutch values instead.
     */
    private static boolean isContextNotSet() {
        return Utils.getContext() == null;
    }

    public static String getCountryIso(String value) {
        if (isContextNotSet()) {
            Logger.printDebug(() ->
                    "Early spoof countryIso from: " + value + " to: " + EARLY_COUNTRY_ISO
            );
            return EARLY_COUNTRY_ISO;
        }

        if (Settings.SIM_SPOOF.get()) {
            String iso = Settings.SIM_SPOOF_ISO.get();
            Logger.printDebug(() -> "Spoofing countryIso from: " + value + " to: " + iso);
            return iso;
        }

        return value;
    }

    public static String getOperator(String value) {
        if (isContextNotSet()) {
            Logger.printDebug(() ->
                    "Early spoof MCC-MNC from: " + value + " to: " + EARLY_MCC_MNC
            );
            return EARLY_MCC_MNC;
        }

        if (Settings.SIM_SPOOF.get()) {
            String mccMnc = Settings.SIMSPOOF_MCCMNC.get();
            Logger.printDebug(() -> "Spoofing SIM MCC-MNC from: " + value + " to: " + mccMnc);
            return mccMnc;
        }

        return value;
    }

    public static String getOperatorName(String value) {
        if (isContextNotSet()) {
            Logger.printDebug(() ->
                    "Early spoof operatorName from: " + value + " to: " + EARLY_OPERATOR_NAME
            );
            return EARLY_OPERATOR_NAME;
        }

        if (Settings.SIM_SPOOF.get()) {
            String operator = Settings.SIMSPOOF_OP_NAME.get();
            Logger.printDebug(() ->
                    "Spoofing SIM operatorName from: " + value + " to: " + operator
            );
            return operator;
        }

        return value;
    }
}