package com.example.ass2_androidversions;

public class AndroidVersion {
    private int androidLogo;
    private String versionName;
    private String versionNumber;

    public AndroidVersion(int androidLogo, String versionName, String versionNumber) {
        this.androidLogo = androidLogo;
        this.versionName = versionName;
        this.versionNumber = versionNumber;
    }

    public int getImageResId()
    { return androidLogo; }

    public String getCodeName()
    { return versionName; }

    public String getVersion()
    { return versionNumber; }
}