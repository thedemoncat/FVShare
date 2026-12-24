package com.google.android.vending.licensing;

import android.text.TextUtils;
import com.google.android.vending.licensing.util.Base64;
import com.google.android.vending.licensing.util.Base64DecoderException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes31.dex */
class LicenseValidator {
    private static final int ERROR_CONTACTING_SERVER = 257;
    private static final int ERROR_INVALID_PACKAGE_NAME = 258;
    private static final int ERROR_NON_MATCHING_UID = 259;
    private static final int ERROR_NOT_MARKET_MANAGED = 3;
    private static final int ERROR_OVER_QUOTA = 5;
    private static final int ERROR_SERVER_FAILURE = 4;
    private static final int LICENSED = 0;
    private static final int LICENSED_OLD_KEY = 2;
    private static final Logger LOG = LoggerFactory.getLogger("LicenseValidator");
    private static final int NOT_LICENSED = 1;
    private static final String SIGNATURE_ALGORITHM = "SHA1withRSA";
    private final LicenseCheckerCallback mCallback;
    private final DeviceLimiter mDeviceLimiter;
    private final int mNonce;
    private final String mPackageName;
    private final Policy mPolicy;
    private final String mVersionCode;

    LicenseValidator(Policy policy, DeviceLimiter deviceLimiter, LicenseCheckerCallback callback, int nonce, String packageName, String versionCode) {
        this.mPolicy = policy;
        this.mDeviceLimiter = deviceLimiter;
        this.mCallback = callback;
        this.mNonce = nonce;
        this.mPackageName = packageName;
        this.mVersionCode = versionCode;
    }

    public LicenseCheckerCallback getCallback() {
        return this.mCallback;
    }

    public int getNonce() {
        return this.mNonce;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00dc A[PHI: r0 r4
  0x00dc: PHI (r0v2 'data' com.google.android.vending.licensing.ResponseData) = 
  (r0v1 'data' com.google.android.vending.licensing.ResponseData)
  (r0v0 'data' com.google.android.vending.licensing.ResponseData)
 binds: [B:40:0x00cd, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r4v2 'userId' java.lang.String) = (r4v1 'userId' java.lang.String), (r4v0 'userId' java.lang.String) binds: [B:40:0x00cd, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    public void verify(PublicKey publicKey, int responseCode, String signedData, String signature) {
        String userId = null;
        ResponseData data = null;
        if (responseCode == 0 || responseCode == 1 || responseCode == 2) {
            try {
                if (TextUtils.isEmpty(signedData)) {
                    LOG.error("Signature verification failed: signedData is empty");
                    handleInvalidResponse();
                } else {
                    Signature sig = Signature.getInstance("SHA1withRSA");
                    sig.initVerify(publicKey);
                    sig.update(signedData.getBytes());
                    if (!sig.verify(Base64.decode(signature))) {
                        LOG.error("Signature verification failed.");
                        handleInvalidResponse();
                    } else {
                        try {
                            data = ResponseData.parse(signedData);
                            if (data.responseCode != responseCode) {
                                LOG.error("Response codes don't match.");
                                handleInvalidResponse();
                            } else if (data.nonce != this.mNonce) {
                                LOG.error("Nonce doesn't match.");
                                handleInvalidResponse();
                            } else if (!data.packageName.equals(this.mPackageName)) {
                                LOG.error("Package name doesn't match.");
                                handleInvalidResponse();
                            } else if (!data.versionCode.equals(this.mVersionCode)) {
                                LOG.error("Version codes don't match.");
                                handleInvalidResponse();
                            } else {
                                userId = data.userId;
                                if (TextUtils.isEmpty(userId)) {
                                    LOG.error("User identifier is empty.");
                                    handleInvalidResponse();
                                } else {
                                    switch (responseCode) {
                                        case 0:
                                        case 2:
                                            int limiterResponse = this.mDeviceLimiter.isDeviceAllowed(userId);
                                            handleResponse(limiterResponse, data);
                                            break;
                                        case 1:
                                            handleResponse(561, data);
                                            break;
                                        case 3:
                                            handleApplicationError(3);
                                            break;
                                        case 4:
                                            LOG.warn("An error has occurred on the licensing server.");
                                            handleResponse(291, data);
                                            break;
                                        case 5:
                                            LOG.warn("Licensing server is refusing to talk to this device, over quota.");
                                            handleResponse(291, data);
                                            break;
                                        case 257:
                                            LOG.warn("Error contacting licensing server.");
                                            handleResponse(291, data);
                                            break;
                                        case 258:
                                            handleApplicationError(1);
                                            break;
                                        case 259:
                                            handleApplicationError(2);
                                            break;
                                        default:
                                            LOG.error("Unknown response code for license check.");
                                            handleInvalidResponse();
                                            break;
                                    }
                                }
                            }
                        } catch (IllegalArgumentException e) {
                            LOG.error("Could not parse response.", (Throwable) e);
                            handleInvalidResponse();
                        }
                    }
                }
            } catch (Base64DecoderException e2) {
                LOG.error("Could not Base64-decode signature.", (Throwable) e2);
                handleInvalidResponse();
            } catch (InvalidKeyException e3) {
                handleApplicationError(5);
            } catch (NoSuchAlgorithmException e4) {
                throw new RuntimeException(e4);
            } catch (SignatureException e5) {
                throw new RuntimeException(e5);
            }
        } else {
            switch (responseCode) {
                case 0:
                case 2:
                    int limiterResponse2 = this.mDeviceLimiter.isDeviceAllowed(userId);
                    handleResponse(limiterResponse2, data);
                    break;
                case 1:
                    handleResponse(561, data);
                    break;
                case 3:
                    handleApplicationError(3);
                    break;
                case 4:
                    LOG.warn("An error has occurred on the licensing server.");
                    handleResponse(291, data);
                    break;
                case 5:
                    LOG.warn("Licensing server is refusing to talk to this device, over quota.");
                    handleResponse(291, data);
                    break;
                case 257:
                    LOG.warn("Error contacting licensing server.");
                    handleResponse(291, data);
                    break;
                case 258:
                    handleApplicationError(1);
                    break;
                case 259:
                    handleApplicationError(2);
                    break;
                default:
                    LOG.error("Unknown response code for license check.");
                    handleInvalidResponse();
                    break;
            }
        }
    }

    private void handleResponse(int response, ResponseData rawData) {
        this.mPolicy.processServerResponse(response, rawData);
        if (this.mPolicy.allowAccess()) {
            this.mCallback.allow(response);
        } else {
            this.mCallback.dontAllow(response);
        }
    }

    private void handleApplicationError(int code) {
        this.mCallback.applicationError(code);
    }

    private void handleInvalidResponse() {
        this.mCallback.dontAllow(561);
    }
}
