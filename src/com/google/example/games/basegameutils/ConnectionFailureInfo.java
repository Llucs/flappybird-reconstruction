package com.google.example.games.basegameutils;

// Represents the reason for a sign-in failure
public class ConnectionFailureInfo {
    public static final int NO_ACTIVITY_RESULT_CODE = -100;
    int mServiceErrorCode = 0;
    int mActivityResultCode = NO_ACTIVITY_RESULT_CODE;

    public int getServiceErrorCode() {
        return mServiceErrorCode;
    }

    public int getActivityResultCode() {
        return mActivityResultCode;
    }

    public ConnectionFailureInfo(int serviceErrorCode, int activityResultCode) {
        mServiceErrorCode = serviceErrorCode;
        mActivityResultCode = activityResultCode;
    }

    public ConnectionFailureInfo(int serviceErrorCode) {
        this(serviceErrorCode, NO_ACTIVITY_RESULT_CODE);
    }

    @Override
    public String toString() {
        return "SignInFailureReason(serviceErrorCode:" +
                GameHelper.errorCodeToString(mServiceErrorCode) +
                ((mActivityResultCode == NO_ACTIVITY_RESULT_CODE) ? ")" :
                        (",activityResultCode:" +
                                GameHelper.activityResponseCodeToString(mActivityResultCode) + ")"));
    }
}
