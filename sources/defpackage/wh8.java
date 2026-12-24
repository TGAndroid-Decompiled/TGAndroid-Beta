package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_acceptAuthorization;
import org.telegram.tlgen.TLMethod_account_deleteSecureValue;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.tlgen.TLMethod_auth_requestPasswordRecovery;
import org.telegram.tlgen.TLMethod_help_getPassportConfig;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wh8 extends e implements f38 {
    public TextView A0;
    public HashMap A1;
    public b7c B0;
    public HashMap B1;
    public b7c C0;
    public final HashMap C1;
    public qva D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public dh8 F1;
    public TextView G0;
    public boolean G1;
    public TL_account.authorizationForm H;
    public TextView H0;
    public final zg8 H1;
    public final TLRPC.TL_secureRequiredType I;
    public TextView I0;
    public String I1;
    public TLRPC.TL_secureRequiredType J;
    public ca4 J0;
    public x28 J1;
    public ArrayList K;
    public s5c K0;
    public ct4 K1;
    public final TLRPC.TL_secureValue L;
    public s5c L0;
    public dh8 L1;
    public final TLRPC.TL_secureValue M;
    public ImageView M0;
    public byte M1;
    public TL_account.Password N;
    public TextView N0;
    public final o6b[] N1;
    public TLRPC.TL_auth_sentCode O;
    public TextView O0;
    public ef O1;
    public t7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public u13 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public u13 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public b7c V;
    public a52 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public n5c Y;
    public final ArrayList Y0;
    public n5c Z;
    public final HashMap Z0;
    public String a;
    public n5c a0;
    public final HashMap a1;
    public final int b;
    public b7c b0;
    public final HashMap b1;
    public long c;
    public EditTextBoldCursor[] c0;
    public HashMap c1;
    public final String d;
    public ViewGroup[] d0;
    public boolean d1;
    public final String e;
    public EditTextBoldCursor[] e0;
    public boolean e1;
    public boolean f;
    public ScrollView f0;
    public long f1;
    public LinearLayout g0;
    public byte[] g1;
    public final String h;
    public LinearLayout h0;
    public String h1;
    public LinearLayout i0;
    public byte[] i1;
    public LinearLayout j0;
    public boolean j1;
    public LinearLayout k0;
    public boolean k1;
    public LinearLayout l0;
    public wh8 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public xr5 n0;
    public tga n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public qva p0;
    public tga p1;
    public qva q0;
    public tga q1;
    public final String r;
    public s5c r0;
    public final HashMap r1;
    public String s;
    public s5c s0;
    public final HashMap s1;
    public s5c t0;
    public final HashMap t1;
    public s5c u0;
    public final HashMap u1;
    public b7c v0;
    public final HashMap v1;
    public String w;
    public int w0;
    public final HashMap w1;
    public String x;
    public final boolean[] x0;
    public final HashMap x1;
    public final int[] y;
    public boolean y0;
    public final HashMap y1;
    public boolean z0;
    public final HashMap z1;

    public wh8(int i, long j, String str, String str2, String str3, String str4, String str5, TL_account.authorizationForm authorizationform, TL_account.Password password) {
        this(i, authorizationform, password, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, (HashMap) null, (HashMap) null);
        int i2;
        String q1;
        String str6;
        String str7;
        String str8;
        String str9;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.h = str;
        this.r = str2;
        this.n = str5;
        if (i == 0 && !authorizationform.errors.isEmpty()) {
            try {
                Collections.sort(authorizationform.errors, new Object());
                int size = authorizationform.errors.size();
                int i3 = 0;
                while (i3 < size) {
                    TLRPC.SecureValueError secureValueError = authorizationform.errors.get(i3);
                    byte[] bArr = null;
                    if (secureValueError instanceof TLRPC.TL_secureValueErrorFrontSide) {
                        TLRPC.TL_secureValueErrorFrontSide tL_secureValueErrorFrontSide = (TLRPC.TL_secureValueErrorFrontSide) secureValueError;
                        q1 = q1(tL_secureValueErrorFrontSide.type);
                        str6 = tL_secureValueErrorFrontSide.text;
                        bArr = tL_secureValueErrorFrontSide.file_hash;
                        str7 = null;
                        str8 = "front";
                    } else if (secureValueError instanceof TLRPC.TL_secureValueErrorReverseSide) {
                        TLRPC.TL_secureValueErrorReverseSide tL_secureValueErrorReverseSide = (TLRPC.TL_secureValueErrorReverseSide) secureValueError;
                        q1 = q1(tL_secureValueErrorReverseSide.type);
                        str6 = tL_secureValueErrorReverseSide.text;
                        bArr = tL_secureValueErrorReverseSide.file_hash;
                        str7 = null;
                        str8 = "reverse";
                    } else if (secureValueError instanceof TLRPC.TL_secureValueErrorSelfie) {
                        TLRPC.TL_secureValueErrorSelfie tL_secureValueErrorSelfie = (TLRPC.TL_secureValueErrorSelfie) secureValueError;
                        q1 = q1(tL_secureValueErrorSelfie.type);
                        str6 = tL_secureValueErrorSelfie.text;
                        bArr = tL_secureValueErrorSelfie.file_hash;
                        str7 = null;
                        str8 = "selfie";
                    } else {
                        if (secureValueError instanceof TLRPC.TL_secureValueErrorTranslationFile) {
                            TLRPC.TL_secureValueErrorTranslationFile tL_secureValueErrorTranslationFile = (TLRPC.TL_secureValueErrorTranslationFile) secureValueError;
                            q1 = q1(tL_secureValueErrorTranslationFile.type);
                            str6 = tL_secureValueErrorTranslationFile.text;
                            bArr = tL_secureValueErrorTranslationFile.file_hash;
                            str7 = null;
                        } else if (secureValueError instanceof TLRPC.TL_secureValueErrorTranslationFiles) {
                            TLRPC.TL_secureValueErrorTranslationFiles tL_secureValueErrorTranslationFiles = (TLRPC.TL_secureValueErrorTranslationFiles) secureValueError;
                            q1 = q1(tL_secureValueErrorTranslationFiles.type);
                            str6 = tL_secureValueErrorTranslationFiles.text;
                            str7 = null;
                        } else {
                            if (secureValueError instanceof TLRPC.TL_secureValueErrorFile) {
                                TLRPC.TL_secureValueErrorFile tL_secureValueErrorFile = (TLRPC.TL_secureValueErrorFile) secureValueError;
                                q1 = q1(tL_secureValueErrorFile.type);
                                str6 = tL_secureValueErrorFile.text;
                                bArr = tL_secureValueErrorFile.file_hash;
                                str7 = null;
                            } else if (secureValueError instanceof TLRPC.TL_secureValueErrorFiles) {
                                TLRPC.TL_secureValueErrorFiles tL_secureValueErrorFiles = (TLRPC.TL_secureValueErrorFiles) secureValueError;
                                q1 = q1(tL_secureValueErrorFiles.type);
                                str6 = tL_secureValueErrorFiles.text;
                                str7 = null;
                            } else if (secureValueError instanceof TLRPC.TL_secureValueError) {
                                TLRPC.TL_secureValueError tL_secureValueError = (TLRPC.TL_secureValueError) secureValueError;
                                q1 = q1(tL_secureValueError.type);
                                str6 = tL_secureValueError.text;
                                bArr = tL_secureValueError.hash;
                                str7 = null;
                                str8 = "error_all";
                            } else {
                                if (secureValueError instanceof TLRPC.TL_secureValueErrorData) {
                                    TLRPC.TL_secureValueErrorData tL_secureValueErrorData = (TLRPC.TL_secureValueErrorData) secureValueError;
                                    int i4 = 0;
                                    while (i4 < authorizationform.values.size()) {
                                        TLRPC.TL_secureData tL_secureData = authorizationform.values.get(i4).data;
                                        if (tL_secureData != null && Arrays.equals(tL_secureData.data_hash, tL_secureValueErrorData.data_hash)) {
                                            q1 = q1(tL_secureValueErrorData.type);
                                            str6 = tL_secureValueErrorData.text;
                                            String str10 = tL_secureValueErrorData.field;
                                            bArr = tL_secureValueErrorData.data_hash;
                                            str7 = str10;
                                            str8 = "data";
                                        } else {
                                            i4++;
                                            size = size;
                                        }
                                    }
                                }
                                i2 = size;
                                i3++;
                                size = i2;
                            }
                            str8 = "files";
                        }
                        str8 = "translation";
                    }
                    HashMap hashMap = (HashMap) this.y1.get(q1);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        i2 = size;
                        this.y1.put(q1, hashMap);
                        this.z1.put(q1, str6);
                    } else {
                        i2 = size;
                    }
                    if (bArr != null) {
                        str9 = Base64.encodeToString(bArr, 2);
                    } else {
                        str9 = "";
                    }
                    switch (str8.hashCode()) {
                        case -1840647503:
                            if (!str8.equals("translation")) {
                                continue;
                            } else if (bArr != null) {
                                hashMap.put("translation" + str9, str6);
                                break;
                            } else {
                                hashMap.put("translation_all", str6);
                                break;
                            }
                        case -906020504:
                            if (str8.equals("selfie")) {
                                hashMap.put("selfie" + str9, str6);
                                break;
                            } else {
                                continue;
                            }
                        case 3076010:
                            if (!str8.equals("data")) {
                                continue;
                            } else if (str7 == null) {
                                break;
                            } else {
                                hashMap.put(str7, str6);
                                break;
                            }
                        case 97434231:
                            if (!str8.equals("files")) {
                                continue;
                            } else if (bArr != null) {
                                hashMap.put("files" + str9, str6);
                                break;
                            } else {
                                hashMap.put("files_all", str6);
                                break;
                            }
                        case 97705513:
                            if (str8.equals("front")) {
                                hashMap.put("front" + str9, str6);
                                break;
                            } else {
                                continue;
                            }
                        case 329856746:
                            if (str8.equals("error_all")) {
                                hashMap.put("error_all", str6);
                                break;
                            } else {
                                continue;
                            }
                        case 1099846370:
                            if (str8.equals("reverse")) {
                                hashMap.put("reverse" + str9, str6);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            continue;
                    }
                    i3++;
                    size = i2;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a1(byte[] bArr, Long l) {
        if (bArr != null && bArr.length == 32) {
            int i = 0;
            for (byte b : bArr) {
                i += b & 255;
            }
            if (i % 255 == 239 && (l == null || Utilities.g(Utilities.o(bArr.length, bArr)) == l.longValue())) {
                return true;
            }
        }
        return false;
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    n9c.l(editTextBoldCursor, 30, l8c.A6, null);
                    if (z) {
                        n9c.l(editTextBoldCursor, 34, l8c.B6, null);
                        n9c.l(editTextBoldCursor, 35, l8c.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            n9c.F(editTextBoldCursor, l8c.e6, l8c.f6, l8c.j7, null);
                            if (editTextBoldCursor.getPaddingLeft() != paddingLeft || editTextBoldCursor.getPaddingTop() != paddingTop || editTextBoldCursor.getPaddingRight() != paddingRight || editTextBoldCursor.getPaddingBottom() != paddingBottom) {
                                editTextBoldCursor.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static String i1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr != null && bArr2 != null && bArr2.length == 32 && bArr3 != null && bArr3.length == 32) {
            byte[] r = Utilities.r(bArr2, bArr3);
            byte[] bArr4 = new byte[32];
            System.arraycopy(r, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(r, 32, bArr5, 0, 16);
            int length = bArr.length;
            byte[] bArr6 = new byte[length];
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
            if (Arrays.equals(Utilities.o(length, bArr6), bArr3)) {
                int i = bArr6[0] & 255;
                return new String(bArr6, i, length - i);
            }
            return null;
        }
        return null;
    }

    public static String o1(tga tgaVar) {
        byte[] bArr;
        if (tgaVar != null) {
            TLRPC.TL_secureFile tL_secureFile = tgaVar.b;
            if (tL_secureFile != null && (bArr = tL_secureFile.file_hash) != null) {
                return Base64.encodeToString(bArr, 2);
            }
            byte[] bArr2 = tgaVar.f;
            if (bArr2 != null) {
                return Base64.encodeToString(bArr2, 2);
            }
            return "";
        }
        return "";
    }

    public static int p1(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2006252145:
                if (str.equals("residence_country_code")) {
                    c = 0;
                    break;
                }
                break;
            case -1537298398:
                if (str.equals("last_name_native")) {
                    c = 1;
                    break;
                }
                break;
            case -1249512767:
                if (str.equals("gender")) {
                    c = 2;
                    break;
                }
                break;
            case -796150911:
                if (str.equals("street_line1")) {
                    c = 3;
                    break;
                }
                break;
            case -796150910:
                if (str.equals("street_line2")) {
                    c = 4;
                    break;
                }
                break;
            case -160985414:
                if (str.equals("first_name")) {
                    c = 5;
                    break;
                }
                break;
            case 3053931:
                if (str.equals("city")) {
                    c = 6;
                    break;
                }
                break;
            case 109757585:
                if (str.equals("state")) {
                    c = 7;
                    break;
                }
                break;
            case 421072629:
                if (str.equals("middle_name")) {
                    c = '\b';
                    break;
                }
                break;
            case 451516732:
                if (str.equals("first_name_native")) {
                    c = '\t';
                    break;
                }
                break;
            case 475919162:
                if (str.equals("expiry_date")) {
                    c = '\n';
                    break;
                }
                break;
            case 506677093:
                if (str.equals("document_no")) {
                    c = 11;
                    break;
                }
                break;
            case 1168724782:
                if (str.equals("birth_date")) {
                    c = '\f';
                    break;
                }
                break;
            case 1181577377:
                if (str.equals("middle_name_native")) {
                    c = '\r';
                    break;
                }
                break;
            case 1481071862:
                if (str.equals("country_code")) {
                    c = 14;
                    break;
                }
                break;
            case 2002465324:
                if (str.equals("post_code")) {
                    c = 15;
                    break;
                }
                break;
            case 2013122196:
                if (str.equals("last_name")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 26;
            case 1:
            case 16:
                return 22;
            case 2:
                return 24;
            case 3:
                return 29;
            case 4:
                return 30;
            case 5:
            case '\t':
                return 20;
            case 6:
                return 32;
            case 7:
                return 33;
            case '\b':
            case '\r':
                return 21;
            case '\n':
                return 28;
            case 11:
                return 27;
            case '\f':
                return 23;
            case 14:
                return 25;
            case 15:
                return 31;
            default:
                return 100;
        }
    }

    public static String q1(TLRPC.SecureValueType secureValueType) {
        if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
            return "personal_details";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
            return "passport";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
            return "internal_passport";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
            return "driver_license";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
            return "identity_card";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
            return "utility_bill";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
            return "address";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
            return "bank_statement";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
            return "rental_agreement";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
            return "temporary_registration";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
            return "passport_registration";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            return "email";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            return "phone";
        }
        return "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % 255;
        if (i3 != 239) {
            int nextInt = Utilities.b.nextInt(32);
            int i4 = (bArr[nextInt] & 255) + (239 - i3);
            if (i4 < 255) {
                i4 += 255;
            }
            bArr[nextInt] = (byte) (i4 % 255);
        }
        return bArr;
    }

    public static String s1(TLRPC.SecureValueType secureValueType) {
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
            return xo6.M0(2131754671, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
            return xo6.M0(2131754676, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
            return xo6.M0(2131754673, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
            return xo6.M0(2131754666, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
            return xo6.M0(2131754677, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
            return xo6.M0(2131754668, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
            return xo6.M0(2131754672, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
            return xo6.M0(2131754670, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
            return xo6.M0(2131754667, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            return xo6.M0(2131754669, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            return xo6.M0(2131754675, null);
        }
        return "";
    }

    public static boolean v1(TLRPC.SecureValueType secureValueType) {
        if (!(secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) && !(secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) && !(secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) && !(secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) && !(secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement)) {
            return false;
        }
        return true;
    }

    public static boolean w1(TLRPC.SecureValueType secureValueType) {
        if (!(secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) && !(secureValueType instanceof TLRPC.TL_secureValueTypePassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
            return false;
        }
        return true;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_requestPasswordRecovery(), new qg8(this, (byte) 0), 10), this.classGuid);
        } else if (getParentActivity() == null) {
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            alertDialog$Builder.g(xo6.M0(2131745628, null), new pg8(this, (byte) 4));
            String M0 = xo6.M0(2131745629, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131745631, null);
            showDialog(efVar);
        }
    }

    public final void B1() {
        usc uscVar = new usc(this.currentAccount, 0, this.N);
        uscVar.b0 = true;
        presentFragment(uscVar);
    }

    public final void C1(TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery) {
        TL_account.Password password = this.N;
        password.email_unconfirmed_pattern = tL_auth_passwordRecovery.email_pattern;
        presentFragment(new usc(this.currentAccount, 4, password));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.SecureRequiredType secureRequiredType = this.H.required_types.get(i3);
            if (secureRequiredType instanceof TLRPC.TL_secureRequiredType) {
                tL_secureRequiredType = (TLRPC.TL_secureRequiredType) secureRequiredType;
            } else {
                if (secureRequiredType instanceof TLRPC.TL_secureRequiredTypeOneOf) {
                    TLRPC.TL_secureRequiredTypeOneOf tL_secureRequiredTypeOneOf = (TLRPC.TL_secureRequiredTypeOneOf) secureRequiredType;
                    if (tL_secureRequiredTypeOneOf.types.isEmpty()) {
                        continue;
                    } else {
                        TLRPC.SecureRequiredType secureRequiredType2 = tL_secureRequiredTypeOneOf.types.get(0);
                        if (secureRequiredType2 instanceof TLRPC.TL_secureRequiredType) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) secureRequiredType2;
                            int size2 = tL_secureRequiredTypeOneOf.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    TLRPC.SecureRequiredType secureRequiredType3 = tL_secureRequiredTypeOneOf.types.get(i4);
                                    if (secureRequiredType3 instanceof TLRPC.TL_secureRequiredType) {
                                        TLRPC.TL_secureRequiredType tL_secureRequiredType5 = (TLRPC.TL_secureRequiredType) secureRequiredType3;
                                        if (t1(tL_secureRequiredType5, true) != null) {
                                            tL_secureRequiredType = tL_secureRequiredType5;
                                            break;
                                        }
                                    }
                                    i4++;
                                } else {
                                    tL_secureRequiredType = tL_secureRequiredType4;
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    continue;
                }
            }
            TLRPC.TL_secureValue t1 = t1(tL_secureRequiredType, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                vh8 vh8Var = (vh8) hashMap2.get(tL_secureRequiredType);
                if (vh8Var == null && (tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    vh8Var = (vh8) hashMap2.get(tL_secureRequiredType2);
                }
                cn.D3(vh8Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(tL_secureRequiredType.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                vh8 vh8Var2 = (vh8) hashMap2.get(tL_secureRequiredType);
                if (vh8Var2 == null && (tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    vh8Var2 = (vh8) hashMap2.get(tL_secureRequiredType3);
                }
                cn.D3(vh8Var2);
                return;
            }
            boolean z = tL_secureRequiredType.selfie_required;
            boolean z2 = tL_secureRequiredType.translation_required;
            ?? obj = new Object();
            obj.a = t1;
            obj.b = z;
            obj.c = z2;
            arrayList2.add(obj);
        }
        Y1(false, true);
        TLMethod_account_acceptAuthorization tLMethod_account_acceptAuthorization = new TLMethod_account_acceptAuthorization();
        tLMethod_account_acceptAuthorization.bot_id = this.c;
        tLMethod_account_acceptAuthorization.scope = this.h;
        String str = this.r;
        tLMethod_account_acceptAuthorization.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            ah8 ah8Var = (ah8) arrayList2.get(i5);
            TLRPC.TL_secureValue tL_secureValue = ah8Var.a;
            JSONObject jSONObject2 = new JSONObject();
            TLRPC.SecurePlainData securePlainData = tL_secureValue.plain_data;
            if (securePlainData != null) {
                if (securePlainData instanceof TLRPC.TL_securePlainEmail) {
                    TLRPC.TL_securePlainEmail tL_securePlainEmail = (TLRPC.TL_securePlainEmail) securePlainData;
                } else if (securePlainData instanceof TLRPC.TL_securePlainPhone) {
                    TLRPC.TL_securePlainPhone tL_securePlainPhone = (TLRPC.TL_securePlainPhone) securePlainData;
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    TLRPC.TL_secureData tL_secureData = tL_secureValue.data;
                    if (tL_secureData != null) {
                        byte[] j1 = j1(tL_secureData.secret, tL_secureData.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(tL_secureValue.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (!tL_secureValue.files.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = tL_secureValue.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) tL_secureValue.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(tL_secureFile.secret, tL_secureFile.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(tL_secureFile.file_hash, 2));
                                    jSONObject4.put("secret", Base64.encodeToString(j12, 2));
                                    jSONArray.put(jSONObject4);
                                    i6++;
                                    size4 = i7;
                                    size3 = i;
                                    i5 = i2;
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        i = size3;
                        i2 = i5;
                        jSONObject3.put("files", jSONArray);
                    } else {
                        i = size3;
                        i2 = i5;
                    }
                    TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                    if (secureFile instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile;
                        byte[] j13 = j1(tL_secureFile2.secret, tL_secureFile2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(tL_secureFile2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile2;
                        byte[] j14 = j1(tL_secureFile3.secret, tL_secureFile3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(tL_secureFile3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (ah8Var.b) {
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile3;
                            byte[] j15 = j1(tL_secureFile4.secret, tL_secureFile4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(tL_secureFile4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (ah8Var.c && !tL_secureValue.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = tL_secureValue.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) tL_secureValue.translation.get(i8);
                            byte[] j16 = j1(tL_secureFile5.secret, tL_secureFile5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(tL_secureFile5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(tL_secureValue.type), jSONObject3);
                } catch (Exception unused4) {
                }
                TLRPC.TL_secureValueHash tL_secureValueHash = new TLRPC.TL_secureValueHash();
                tL_secureValueHash.type = tL_secureValue.type;
                tL_secureValueHash.hash = tL_secureValue.hash;
                tLMethod_account_acceptAuthorization.value_hashes.add(tL_secureValueHash);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            TLRPC.TL_secureValueHash tL_secureValueHash2 = new TLRPC.TL_secureValueHash();
            tL_secureValueHash2.type = tL_secureValue.type;
            tL_secureValueHash2.hash = tL_secureValue.hash;
            tLMethod_account_acceptAuthorization.value_hashes.add(tL_secureValueHash2);
            i5 = i2 + 1;
            arrayList2 = arrayList;
            size3 = i;
        }
        JSONObject jSONObject9 = new JSONObject();
        try {
            jSONObject9.put("secure_data", jSONObject);
        } catch (Exception unused5) {
        }
        Object obj2 = this.d;
        if (obj2 != null) {
            try {
                jSONObject9.put("payload", obj2);
            } catch (Exception unused6) {
            }
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            try {
                jSONObject9.put("nonce", obj3);
            } catch (Exception unused7) {
            }
        }
        rq2 l1 = l1(cn.k1(jSONObject9.toString()));
        TLRPC.TL_secureCredentialsEncrypted tL_secureCredentialsEncrypted = new TLRPC.TL_secureCredentialsEncrypted();
        tLMethod_account_acceptAuthorization.credentials = tL_secureCredentialsEncrypted;
        tL_secureCredentialsEncrypted.hash = (byte[]) l1.e;
        tL_secureCredentialsEncrypted.data = (byte[]) l1.d;
        try {
            String replace = str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "");
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(replace, 0))));
            tLMethod_account_acceptAuthorization.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            tk4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_acceptAuthorization, new qg8(this, b)), this.classGuid);
    }

    public final void E1(java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.E1(java.lang.String, boolean):void");
    }

    public final void F1(tga tgaVar, int i) {
        String str = tgaVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            tga tgaVar2 = this.n1;
            if (tgaVar2 != null) {
                uh8 uh8Var = (uh8) hashMap.remove(tgaVar2);
                if (uh8Var != null) {
                    this.k0.removeView(uh8Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            tga tgaVar3 = this.p1;
            if (tgaVar3 != null) {
                uh8 uh8Var2 = (uh8) hashMap.remove(tgaVar3);
                if (uh8Var2 != null) {
                    this.i0.removeView(uh8Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            tga tgaVar4 = this.q1;
            if (tgaVar4 != null) {
                uh8 uh8Var3 = (uh8) hashMap.remove(tgaVar4);
                if (uh8Var3 != null) {
                    this.j0.removeView(uh8Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, tgaVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        ok4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(tgaVar, i);
        e2(i);
    }

    public final void G1(TLRPC.TL_error tL_error, String str, dh8 dh8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        if (tL_error == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", str);
            wh8 wh8Var = new wh8(7, this.H, this.N, this.I, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
            wh8Var.currentAccount = this.currentAccount;
            wh8Var.i1 = this.i1;
            wh8Var.g1 = this.g1;
            wh8Var.F1 = dh8Var;
            wh8Var.O = (TLRPC.TL_auth_sentCode) tLObject;
            presentFragment(wh8Var, true);
            return;
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_account_sendVerifyPhoneCode, str);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new qg8(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        ef efVar = this.O1;
        if (efVar == null) {
            return;
        }
        try {
            efVar.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.O1 == null) {
            ef efVar = new ef(3, null, getParentActivity());
            this.O1 = efVar;
            efVar.m0 = false;
            efVar.show();
        }
    }

    public final void K1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        cn.D3(view);
        T1(view);
    }

    public final void L1(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        if (z) {
            this.c0[0].setText("");
        }
        cn.D3(this.c0[0]);
    }

    public final void M1(boolean z) {
        String obj;
        if (z) {
            obj = null;
        } else {
            obj = this.c0[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                L1(false);
                return;
            }
            Y1(true, true);
        }
        Utilities.e.b(new f57(this, z, obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (u1(TLRPC.TL_secureValueTypePhone.class)) {
            arrayList.add(xo6.M0(2131754669, null));
            arrayList2.add(TLRPC.TL_secureValueTypePhone.class);
        }
        if (u1(TLRPC.TL_secureValueTypeEmail.class)) {
            arrayList.add(xo6.M0(2131754675, null));
            arrayList2.add(TLRPC.TL_secureValueTypeEmail.class);
        }
        if (u1(TLRPC.TL_secureValueTypePersonalDetails.class)) {
            arrayList.add(xo6.M0(2131754674, null));
            arrayList2.add(TLRPC.TL_secureValueTypePersonalDetails.class);
        }
        if (u1(TLRPC.TL_secureValueTypePassport.class)) {
            arrayList.add(xo6.M0(2131754671, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassport.class);
        }
        if (u1(TLRPC.TL_secureValueTypeInternalPassport.class)) {
            arrayList.add(xo6.M0(2131754672, null));
            arrayList2.add(TLRPC.TL_secureValueTypeInternalPassport.class);
        }
        if (u1(TLRPC.TL_secureValueTypePassportRegistration.class)) {
            arrayList.add(xo6.M0(2131754670, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassportRegistration.class);
        }
        if (u1(TLRPC.TL_secureValueTypeTemporaryRegistration.class)) {
            arrayList.add(xo6.M0(2131754667, null));
            arrayList2.add(TLRPC.TL_secureValueTypeTemporaryRegistration.class);
        }
        if (u1(TLRPC.TL_secureValueTypeIdentityCard.class)) {
            arrayList.add(xo6.M0(2131754673, null));
            arrayList2.add(TLRPC.TL_secureValueTypeIdentityCard.class);
        }
        if (u1(TLRPC.TL_secureValueTypeDriverLicense.class)) {
            arrayList.add(xo6.M0(2131754676, null));
            arrayList2.add(TLRPC.TL_secureValueTypeDriverLicense.class);
        }
        if (u1(TLRPC.TL_secureValueTypeAddress.class)) {
            arrayList.add(xo6.M0(2131754678, null));
            arrayList2.add(TLRPC.TL_secureValueTypeAddress.class);
        }
        if (u1(TLRPC.TL_secureValueTypeUtilityBill.class)) {
            arrayList.add(xo6.M0(2131754666, null));
            arrayList2.add(TLRPC.TL_secureValueTypeUtilityBill.class);
        }
        if (u1(TLRPC.TL_secureValueTypeBankStatement.class)) {
            arrayList.add(xo6.M0(2131754677, null));
            arrayList2.add(TLRPC.TL_secureValueTypeBankStatement.class);
        }
        if (u1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            arrayList.add(xo6.M0(2131754668, null));
            arrayList2.add(TLRPC.TL_secureValueTypeRentalAgreement.class);
        }
        if (getParentActivity() != null && !arrayList.isEmpty()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131747058, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new jj((Object) this, arrayList2, (byte) 7));
            showDialog(efVar);
        }
    }

    public final void O1() {
        boolean z;
        int size;
        if (getParentActivity() == null) {
            return;
        }
        byte b = this.W0;
        ArrayList arrayList = this.m1;
        int i = 1;
        if (b == 0 && arrayList.size() >= 20) {
            X1(xo6.M0(2131689472, null), xo6.a0("PassportUploadMaxReached", null, 2131747013, xo6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        a52 a52Var = this.V0;
        byte b2 = this.W0;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        a52Var.b3 = z;
        if (b2 == 0) {
            size = arrayList.size();
        } else {
            if (b2 == 4) {
                size = this.o1.size();
            }
            a52Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.u0();
            showDialog(this.V0);
        }
        i = 20 - size;
        a52Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.u0();
        showDialog(this.V0);
    }

    public final void P1(TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, boolean z) {
        int i;
        TLRPC.SecureValueType secureValueType;
        int i2;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType.type;
        if (tL_secureRequiredType2 != null) {
            secureValueType = tL_secureRequiredType2.type;
        } else {
            secureValueType = null;
        }
        if (secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails) {
            i2 = 1;
        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
            i2 = 2;
        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePhone) {
            i2 = 3;
        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeEmail) {
            i2 = 4;
        } else {
            i2 = -1;
        }
        if (i2 != -1) {
            HashMap hashMap4 = this.y1;
            if (!z) {
                hashMap = (HashMap) hashMap4.get(q1(secureValueType2));
            } else {
                hashMap = null;
            }
            HashMap hashMap5 = (HashMap) hashMap4.get(q1(secureValueType));
            TLRPC.TL_secureValue t1 = t1(tL_secureRequiredType, false);
            TLRPC.TL_secureValue t12 = t1(tL_secureRequiredType2, false);
            HashMap hashMap6 = hashMap;
            TL_account.authorizationForm authorizationform = this.H;
            int i3 = i2;
            TL_account.Password password = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(tL_secureRequiredType);
            if (tL_secureRequiredType2 != null) {
                hashMap2 = hashMap5;
                hashMap3 = (HashMap) hashMap7.get(tL_secureRequiredType2);
            } else {
                hashMap2 = hashMap5;
                hashMap3 = null;
            }
            wh8 wh8Var = new wh8(i3, authorizationform, password, tL_secureRequiredType, t1, tL_secureRequiredType2, t12, hashMap8, hashMap3);
            wh8Var.F1 = new dh8(this, secureValueType2, z, i);
            wh8Var.currentAccount = this.currentAccount;
            wh8Var.i1 = this.i1;
            wh8Var.g1 = this.g1;
            wh8Var.c = this.c;
            wh8Var.A1 = hashMap6;
            wh8Var.z0 = z;
            wh8Var.B1 = hashMap2;
            wh8Var.K = arrayList;
            if (i3 == 4) {
                wh8Var.h1 = this.h1;
            }
            presentFragment(wh8Var);
        }
    }

    public final void Q0(final tga tgaVar, final int i) {
        String M0;
        String str;
        String v;
        if (i == 1) {
            this.n1 = tgaVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(tgaVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = tgaVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = tgaVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(tgaVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final uh8 uh8Var = new uh8(this, getParentActivity());
        uh8Var.setTag(tgaVar);
        l4a L0 = l8c.L0(true);
        j9c M = n9c.M(l8c.X5);
        j9c M2 = n9c.M(l8c.c6);
        uh8Var.setBackground(L0);
        n9c.j(uh8Var, L0, M, M2, null);
        this.r1.put(tgaVar, uh8Var);
        String o1 = o1(tgaVar);
        if (i == 1) {
            M0 = xo6.M0(2131747025, null);
            this.k0.addView(uh8Var, mgf.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = xo6.M0(2131753901, null);
            this.l0.addView(uh8Var, mgf.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            TLRPC.SecureValueType secureValueType = this.J.type;
            if (!(secureValueType instanceof TLRPC.TL_secureValueTypePassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                M0 = xo6.M0(2131747130, null);
            } else {
                M0 = xo6.M0(2131747072, null);
            }
            this.i0.addView(uh8Var, mgf.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = xo6.M0(2131747034, null);
            this.j0.addView(uh8Var, mgf.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = xo6.M0(2131753901, null);
            this.h0.addView(uh8Var, mgf.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = uh8Var.b;
        if (hashMap != null && (v = (String) hashMap.get(str)) != null) {
            n9c.X(textView, l8c.j7, null);
            this.C1.put(str, "");
        } else {
            v = xo6.v(tgaVar.b.date);
        }
        uh8Var.a.setText(M0);
        textView.setText(v);
        yg0 yg0Var = uh8Var.c;
        yg0Var.getClass();
        ?? obj = new Object();
        obj.h = tgaVar;
        yg0Var.l(obj, "48_48", null, null, null, null, 0, null);
        uh8Var.f = tgaVar;
        uh8Var.a(false);
        uh8Var.setOnClickListener(new lb(this, i, (byte) 4));
        final String str2 = str;
        uh8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                final wh8 wh8Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh8Var.getParentActivity());
                final byte b = i;
                ef efVar = alertDialog$Builder.a;
                if (b == 1) {
                    efVar.X = xo6.M0(2131747144, null);
                } else {
                    efVar.X = xo6.M0(2131747146, null);
                }
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                efVar.V = xo6.M0(2131689472, null);
                String M02 = xo6.M0(2131747393, null);
                final uh8 uh8Var2 = uh8Var;
                final tga tgaVar2 = tgaVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new we() {
                    @Override
                    public final void y(ef efVar2, int i2) {
                        wh8Var.x1(tgaVar2, b, uh8Var2, str3);
                    }
                });
                wh8Var.showDialog(efVar);
                return true;
            }
        });
    }

    public final void Q1(int i) {
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = cn.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.U0 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void R0(TLRPC.TL_secureFile tL_secureFile, int i) {
        byte[] bArr = tL_secureFile.secret;
        byte[] bArr2 = tL_secureFile.file_hash;
        byte[] r = Utilities.r(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(r, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(r, 32, bArr4, 0, 16);
        Q0(new tga(new uga(bArr3, bArr4), tL_secureFile, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && (this.I.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i < editTextBoldCursorArr.length) {
                    if (i != 5 && i != 8 && i != 4 && i != 6 && editTextBoldCursorArr[i].length() > 0) {
                        z = false;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            z2 = z;
        }
        Utilities.e.b(new n57(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                R0((TLRPC.TL_secureFile) secureFile, 0);
            }
        }
    }

    public final void S1(TLRPC.TL_secureRequiredType tL_secureRequiredType) {
        if (tL_secureRequiredType != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (tL_secureRequiredType.type.getClass() == this.H.values.get(i).type.getClass()) {
                    this.H.values.remove(i);
                    return;
                }
            }
        }
    }

    public final defpackage.vh8 T0(android.content.Context r28, org.telegram.tgnet.TLRPC.TL_secureRequiredType r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.T0(android.content.Context, org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.util.ArrayList, boolean, boolean):vh8");
    }

    public final void T1(View view) {
        while (view != null) {
            if (this.g0.indexOfChild(view) < 0) {
                view = (View) view.getParent();
            } else {
                this.f0.smoothScrollTo(0, view.getTop() - ((this.f0.getMeasuredHeight() - view.getMeasuredHeight()) / 2));
                return;
            }
        }
    }

    public final void U0(ArrayList arrayList) {
        this.o1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                R0((TLRPC.TL_secureFile) secureFile, 4);
            }
        }
    }

    public final void U1(HashMap hashMap, EditTextBoldCursor editTextBoldCursor, String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -2006252145:
                    if (str.equals("residence_country_code")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249512767:
                    if (str.equals("gender")) {
                        c = 1;
                        break;
                    }
                    break;
                case 475919162:
                    if (str.equals("expiry_date")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1481071862:
                    if (str.equals("country_code")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.w = str2;
                    CharSequence charSequence3 = (String) this.c1.get(str2);
                    if (charSequence3 != null) {
                        editTextBoldCursor.setText(charSequence3);
                        break;
                    }
                    break;
                case 1:
                    if ("male".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(xo6.M0(2131747070, null));
                        break;
                    } else if ("female".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(xo6.M0(2131747131, null));
                        break;
                    }
                    break;
                case 2:
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.z(split[2]).intValue();
                            iArr[1] = Utilities.z(split[1]).intValue();
                            iArr[2] = Utilities.z(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(xo6.M0(2131747056, null));
                    break;
                case 3:
                    this.s = str2;
                    CharSequence charSequence4 = (String) this.c1.get(str2);
                    if (charSequence4 != null) {
                        editTextBoldCursor.setText(charSequence4);
                        break;
                    }
                    break;
                default:
                    editTextBoldCursor.setText(str2);
                    break;
            }
        }
        HashMap hashMap2 = this.A1;
        HashMap hashMap3 = this.C1;
        if (hashMap2 != null && (charSequence2 = (String) hashMap2.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence2);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
            return;
        }
        HashMap hashMap4 = this.B1;
        if (hashMap4 != null && (charSequence = (String) hashMap4.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
        }
    }

    public final void V0(boolean z) {
        int i;
        if (!this.k1) {
            String str = this.n;
            boolean isEmpty = TextUtils.isEmpty(str);
            int i2 = this.b;
            if (!isEmpty) {
                if (z) {
                    Activity parentActivity = getParentActivity();
                    m31.r(parentActivity, Uri.parse(str + "&tg_passport=success"), true, true);
                } else if (!this.j1 && (i2 == 5 || i2 == 0)) {
                    Activity parentActivity2 = getParentActivity();
                    m31.r(parentActivity2, Uri.parse(str + "&tg_passport=cancel"), true, true);
                }
                this.k1 = true;
            } else if (this.G1) {
                if (z || (!this.j1 && (i2 == 5 || i2 == 0))) {
                    Activity parentActivity3 = getParentActivity();
                    if (z) {
                        i = -1;
                    } else {
                        i = 0;
                    }
                    parentActivity3.setResult(i);
                }
                this.k1 = true;
            }
        }
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        o6b[] o6bVarArr = this.N1;
        o6b o6bVar = o6bVarArr[b];
        o6b o6bVar2 = o6bVarArr[i];
        this.M1 = i;
        o6bVar2.m(bundle, false);
        o6bVar2.j();
        if (z) {
            Point point = cn.q;
            o6bVar2.setTranslationX(point.x);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(o6bVar, "translationX", -point.x), ObjectAnimator.ofFloat(o6bVar2, "translationX", 0.0f));
            animatorSet.addListener(new fh8((Object) o6bVar2, (View) o6bVar, (byte) 0));
            animatorSet.start();
            return;
        }
        o6bVar2.setTranslationX(0.0f);
        o6bVar2.setVisibility(0);
        if (o6bVar != o6bVar2) {
            o6bVar.setVisibility(8);
        }
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str != null && !str.equals(n1())) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(xo6.M0(2131747142, null), new pg8(this, (byte) 1));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                String M0 = xo6.M0(2131751328, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131747141, null);
                showDialog(efVar);
            }
            return true;
        }
        return false;
    }

    public final void W1(org.telegram.tgnet.TLRPC.TL_secureRequiredType r31, java.lang.String r32, java.lang.String r33, org.telegram.tgnet.TLRPC.TL_secureRequiredType r34, java.lang.String r35, boolean r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.W1(org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.lang.String, boolean, int):void");
    }

    public final void X0(EditTextBoldCursor editTextBoldCursor, String str, Editable editable, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        HashMap hashMap = this.C1;
        if (hashMap != null && (str3 = (String) hashMap.get(str)) != null) {
            if (TextUtils.equals(str3, editable)) {
                HashMap hashMap2 = this.A1;
                if (hashMap2 != null && (str5 = (String) hashMap2.get(str)) != null) {
                    editTextBoldCursor.setErrorText(str5);
                } else {
                    HashMap hashMap3 = this.B1;
                    if (hashMap3 != null && (str4 = (String) hashMap3.get(str)) != null) {
                        editTextBoldCursor.setErrorText(str4);
                    }
                }
            } else {
                editTextBoldCursor.setErrorText(null);
            }
        } else {
            editTextBoldCursor.setErrorText(null);
        }
        if (z) {
            str2 = "error_document_all";
        } else {
            str2 = "error_all";
        }
        if (hashMap != null && hashMap.containsKey(str2)) {
            hashMap.remove(str2);
            b1(false);
        }
    }

    public final void X1(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        showDialog(efVar);
    }

    public final boolean Y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.Y0():boolean");
    }

    public final void Y1(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z && this.P != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.R.setVisibility(0);
                this.P.setEnabled(false);
                AnimatorSet animatorSet2 = this.Q;
                View contentView = this.P.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, property, 0.1f);
                View contentView2 = this.P.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, property2, 0.1f);
                View contentView3 = this.P.getContentView();
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, property3, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f), ObjectAnimator.ofFloat(this.R, property2, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                u13 u13Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(u13Var, property4, 0.1f);
                u13 u13Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(u13Var2, property5, 0.1f);
                u13 u13Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(u13Var3, property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property6, 1.0f));
            }
            this.Q.addListener(new eh8(this, z2, (byte) 0));
            this.Q.setDuration(150L);
            this.Q.start();
        } else if (this.S != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.T.setVisibility(0);
                this.U.setEnabled(false);
                AnimatorSet animatorSet4 = this.Q;
                TextView textView = this.S;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, property7, 0.1f);
                TextView textView2 = this.S;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, property8, 0.1f);
                TextView textView3 = this.S;
                Property property9 = View.ALPHA;
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, property9, 0.0f), ObjectAnimator.ofFloat(this.T, property7, 1.0f), ObjectAnimator.ofFloat(this.T, property8, 1.0f), ObjectAnimator.ofFloat(this.T, property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                u13 u13Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(u13Var4, property10, 0.1f);
                u13 u13Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(u13Var5, property11, 0.1f);
                u13 u13Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(u13Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.S, property10, 1.0f), ObjectAnimator.ofFloat(this.S, property11, 1.0f), ObjectAnimator.ofFloat(this.S, property12, 1.0f));
            }
            this.Q.addListener(new eh8(this, z2, (byte) 1));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        String str;
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str2 = (String) this.c1.get(this.w);
            String str3 = (String) yxa.n().get(this.w);
            int i = 0;
            if (this.I.native_names && !TextUtils.isEmpty(this.w) && !"EN".equals(str3)) {
                if (this.u0.getVisibility() != 0) {
                    this.u0.setVisibility(0);
                    this.n0.setVisibility(0);
                    this.X.setVisibility(0);
                    int i2 = 0;
                    while (true) {
                        editTextBoldCursorArr = this.e0;
                        if (i2 >= editTextBoldCursorArr.length) {
                            break;
                        }
                        ((View) editTextBoldCursorArr[i2].getParent()).setVisibility(0);
                        i2++;
                    }
                    if (editTextBoldCursorArr[0].length() == 0 && this.e0[1].length() == 0 && this.e0[2].length() == 0) {
                        int i3 = 0;
                        while (true) {
                            boolean[] zArr = this.x0;
                            if (i3 >= zArr.length) {
                                break;
                            } else if (zArr[i3]) {
                                this.e0[0].setText(this.c0[0].getText());
                                this.e0[1].setText(this.c0[1].getText());
                                this.e0[2].setText(this.c0[2].getText());
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                    n9c.Z(this.q0, getParentActivity(), 2131231238, l8c.V6);
                }
                this.u0.setText(xo6.a0("PassportNativeInfo", null, 2131747060, str2));
                if (str3 != null) {
                    str = xo6.K0("PassportLanguage_".concat(str3));
                } else {
                    str = null;
                }
                xr5 xr5Var = this.n0;
                if (str != null) {
                    xr5Var.setText(xo6.a0("PassportNativeHeaderLang", null, 2131747061, str));
                } else {
                    xr5Var.setText(xo6.M0(2131747062, null));
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                                if (str != null) {
                                    editTextBoldCursorArr2[i4].setHintText(xo6.M0(2131747020, null));
                                } else {
                                    editTextBoldCursorArr2[i4].setHintText(xo6.a0("PassportSurnameCountry", null, 2131747019, str2));
                                }
                            }
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                            if (str != null) {
                                editTextBoldCursorArr3[i4].setHintText(xo6.M0(2131747069, null));
                            } else {
                                editTextBoldCursorArr3[i4].setHintText(xo6.a0("PassportMidnameCountry", null, 2131747068, str2));
                            }
                        }
                    } else {
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                        if (str != null) {
                            editTextBoldCursorArr4[i4].setHintText(xo6.M0(2131747066, null));
                        } else {
                            editTextBoldCursorArr4[i4].setHintText(xo6.a0("PassportNameCountry", null, 2131747064, str2));
                        }
                    }
                }
                if (z) {
                    cn.g3(new mg8(this, (byte) 2));
                }
            } else if (this.u0.getVisibility() != 8) {
                this.u0.setVisibility(8);
                this.n0.setVisibility(8);
                this.X.setVisibility(8);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (i >= editTextBoldCursorArr5.length) {
                        break;
                    }
                    ((View) editTextBoldCursorArr5[i].getParent()).setVisibility(8);
                    i++;
                }
                if (((this.c != 0 || this.J == null) && this.L != null && !this.z0) || this.M != null) {
                    n9c.Z(this.q0, getParentActivity(), 2131231238, l8c.V6);
                } else {
                    n9c.Z(this.q0, getParentActivity(), 2131231239, l8c.V6);
                }
            }
        }
    }

    public final void Z1(boolean z, String str, x28 x28Var, ct4 ct4Var, dh8 dh8Var) {
        boolean z2;
        boolean z3;
        boolean z4;
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        if (telephonyManager.getSimState() != 1 && telephonyManager.getPhoneType() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getParentActivity() != null && z2) {
            if (getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                this.Q1.clear();
                if (!z3) {
                    this.Q1.add("android.permission.READ_PHONE_STATE");
                }
                if (!this.Q1.isEmpty()) {
                    if (getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.a.V = xo6.M0(2131689472, null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        String M0 = xo6.M0(2131754228, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        this.P1 = showDialog(efVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = ct4Var;
                    this.J1 = x28Var;
                    this.L1 = dh8Var;
                    return;
                }
            }
        } else {
            z3 = true;
        }
        TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode = new TLMethod_account_sendVerifyPhoneCode();
        tLMethod_account_sendVerifyPhoneCode.phone_number = str;
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        tLMethod_account_sendVerifyPhoneCode.settings = tL_codeSettings;
        if (z2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        tL_codeSettings.allow_flashcall = z4;
        tL_codeSettings.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (tLMethod_account_sendVerifyPhoneCode.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z5 = g41.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (tLMethod_account_sendVerifyPhoneCode.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                TLRPC.TL_codeSettings tL_codeSettings2 = tLMethod_account_sendVerifyPhoneCode.settings;
                if (!isEmpty) {
                    tL_codeSettings2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    TLRPC.TL_codeSettings tL_codeSettings3 = tLMethod_account_sendVerifyPhoneCode.settings;
                    if (!tL_codeSettings3.current_number) {
                        tL_codeSettings3.allow_flashcall = false;
                    }
                } else {
                    tL_codeSettings2.unknown_number = true;
                    tL_codeSettings2.current_number = false;
                }
            } catch (Exception e) {
                tLMethod_account_sendVerifyPhoneCode.settings.allow_flashcall = false;
                tk4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_sendVerifyPhoneCode, new ww0((Object) this, str, (Object) dh8Var, (Object) tLMethod_account_sendVerifyPhoneCode, (byte) 13), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.y7));
        hashSet.add(Integer.valueOf(l8c.x7));
        hashSet.add(Integer.valueOf(l8c.vi));
        hashSet.add(Integer.valueOf(l8c.C6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    public final void b1(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        if (this.t0 != null) {
            HashMap hashMap = this.A1;
            HashMap hashMap2 = this.C1;
            if (hashMap != null && ((z || hashMap2.containsKey("error_all")) && (str2 = (String) this.A1.get("error_all")) != null)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                if (z) {
                    hashMap2.put("error_all", "");
                }
            } else {
                spannableStringBuilder = null;
            }
            if (this.B1 != null && ((z || hashMap2.containsKey("error_document_all")) && (str = (String) this.B1.get("error_all")) != null)) {
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder(str);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) str);
                }
                if (z) {
                    hashMap2.put("error_document_all", "");
                }
            }
            if (spannableStringBuilder != null) {
                spannableStringBuilder.setSpan(new fx4(l8c.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (tL_secureRequiredType != null) {
            aVar.setTitle(s1(tL_secureRequiredType.type));
        } else {
            aVar.setTitle(xo6.M0(2131747054, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    public final void c1(Context context) {
        long j;
        String str;
        String str2;
        String str3;
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        s5c s5cVar = new s5c(context);
        this.t0 = s5cVar;
        int i = l8c.V6;
        n9c.Z(s5cVar, context, 2131231240, i);
        this.t0.setPadding(0, cn.M(7.0f), 0, 0);
        this.g0.addView(this.t0, mgf.o(-1, -2));
        b1(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.J;
        if (tL_secureRequiredType != null) {
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                this.actionBar.setTitle(xo6.M0(2131754668, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
                this.actionBar.setTitle(xo6.M0(2131754677, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                this.actionBar.setTitle(xo6.M0(2131754666, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                this.actionBar.setTitle(xo6.M0(2131754670, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                this.actionBar.setTitle(xo6.M0(2131754667, null));
            }
            xr5 xr5Var = new xr5(context);
            this.n0 = xr5Var;
            xr5Var.setText(xo6.M0(2131747138, null));
            xr5 xr5Var2 = this.n0;
            int i2 = l8c.X5;
            n9c.h(i2, null, xr5Var2);
            j = 0;
            this.g0.addView(this.n0, mgf.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, mgf.o(-1, -2));
            b7c b7cVar = new b7c(context);
            this.V = b7cVar;
            l4a L0 = l8c.L0(true);
            j9c M = n9c.M(i2);
            int i3 = l8c.c6;
            j9c M2 = n9c.M(i3);
            b7cVar.setBackground(L0);
            n9c.j(b7cVar, L0, M, M2, null);
            this.g0.addView(this.V, mgf.o(-1, -2));
            this.V.setOnClickListener(new ng8(this, (byte) 7));
            s5c s5cVar2 = new s5c(context);
            this.r0 = s5cVar2;
            n9c.Z(s5cVar2, context, 2131231238, i);
            if (this.c != 0) {
                String M0 = xo6.M0(2131747189, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                TLRPC.SecureValueType secureValueType2 = this.J.type;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                    String M02 = xo6.M0(2131747187, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                    String M03 = xo6.M0(2131747183, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                    String M04 = xo6.M0(2131747173, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                    String M05 = xo6.M0(2131747171, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                    String M06 = xo6.M0(2131747185, null);
                    this.D1 = M06;
                    str2 = M06;
                } else {
                    this.D1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.B1;
            HashMap hashMap2 = this.C1;
            String str4 = str2;
            if (hashMap != null) {
                String str5 = (String) hashMap.get("files_all");
                str4 = str2;
                if (str5 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                    spannableStringBuilder.append((CharSequence) "\n\n");
                    spannableStringBuilder.append((CharSequence) this.D1);
                    spannableStringBuilder.setSpan(new fx4(l8c.j7, null), 0, str5.length(), 33);
                    hashMap2.put("files_all", "");
                    str4 = spannableStringBuilder;
                }
            }
            this.r0.setText(str4);
            this.g0.addView(this.r0, mgf.o(-1, -2));
            if (this.J.translation_required) {
                xr5 xr5Var3 = new xr5(context);
                this.n0 = xr5Var3;
                xr5Var3.setText(xo6.M0(2131747017, null));
                n9c.h(i2, null, this.n0);
                this.g0.addView(this.n0, mgf.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, mgf.o(-1, -2));
                b7c b7cVar2 = new b7c(context);
                this.b0 = b7cVar2;
                l4a L02 = l8c.L0(true);
                j9c M3 = n9c.M(i2);
                j9c M4 = n9c.M(i3);
                b7cVar2.setBackground(L02);
                n9c.j(b7cVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, mgf.o(-1, -2));
                this.b0.setOnClickListener(new ng8(this, (byte) 8));
                s5c s5cVar3 = new s5c(context);
                this.s0 = s5cVar3;
                n9c.Z(s5cVar3, context, 2131231238, i);
                if (this.c != 0) {
                    String M07 = xo6.M0(2131747165, null);
                    this.E1 = M07;
                    str3 = M07;
                } else {
                    TLRPC.SecureValueType secureValueType3 = this.J.type;
                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                        String M08 = xo6.M0(2131747170, null);
                        this.E1 = M08;
                        str3 = M08;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                        String M09 = xo6.M0(2131747168, null);
                        this.E1 = M09;
                        str3 = M09;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                        String M010 = xo6.M0(2131747167, null);
                        this.E1 = M010;
                        str3 = M010;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                        String M011 = xo6.M0(2131747166, null);
                        this.E1 = M011;
                        str3 = M011;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                        String M012 = xo6.M0(2131747169, null);
                        this.E1 = M012;
                        str3 = M012;
                    } else {
                        this.E1 = "";
                        str3 = "";
                    }
                }
                HashMap hashMap3 = this.B1;
                String str6 = str3;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str3;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append((CharSequence) "\n\n");
                        spannableStringBuilder2.append((CharSequence) this.E1);
                        spannableStringBuilder2.setSpan(new fx4(l8c.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, mgf.o(-1, -2));
            }
        } else {
            j = 0;
            this.actionBar.setTitle(xo6.M0(2131747164, null));
        }
        xr5 xr5Var4 = new xr5(context);
        this.n0 = xr5Var4;
        xr5Var4.setText(xo6.M0(2131747163, null));
        n9c.h(l8c.X5, null, this.n0);
        this.g0.addView(this.n0, mgf.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        for (int i4 = 0; i4 < 6; i4++) {
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            vg8 vg8Var = new vg8(context, editTextBoldCursor, (byte) 0);
            vg8Var.setWillNotDraw(false);
            this.g0.addView(vg8Var, mgf.o(-1, -2));
            int i5 = l8c.X5;
            n9c.h(i5, null, vg8Var);
            int i6 = 5;
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                n9c.h(i5, null, view);
                this.g0.addView(this.W, mgf.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                vg8Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            n9c.A(this.c0[i4], l8c.B6, null);
            n9c.z(this.c0[i4], l8c.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i7 = l8c.A6;
            n9c.X(editTextBoldCursor2, i7, null);
            this.c0[i4].setBackgroundDrawable(null);
            n9c.v(this.c0[i4], i7, null);
            this.c0[i4].setCursorSize(cn.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            n9c.F(this.c0[i4], l8c.e6, l8c.f6, l8c.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new og8(this, (byte) 2));
                this.c0[i4].setInputType(0);
                this.c0[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.c0[i4].setImeOptions(268435461);
            }
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    this.c0[i4].setHintText(xo6.M0(2131747156, null));
                                    str = "country_code";
                                }
                            } else {
                                this.c0[i4].setHintText(xo6.M0(2131747023, null));
                                str = "state";
                            }
                        } else {
                            this.c0[i4].setHintText(xo6.M0(2131747157, null));
                            str = "city";
                        }
                    } else {
                        this.c0[i4].setHintText(xo6.M0(2131747042, null));
                        str = "post_code";
                    }
                } else {
                    this.c0[i4].setHintText(xo6.M0(2131747021, null));
                    str = "street_line2";
                }
            } else {
                this.c0[i4].setHintText(xo6.M0(2131747022, null));
                str = "street_line1";
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new wg8(this, editTextBoldCursor, str));
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                editTextBoldCursorArr2[i4].addTextChangedListener(new xg8(this, editTextBoldCursor, str, (byte) 0));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.c0[i4];
            if (!xo6.a0) {
                i6 = 3;
            }
            editTextBoldCursor4.setGravity(i6 | 16);
            vg8Var.addView(this.c0[i4], mgf.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new lg8(this, (byte) 4));
        }
        qva qvaVar = new qva(context, (dg9) null);
        this.p0 = qvaVar;
        this.g0.addView(qvaVar, mgf.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        int i8 = (this.c > j ? 1 : (this.c == j ? 0 : -1));
        TLRPC.TL_secureValue tL_secureValue = this.M;
        if (((i8 != 0 || this.J == null) && this.L != null && !this.z0) || tL_secureValue != null) {
            if (tL_secureValue != null) {
                S0(tL_secureValue.files);
                U0(tL_secureValue.translation);
            }
            qva qvaVar2 = this.p0;
            int i9 = l8c.V6;
            n9c.Z(qvaVar2, context, 2131231238, i9);
            b7c b7cVar3 = new b7c(context);
            n9c.X(b7cVar3.getTextView(), l8c.j7, null);
            l4a L03 = l8c.L0(true);
            j9c M5 = n9c.M(l8c.X5);
            j9c M6 = n9c.M(l8c.c6);
            b7cVar3.setBackground(L03);
            n9c.j(b7cVar3, L03, M5, M6, null);
            if (this.J == null) {
                b7cVar3.b(xo6.M0(2131747149, null), false);
            } else {
                b7cVar3.b(xo6.M0(2131747154, null), false);
            }
            this.g0.addView(b7cVar3, mgf.o(-1, -2));
            b7cVar3.setOnClickListener(new ng8(this, (byte) 9));
            qva qvaVar3 = new qva(context, (dg9) null);
            this.p0 = qvaVar3;
            n9c.Z(qvaVar3, context, 2131231239, i9);
            this.g0.addView(this.p0, mgf.o(-1, -2));
        } else {
            qva qvaVar4 = this.p0;
            int i10 = l8c.V6;
            n9c.Z(qvaVar4, context, 2131231239, i10);
            if (this.z0 && this.J != null) {
                n9c.Z(this.r0, context, 2131231239, i10);
            }
        }
        e2(0);
        e2(4);
    }

    public final void c2() {
        boolean isEmpty = this.H.values.isEmpty();
        LinearLayout linearLayout = this.E0;
        if (isEmpty) {
            linearLayout.setVisibility(0);
            this.p0.setVisibility(8);
            this.n0.setVisibility(8);
            this.B0.setVisibility(8);
            this.C0.setVisibility(8);
            this.D0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(8);
        this.p0.setVisibility(0);
        this.n0.setVisibility(0);
        this.C0.setVisibility(0);
        this.D0.setVisibility(0);
        if (!u1(TLRPC.TL_secureValueTypePhone.class) && !u1(TLRPC.TL_secureValueTypeEmail.class) && !u1(TLRPC.TL_secureValueTypePersonalDetails.class) && !u1(TLRPC.TL_secureValueTypePassport.class) && !u1(TLRPC.TL_secureValueTypeInternalPassport.class) && !u1(TLRPC.TL_secureValueTypeIdentityCard.class) && !u1(TLRPC.TL_secureValueTypeDriverLicense.class) && !u1(TLRPC.TL_secureValueTypeAddress.class) && !u1(TLRPC.TL_secureValueTypeUtilityBill.class) && !u1(TLRPC.TL_secureValueTypePassportRegistration.class) && !u1(TLRPC.TL_secureValueTypeTemporaryRegistration.class) && !u1(TLRPC.TL_secureValueTypeBankStatement.class) && !u1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            this.B0.setVisibility(8);
        } else {
            this.B0.setVisibility(0);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        if (getParentActivity() != null && this.V0 == null) {
            a52 a52Var = new a52(getParentActivity(), this, false, false);
            this.V0 = a52Var;
            a52Var.g3 = new up4(this, (byte) 27);
        }
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            TL_account.Password password = this.N;
            if (password != null && this.R0 == 0) {
                boolean z = password.has_password;
                s5c s5cVar = this.K0;
                if (!z) {
                    s5cVar.setVisibility(0);
                    this.M0.setVisibility(0);
                    this.N0.setVisibility(0);
                    this.O0.setVisibility(0);
                    this.P0.setVisibility(8);
                    this.d0[0].setVisibility(8);
                    this.P.setVisibility(8);
                    this.Q0.setVisibility(8);
                    this.L0.setVisibility(8);
                    this.K0.setLayoutParams(mgf.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                    this.J0.setVisibility(8);
                    return;
                }
                s5cVar.setVisibility(0);
                this.M0.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.J0.setVisibility(8);
                this.P0.setVisibility(0);
                this.d0[0].setVisibility(0);
                this.P.setVisibility(0);
                this.Q0.setVisibility(0);
                this.L0.setVisibility(0);
                this.K0.setLayoutParams(mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                if (this.c0 != null) {
                    TL_account.Password password2 = this.N;
                    if (password2 != null && !TextUtils.isEmpty(password2.hint)) {
                        this.c0[0].setHint(this.N.hint);
                        return;
                    } else {
                        this.c0[0].setHint(xo6.M0(2131748362, null));
                        return;
                    }
                }
                return;
            }
            imageView.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.P0.setVisibility(8);
            this.d0[0].setVisibility(8);
            this.P.setVisibility(8);
            this.Q0.setVisibility(8);
            this.L0.setVisibility(8);
            this.K0.setVisibility(8);
            this.J0.setVisibility(0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        uh8 uh8Var;
        t7 t7Var;
        if (i == j38.W1) {
            String str = (String) objArr[0];
            HashMap hashMap = this.s1;
            tga tgaVar = (tga) hashMap.get(str);
            if (tgaVar != null) {
                tgaVar.d = (TLRPC.TL_inputFile) objArr[1];
                hashMap.remove(str);
                if (hashMap.isEmpty() && (t7Var = this.P) != null) {
                    t7Var.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                HashMap hashMap2 = this.r1;
                if (hashMap2 != null && (uh8Var = (uh8) hashMap2.get(tgaVar)) != null) {
                    uh8Var.a(true);
                }
                HashMap hashMap3 = this.C1;
                if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                    hashMap3.remove("error_document_all");
                    b1(false);
                }
                byte b = tgaVar.i;
                if (b == 0) {
                    if (this.r0 != null && !TextUtils.isEmpty(this.D1)) {
                        this.r0.setText(this.D1);
                    }
                    hashMap3.remove("files_all");
                } else if (b == 4) {
                    if (this.s0 != null && !TextUtils.isEmpty(this.E1)) {
                        this.s0.setText(this.E1);
                    }
                    hashMap3.remove("translation_all");
                }
            }
        } else if (i != j38.X1 && i == j38.r0) {
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.c0[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    TL_account.TL_password tL_password = new TL_account.TL_password();
                    this.N = tL_password;
                    tL_password.current_algo = (TLRPC.PasswordKdfAlgo) objArr[1];
                    tL_password.new_secure_algo = (TLRPC.SecurePasswordKdfAlgo) objArr[2];
                    tL_password.secure_random = (byte[]) objArr[3];
                    tL_password.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    TL_account.Password password = this.N;
                    password.hint = (String) objArr[5];
                    password.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    password.srp_B = bArr;
                    Utilities.b.nextBytes(bArr);
                    EditTextBoldCursor editTextBoldCursor2 = this.c0[0];
                    if (editTextBoldCursor2 != null && editTextBoldCursor2.length() > 0) {
                        this.R0 = (byte) 2;
                    }
                }
            } else {
                this.N = null;
                H1();
            }
            d2();
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        a52 a52Var = this.V0;
        if (a52Var != null && this.visibleDialog == a52Var) {
            a52Var.s1.q0(false);
            this.V0.d();
            this.V0.s1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.V0 && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e1() {
        int M;
        int M2;
        boolean[] zArr = {true};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(xo6.M0(2131747393, null), new wu6(this, zArr, (byte) 16));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        boolean z = this.z0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.I;
        if (z && this.J == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeAddress)) {
            efVar.X = xo6.M0(2131747155, null);
        } else if (z && this.J == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            efVar.X = xo6.M0(2131747148, null);
        } else {
            efVar.X = xo6.M0(2131747152, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            jl2 jl2Var = new jl2(getParentActivity(), 1);
            l4a L0 = l8c.L0(false);
            j9c M3 = n9c.M(l8c.c6);
            jl2Var.setBackground(L0);
            n9c.j(jl2Var, L0, null, M3, null);
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                jl2Var.e(xo6.M0(2131747153, null), "", true, false, false);
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                jl2Var.e(xo6.M0(2131747151, null), "", true, false, false);
            }
            if (xo6.a0) {
                M = cn.M(16.0f);
            } else {
                M = cn.M(8.0f);
            }
            if (xo6.a0) {
                M2 = cn.M(8.0f);
            } else {
                M2 = cn.M(16.0f);
            }
            jl2Var.setPadding(M, 0, M2, 0);
            frameLayout.addView(jl2Var, mgf.e(-1, 48, 51));
            jl2Var.setOnClickListener(new zf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(efVar);
    }

    public final void e2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.e2(int):void");
    }

    public final void f1(Context context) {
        int i;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        int i4;
        String str4;
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        s5c s5cVar = new s5c(context);
        this.t0 = s5cVar;
        int i5 = l8c.V6;
        n9c.Z(s5cVar, context, 2131231240, i5);
        this.t0.setPadding(0, cn.M(7.0f), 0, 0);
        int i6 = -1;
        this.g0.addView(this.t0, mgf.o(-1, -2));
        b1(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.J;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.I;
        h8c h8cVar = null;
        if (tL_secureRequiredType != null) {
            xr5 xr5Var = new xr5(context);
            this.n0 = xr5Var;
            if (this.z0) {
                xr5Var.setText(xo6.M0(2131747138, null));
            } else {
                xr5Var.setText(xo6.M0(2131747037, null));
            }
            xr5 xr5Var2 = this.n0;
            i = l8c.X5;
            n9c.h(i, null, xr5Var2);
            this.g0.addView(this.n0, mgf.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, mgf.o(-1, -2));
            n5c n5cVar = new n5c(context);
            this.Y = n5cVar;
            l4a L0 = l8c.L0(true);
            j9c M = n9c.M(i);
            int i7 = l8c.c6;
            j9c M2 = n9c.M(i7);
            n5cVar.setBackground(L0);
            n9c.j(n5cVar, L0, M, M2, null);
            this.g0.addView(this.Y, mgf.o(-1, -2));
            this.Y.setOnClickListener(new ng8(this, (byte) 0));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, mgf.o(-1, -2));
            boolean z = this.J.selfie_required;
            n5c n5cVar2 = new n5c(context);
            this.Z = n5cVar2;
            l4a L02 = l8c.L0(true);
            j9c M3 = n9c.M(i);
            j9c M4 = n9c.M(i7);
            n5cVar2.setBackground(L02);
            n9c.j(n5cVar2, L02, M3, M4, null);
            this.Z.a(xo6.M0(2131747034, null), xo6.M0(2131747033, null), z);
            this.g0.addView(this.Z, mgf.o(-1, -2));
            this.Z.setOnClickListener(new ng8(this, (byte) 2));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, mgf.o(-1, -2));
                n5c n5cVar3 = new n5c(context);
                this.a0 = n5cVar3;
                l4a L03 = l8c.L0(true);
                j9c M5 = n9c.M(i);
                j9c M6 = n9c.M(i7);
                n5cVar3.setBackground(L03);
                n9c.j(n5cVar3, L03, M5, M6, null);
                this.a0.a(xo6.M0(2131747025, null), xo6.M0(2131747024, null), tL_secureRequiredType2.translation_required);
                this.g0.addView(this.a0, mgf.o(-1, -2));
                this.a0.setOnClickListener(new ng8(this, (byte) 3));
            }
            s5c s5cVar2 = new s5c(context);
            this.r0 = s5cVar2;
            n9c.Z(s5cVar2, context, 2131231238, i5);
            this.r0.setText(xo6.M0(2131747051, null));
            this.g0.addView(this.r0, mgf.o(-1, -2));
            if (this.J.translation_required) {
                xr5 xr5Var3 = new xr5(context);
                this.n0 = xr5Var3;
                xr5Var3.setText(xo6.M0(2131747017, null));
                n9c.h(i, null, this.n0);
                this.g0.addView(this.n0, mgf.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, mgf.o(-1, -2));
                b7c b7cVar = new b7c(context);
                this.b0 = b7cVar;
                l4a L04 = l8c.L0(true);
                j9c M7 = n9c.M(i);
                j9c M8 = n9c.M(i7);
                b7cVar.setBackground(L04);
                n9c.j(b7cVar, L04, M7, M8, null);
                this.g0.addView(this.b0, mgf.o(-1, -2));
                this.b0.setOnClickListener(new ng8(this, (byte) 4));
                s5c s5cVar3 = new s5c(context);
                this.s0 = s5cVar3;
                n9c.Z(s5cVar3, context, 2131231238, i5);
                if (this.c != 0) {
                    String M0 = xo6.M0(2131747165, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    TLRPC.SecureValueType secureValueType = this.J.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
                        String M02 = xo6.M0(2131747175, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                        String M03 = xo6.M0(2131747178, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                        String M04 = xo6.M0(2131747180, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                        String M05 = xo6.M0(2131747181, null);
                        this.E1 = M05;
                        str4 = M05;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap = this.B1;
                String str5 = str4;
                if (hashMap != null) {
                    String str6 = (String) hashMap.get("translation_all");
                    str5 = str4;
                    if (str6 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) this.E1);
                        spannableStringBuilder.setSpan(new fx4(l8c.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, mgf.o(-1, -2));
            }
        } else {
            b7c b7cVar2 = new b7c(context);
            this.v0 = b7cVar2;
            l4a L05 = l8c.L0(true);
            i = l8c.X5;
            j9c M9 = n9c.M(i);
            j9c M10 = n9c.M(l8c.c6);
            b7cVar2.setBackground(L05);
            n9c.j(b7cVar2, L05, M9, M10, null);
            this.v0.b(xo6.M0(2131747032, null), false);
            this.g0.addView(this.v0, mgf.o(-1, -2));
            this.v0.setOnClickListener(new ng8(this, (byte) 5));
            s5c s5cVar4 = new s5c(context);
            this.r0 = s5cVar4;
            n9c.Z(s5cVar4, context, 2131231238, i5);
            this.r0.setText(xo6.M0(2131747031, null));
            this.g0.addView(this.r0, mgf.o(-1, -2));
        }
        xr5 xr5Var4 = new xr5(context);
        this.n0 = xr5Var4;
        if (this.z0) {
            xr5Var4.setText(xo6.M0(2131747140, null));
        } else {
            xr5Var4.setText(xo6.M0(2131747054, null));
        }
        n9c.h(i, null, this.n0);
        this.g0.addView(this.n0, mgf.o(-1, -2));
        int i8 = 7;
        if (this.J != null) {
            i2 = 9;
        } else {
            i2 = 7;
        }
        this.c0 = new EditTextBoldCursor[i2];
        int i9 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i9 < i2) {
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.c0[i9] = editTextBoldCursor;
                vg8 vg8Var = new vg8(context, editTextBoldCursor, (byte) 1);
                vg8Var.setWillNotDraw(false);
                this.g0.addView(vg8Var, mgf.o(i6, 64));
                int i10 = l8c.X5;
                n9c.h(i10, h8cVar, vg8Var);
                if (i9 == i2 - 1) {
                    View view = new View(context);
                    this.W = view;
                    n9c.h(i10, h8cVar, view);
                    this.g0.addView(this.W, mgf.o(i6, 6));
                }
                if (this.z0 && this.J != null && i9 < i8) {
                    vg8Var.setVisibility(8);
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                this.c0[i9].setTag(Integer.valueOf(i9));
                this.c0[i9].setSupportRtlHint(true);
                this.c0[i9].setTextSize(1, 16.0f);
                n9c.A(this.c0[i9], l8c.B6, null);
                EditTextBoldCursor editTextBoldCursor2 = this.c0[i9];
                int i11 = l8c.A6;
                n9c.X(editTextBoldCursor2, i11, null);
                n9c.z(this.c0[i9], l8c.F6, null);
                this.c0[i9].setTransformHintToHeader(true);
                this.c0[i9].setBackgroundDrawable(null);
                n9c.v(this.c0[i9], i11, null);
                this.c0[i9].setCursorSize(cn.M(20.0f));
                this.c0[i9].setCursorWidth(1.5f);
                n9c.F(this.c0[i9], l8c.e6, l8c.f6, l8c.j7, null);
                if (i9 != 5 && i9 != 6) {
                    if (i9 != 3 && i9 != 8) {
                        EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                        if (i9 == 4) {
                            editTextBoldCursorArr[i9].setOnTouchListener(new og8(this, (byte) 1));
                            this.c0[i9].setInputType(0);
                            this.c0[i9].setFocusable(false);
                        } else {
                            editTextBoldCursorArr[i9].setInputType(16385);
                            this.c0[i9].setImeOptions(268435461);
                        }
                    } else {
                        this.c0[i9].setOnTouchListener(new h8(this, context, (byte) 6));
                        this.c0[i9].setInputType(0);
                        this.c0[i9].setFocusable(false);
                    }
                } else {
                    this.c0[i9].setOnTouchListener(new og8(this, (byte) 0));
                    this.c0[i9].setInputType(0);
                }
                HashMap hashMap3 = this.x1;
                switch (i9) {
                    case 0:
                        boolean z2 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                        if (z2) {
                            editTextBoldCursorArr2[i9].setHintText(xo6.M0(2131747063, null));
                        } else {
                            editTextBoldCursorArr2[i9].setHintText(xo6.M0(2131747066, null));
                        }
                        str2 = "first_name";
                        break;
                    case 1:
                        boolean z3 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                        if (z3) {
                            editTextBoldCursorArr3[i9].setHintText(xo6.M0(2131747067, null));
                        } else {
                            editTextBoldCursorArr3[i9].setHintText(xo6.M0(2131747069, null));
                        }
                        str2 = "middle_name";
                        break;
                    case 2:
                        boolean z4 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                        if (z4) {
                            editTextBoldCursorArr4[i9].setHintText(xo6.M0(2131747018, null));
                        } else {
                            editTextBoldCursorArr4[i9].setHintText(xo6.M0(2131747020, null));
                        }
                        str2 = "last_name";
                        break;
                    case 3:
                        this.c0[i9].setHintText(xo6.M0(2131747159, null));
                        str2 = "birth_date";
                        break;
                    case 4:
                        this.c0[i9].setHintText(xo6.M0(2131747128, null));
                        str2 = "gender";
                        break;
                    case 5:
                        this.c0[i9].setHintText(xo6.M0(2131747158, null));
                        str2 = "country_code";
                        break;
                    case 6:
                        this.c0[i9].setHintText(xo6.M0(2131747036, null));
                        str2 = "residence_country_code";
                        break;
                    case 7:
                        this.c0[i9].setHintText(xo6.M0(2131747139, null));
                        str3 = "document_no";
                        str2 = str3;
                        hashMap2 = hashMap3;
                        break;
                    case 8:
                        this.c0[i9].setHintText(xo6.M0(2131747132, null));
                        str3 = "expiry_date";
                        str2 = str3;
                        hashMap2 = hashMap3;
                        break;
                    default:
                        i9++;
                        i8 = 7;
                        i6 = -1;
                        h8cVar = null;
                }
                U1(hashMap2, this.c0[i9], str2);
                EditTextBoldCursor editTextBoldCursor3 = this.c0[i9];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                if (i9 != 0 && i9 != 2 && i9 != 1) {
                    this.c0[i9].addTextChangedListener(new yg8(this, editTextBoldCursor, str2, hashMap2));
                } else {
                    this.c0[i9].addTextChangedListener(new xg8(this, editTextBoldCursor, str2, (byte) 1));
                }
                this.c0[i9].setPadding(0, 0, 0, 0);
                EditTextBoldCursor editTextBoldCursor4 = this.c0[i9];
                if (xo6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                editTextBoldCursor4.setGravity(i4 | 16);
                vg8Var.addView(this.c0[i9], mgf.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                this.c0[i9].setOnEditorActionListener(new lg8(this, (byte) 1));
                i9++;
                i8 = 7;
                i6 = -1;
                h8cVar = null;
            } else {
                qva qvaVar = new qva(context, (dg9) null);
                this.q0 = qvaVar;
                this.g0.addView(qvaVar, mgf.o(-1, -2));
                xr5 xr5Var5 = new xr5(context);
                this.n0 = xr5Var5;
                n9c.h(l8c.X5, null, xr5Var5);
                this.g0.addView(this.n0, mgf.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
                    this.e0[i12] = editTextBoldCursor5;
                    vg8 vg8Var2 = new vg8(context, editTextBoldCursor5, (byte) 2);
                    vg8Var2.setWillNotDraw(false);
                    this.g0.addView(vg8Var2, mgf.o(-1, 64));
                    int i14 = l8c.X5;
                    n9c.h(i14, null, vg8Var2);
                    if (i12 == 2) {
                        View view3 = new View(context);
                        this.X = view3;
                        n9c.h(i14, null, view3);
                        this.g0.addView(this.X, mgf.o(-1, 6));
                    }
                    this.e0[i12].setTag(Integer.valueOf(i12));
                    this.e0[i12].setSupportRtlHint(true);
                    this.e0[i12].setTextSize(1, 16.0f);
                    n9c.A(this.e0[i12], l8c.B6, null);
                    EditTextBoldCursor editTextBoldCursor6 = this.e0[i12];
                    int i15 = l8c.A6;
                    n9c.X(editTextBoldCursor6, i15, null);
                    n9c.z(this.e0[i12], l8c.F6, null);
                    this.e0[i12].setTransformHintToHeader(true);
                    this.e0[i12].setBackgroundDrawable(null);
                    n9c.v(this.e0[i12], i15, null);
                    this.e0[i12].setCursorSize(cn.M(20.0f));
                    this.e0[i12].setCursorWidth(1.5f);
                    n9c.F(this.e0[i12], l8c.e6, l8c.f6, l8c.j7, null);
                    this.e0[i12].setInputType(16385);
                    this.e0[i12].setImeOptions(268435461);
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2) {
                                str = "last_name_native";
                            } else {
                                i12++;
                            }
                        } else {
                            str = "middle_name_native";
                        }
                    } else {
                        str = "first_name_native";
                    }
                    U1(hashMap2, this.e0[i12], str);
                    EditTextBoldCursor editTextBoldCursor7 = this.e0[i12];
                    editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
                    if (i12 == 0 || i12 == 2 || i12 == 1) {
                        this.e0[i12].addTextChangedListener(new xg8(this, editTextBoldCursor5, str, (byte) 2));
                    }
                    this.e0[i12].setPadding(0, 0, 0, 0);
                    EditTextBoldCursor editTextBoldCursor8 = this.e0[i12];
                    if (xo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    editTextBoldCursor8.setGravity(i3 | 16);
                    vg8Var2.addView(this.e0[i12], mgf.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i12].setOnEditorActionListener(new lg8(this, (byte) 2));
                    i12++;
                }
                s5c s5cVar5 = new s5c(context);
                this.u0 = s5cVar5;
                this.g0.addView(s5cVar5, mgf.o(-1, -2));
                int i16 = (this.c > 0L ? 1 : (this.c == 0L ? 0 : -1));
                TLRPC.TL_secureValue tL_secureValue = this.M;
                if (((i16 != 0 || this.J == null) && this.L != null && !this.z0) || tL_secureValue != null) {
                    if (tL_secureValue != null) {
                        S0(tL_secureValue.files);
                        TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                        if (secureFile instanceof TLRPC.TL_secureFile) {
                            R0((TLRPC.TL_secureFile) secureFile, 2);
                        }
                        TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                        if (secureFile2 instanceof TLRPC.TL_secureFile) {
                            R0((TLRPC.TL_secureFile) secureFile2, 3);
                        }
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            R0((TLRPC.TL_secureFile) secureFile3, 1);
                        }
                        U0(tL_secureValue.translation);
                    }
                    b7c b7cVar3 = new b7c(context);
                    n9c.X(b7cVar3.getTextView(), l8c.j7, null);
                    l4a L06 = l8c.L0(true);
                    j9c M11 = n9c.M(l8c.X5);
                    j9c M12 = n9c.M(l8c.c6);
                    b7cVar3.setBackground(L06);
                    n9c.j(b7cVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        b7cVar3.b(xo6.M0(2131747149, null), false);
                    } else {
                        b7cVar3.b(xo6.M0(2131747154, null), false);
                    }
                    this.g0.addView(b7cVar3, mgf.o(-1, -2));
                    b7cVar3.setOnClickListener(new ng8(this, (byte) 1));
                    s5c s5cVar6 = this.u0;
                    int i17 = l8c.V6;
                    n9c.Z(s5cVar6, context, 2131231238, i17);
                    qva qvaVar2 = new qva(context, (dg9) null);
                    this.p0 = qvaVar2;
                    n9c.Z(qvaVar2, context, 2131231239, i17);
                    this.g0.addView(this.p0, mgf.o(-1, -2));
                } else {
                    n9c.Z(this.u0, context, 2131231239, l8c.V6);
                }
                b2();
                Z0(false);
                return;
            }
        }
    }

    public final void g1(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh8.g1(android.content.Context):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        arrayList.add(new p9c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w8));
        arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new p9c((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X6));
            i2++;
        }
        for (Map.Entry entry : this.r1.entrySet()) {
            arrayList.add(new p9c((uh8) entry.getValue(), 268435456, new Class[]{uh8.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        }
        int i3 = l8c.X5;
        arrayList.add(new p9c(this.g0, 268435456, new Class[]{n5c.class}, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.g0, 268435456, new Class[]{b7c.class}, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.g0, 268435456, new Class[]{vh8.class}, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new p9c((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
                arrayList.add(new p9c(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F6));
                arrayList.add(new p9c(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
                arrayList.add(new p9c(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
                arrayList.add(new p9c(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.j7));
                i4++;
            }
        } else {
            arrayList.add(new p9c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
            arrayList.add(new p9c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B6));
            arrayList.add(new p9c((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F6));
            arrayList.add(new p9c((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
            arrayList.add(new p9c((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
            arrayList.add(new p9c((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new p9c((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
                arrayList.add(new p9c(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F6));
                arrayList.add(new p9c(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.e6));
                arrayList.add(new p9c(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f6));
                arrayList.add(new p9c(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.j7));
                i++;
            }
        }
        arrayList.add(new p9c(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ai));
        arrayList.add(new p9c(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(xo6.M0(2131747050, null));
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Y0.add(0, split[2]);
                this.Z0.put(split[2], split[0]);
                this.a1.put(split[0], split[2]);
                if (split.length > 3) {
                    this.b1.put(split[0], split[3]);
                }
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        Collections.sort(this.Y0, new wa((byte) 9));
        String str3 = hwc.h(this.currentAccount).f().phone;
        b7c b7cVar = new b7c(context);
        n9c.X(b7cVar.getTextView(), l8c.k6, null);
        l4a L0 = l8c.L0(true);
        int i = l8c.X5;
        j9c M = n9c.M(i);
        j9c M2 = n9c.M(l8c.c6);
        b7cVar.setBackground(L0);
        n9c.j(b7cVar, L0, M, M2, null);
        b7cVar.b(xo6.a0("PassportPhoneUseSame", null, 2131747046, ao8.g().f("+" + str3)), false);
        this.g0.addView(b7cVar, mgf.o(-1, -2));
        b7cVar.setOnClickListener(new ng8(this, (byte) 16));
        s5c s5cVar = new s5c(context);
        this.r0 = s5cVar;
        n9c.Z(s5cVar, context, 2131231239, l8c.V6);
        this.r0.setText(xo6.M0(2131747044, null));
        this.g0.addView(this.r0, mgf.o(-1, -2));
        xr5 xr5Var = new xr5(context);
        this.n0 = xr5Var;
        xr5Var.setText(xo6.M0(2131747047, null));
        n9c.h(i, null, this.n0);
        this.g0.addView(this.n0, mgf.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new rs5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = dg9.j(context, 0);
                this.g0.addView(frameLayout, mgf.o(-1, 50));
                n9c.h(l8c.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, mgf.o(-1, 50));
                n9c.h(l8c.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            n9c.D(this.c0[i2], l8c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = l8c.A6;
            n9c.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            n9c.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(cn.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new og8(this, (byte) 3));
                this.c0[i2].setText(xo6.M0(2131752057, null));
                this.c0[i2].setInputType(0);
                this.c0[i2].setFocusable(false);
            } else {
                editTextBoldCursorArr2[i2].setInputType(3);
                EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr3[i2].setImeOptions(268435462);
                } else {
                    editTextBoldCursorArr3[i2].setImeOptions(268435461);
                }
            }
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i2];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            int i4 = 5;
            if (i2 == 1) {
                TextView textView = new TextView(context);
                this.A0 = textView;
                textView.setText("+");
                n9c.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, mgf.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(cn.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], mgf.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new ih8(this, (byte) 1));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(xo6.M0(2131746934, null));
                    frameLayout.addView(this.c0[i2], mgf.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new qo2(this, (byte) 3));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, cn.M(6.0f));
                    EditTextBoldCursor editTextBoldCursor3 = this.c0[i2];
                    if (!xo6.a0) {
                        i4 = 3;
                    }
                    editTextBoldCursor3.setGravity(i4);
                    frameLayout.addView(this.c0[i2], mgf.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new lg8(this, (byte) 0));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new y6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                n9c.h(l8c.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            s5c s5cVar2 = new s5c(context);
            this.r0 = s5cVar2;
            n9c.Z(s5cVar2, context, 2131231239, l8c.V6);
            this.r0.setText(xo6.M0(2131747048, null));
            this.g0.addView(this.r0, mgf.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        s5c s5cVar22 = new s5c(context);
        this.r0 = s5cVar22;
        n9c.Z(s5cVar22, context, 2131231239, l8c.V6);
        this.r0.setText(xo6.M0(2131747048, null));
        this.g0.addView(this.r0, mgf.o(-1, -2));
    }

    public final byte[] j1(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.i1, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(this.i1, 32, bArr4, 0, 16);
        byte[] bArr5 = new byte[32];
        System.arraycopy(this.g1, 0, bArr5, 0, 32);
        Utilities.b(bArr5, bArr3, bArr4, 0, 32, 0, 0);
        if (!a1(bArr5, null)) {
            return null;
        }
        byte[] r = Utilities.r(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(r, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(r, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void k1(final TLRPC.TL_secureRequiredType tL_secureRequiredType, final TLRPC.TL_secureRequiredType tL_secureRequiredType2, final ArrayList arrayList, final boolean z, final mg8 mg8Var, final pg8 pg8Var, final boolean z2) {
        if (tL_secureRequiredType == null) {
            return;
        }
        TLMethod_account_deleteSecureValue tLMethod_account_deleteSecureValue = new TLMethod_account_deleteSecureValue();
        if (z2 && tL_secureRequiredType2 != null) {
            tLMethod_account_deleteSecureValue.types.add(tL_secureRequiredType2.type);
        } else {
            if (z) {
                tLMethod_account_deleteSecureValue.types.add(tL_secureRequiredType.type);
            }
            if (tL_secureRequiredType2 != null) {
                tLMethod_account_deleteSecureValue.types.add(tL_secureRequiredType2.type);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_deleteSecureValue, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cn.g3(new tm7(wh8.this, tL_error, pg8Var, z2, tL_secureRequiredType2, tL_secureRequiredType, z, arrayList, mg8Var));
            }
        });
    }

    public final rq2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(208) + 32;
        while ((bArr.length + nextInt) % 16 != 0) {
            nextInt++;
        }
        byte[] bArr2 = new byte[nextInt];
        Utilities.b.nextBytes(bArr2);
        bArr2[0] = (byte) nextInt;
        int length = nextInt + bArr.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, 0, bArr3, 0, nextInt);
        System.arraycopy(bArr, 0, bArr3, nextInt, bArr.length);
        byte[] o = Utilities.o(length, bArr3);
        byte[] r = Utilities.r(r1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(r, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(r, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.i1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.i1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.g1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] r2 = Utilities.r(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(r2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(r2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(r1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        rq2 rq2Var = new rq2((byte) 10, false);
        rq2Var.d = bArr3;
        rq2Var.b = bArr11;
        rq2Var.e = o;
        rq2Var.c = r1;
        rq2Var.f = new uga(bArr4, bArr5);
        return rq2Var;
    }

    public final void m1(Bundle bundle, TLRPC.TL_auth_sentCode tL_auth_sentCode, boolean z) {
        bundle.putString("phoneHash", tL_auth_sentCode.phone_code_hash);
        TLRPC.auth_CodeType auth_codetype = tL_auth_sentCode.next_type;
        if (auth_codetype instanceof TLRPC.TL_auth_codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeSms) {
            bundle.putInt("nextType", 2);
        }
        int i = tL_auth_sentCode.timeout;
        if (i == 0) {
            i = 60;
            tL_auth_sentCode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", tL_auth_sentCode.type.length);
            V1(bundle, 2, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", tL_auth_sentCode.type.pattern);
            V1(bundle, 1, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSms) {
            bundle.putInt("type", 2);
            bundle.putInt("length", tL_auth_sentCode.type.length);
            V1(bundle, 0, z);
        }
    }

    public final String n1() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            sb.append((CharSequence) editTextBoldCursorArr[i].getText());
            sb.append(",");
            i++;
        }
        if (this.e0 != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i2 >= editTextBoldCursorArr2.length) {
                    break;
                }
                sb.append((CharSequence) editTextBoldCursorArr2[i2].getText());
                sb.append(",");
                i2++;
            }
        }
        ArrayList arrayList = this.m1;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(((tga) arrayList.get(i3)).b.id);
        }
        tga tgaVar = this.p1;
        if (tgaVar != null) {
            sb.append(tgaVar.b.id);
        }
        tga tgaVar2 = this.q1;
        if (tgaVar2 != null) {
            sb.append(tgaVar2.b.id);
        }
        tga tgaVar3 = this.n1;
        if (tgaVar3 != null) {
            sb.append(tgaVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((tga) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 0 && i != 2) {
                if (i == 1) {
                    if (intent != null && intent.getData() != null) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj = new Object();
                        obj.a = intent.getData();
                        arrayList.add(obj);
                        R1(arrayList);
                        return;
                    } else if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), xo6.M0(2131743279, null), 0).show();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            d1();
            a52 a52Var = this.V0;
            if (a52Var != null) {
                a52Var.s1.F0(i, intent, this.U0);
            }
            this.U0 = null;
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        int i = this.b;
        if (i == 7) {
            if (z) {
                byte b = this.M1;
                o6b[] o6bVarArr = this.N1;
                o6bVarArr[b].c(true);
                for (o6b o6bVar : o6bVarArr) {
                    if (o6bVar != null) {
                        o6bVar.e();
                    }
                }
            }
        } else if (i != 0 && i != 5) {
            if (i == 1 || i == 2) {
                return !W0(z);
            }
        } else if (z) {
            V0(false);
        }
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        if (this.b == 3 && dialog == this.P1) {
            ArrayList arrayList = this.Q1;
            if (!arrayList.isEmpty()) {
                getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.W1);
        j38.f(this.currentAccount).b(this, j38.X1);
        j38.f(this.currentAccount).b(this, j38.r0);
        j38.f(this.currentAccount).b(this, j38.t0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.W1);
        j38.f(this.currentAccount).n(this, j38.X1);
        j38.f(this.currentAccount).n(this, j38.r0);
        j38.f(this.currentAccount).n(this, j38.t0);
        int i = 0;
        V0(false);
        a52 a52Var = this.V0;
        if (a52Var != null) {
            a52Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                o6b[] o6bVarArr = this.N1;
                if (i >= o6bVarArr.length) {
                    break;
                }
                o6b o6bVar = o6bVarArr[i];
                if (o6bVar != null) {
                    o6bVar.e();
                }
                i++;
            }
            ef efVar = this.O1;
            if (efVar != null) {
                try {
                    efVar.dismiss();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        a52 a52Var = this.V0;
        if (a52Var != null) {
            a52Var.F0();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        a52 a52Var;
        b7c b7cVar;
        int i2 = this.b;
        if ((i2 == 1 || i2 == 2) && (a52Var = this.V0) != null) {
            if (i == 17) {
                a52Var.s1.k0(false);
            } else if (i == 21) {
                if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131689472, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131746874, null);
                    alertDialog$Builder.g(xo6.M0(2131746862, null), new pg8(this, (byte) 0));
                    alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                    alertDialog$Builder.o();
                }
            } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                Q1(0);
            } else if (i == 22 && iArr != null && iArr.length > 0 && iArr[0] == 0 && (b7cVar = this.v0) != null) {
                b7cVar.callOnClick();
            }
        } else if (i2 == 3 && i == 6) {
            Z1(false, this.I1, this.J1, this.K1, this.L1);
        }
    }

    @Override
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        ViewGroup viewGroup;
        super.onResume();
        a52 a52Var = this.V0;
        if (a52Var != null) {
            a52Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
            this.c0[0].requestFocus();
            cn.I3(this.c0[0]);
            cn.h3(new mg8(this, (byte) 0), 200L);
        }
        cn.Z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        try {
            ScrollView scrollView = this.f0;
            boolean z2 = false;
            if (scrollView != null) {
                cn.y3(scrollView, l8c.v0(null, l8c.m8, false));
            }
            int i = this.b;
            if (i != 2 && i != 1) {
                z = false;
            } else {
                z = true;
            }
            int v0 = l8c.v0(null, l8c.e6, false);
            int v02 = l8c.v0(null, l8c.f6, false);
            int v03 = l8c.v0(null, l8c.j7, false);
            if (z && (v0 != this.R1 || v02 != this.S1 || v03 != this.T1)) {
                z2 = true;
            }
            a2(this.c0, z, z2);
            a2(this.e0, z, z2);
            if (z2) {
                this.R1 = v0;
                this.S1 = v02;
                this.T1 = v03;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            cn.g3(new mg8(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    cn.I3(this.c0[0]);
                }
                if (this.R0 == 2) {
                    M1(false);
                }
            }
        } else if (i == 7) {
            if (z) {
                this.N1[this.M1].j();
            }
        } else if (i == 4) {
            if (z) {
                this.c0[0].requestFocus();
                cn.I3(this.c0[0]);
            }
        } else if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                cn.I3(this.c0[0]);
            }
        } else if (i != 2 && i != 1) {
        } else {
            d1();
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.U0 = bundle.getString("path");
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.U0;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final TLRPC.TL_secureValue t1(TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        String[] strArr;
        if (tL_secureRequiredType != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                TLRPC.TL_secureValue tL_secureValue = this.H.values.get(i);
                if (tL_secureRequiredType.type.getClass() == tL_secureValue.type.getClass()) {
                    if (z) {
                        if (!tL_secureRequiredType.selfie_required || (tL_secureValue.selfie instanceof TLRPC.TL_secureFile)) {
                            if (!tL_secureRequiredType.translation_required || !tL_secureValue.translation.isEmpty()) {
                                if (!v1(tL_secureRequiredType.type) || !tL_secureValue.files.isEmpty()) {
                                    if (!w1(tL_secureRequiredType.type) || (tL_secureValue.front_side instanceof TLRPC.TL_secureFile)) {
                                        TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
                                        if ((!(secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) && !(secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard)) || (tL_secureValue.reverse_side instanceof TLRPC.TL_secureFile)) {
                                            if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                                                if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                                                    strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                                                }
                                            } else {
                                                strArr = tL_secureRequiredType.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                                            }
                                            try {
                                                TLRPC.TL_secureData tL_secureData = tL_secureValue.data;
                                                JSONObject jSONObject = new JSONObject(i1(tL_secureData.data, j1(tL_secureData.secret, tL_secureData.data_hash), tL_secureValue.data.data_hash));
                                                for (int i2 = 0; i2 < strArr.length; i2++) {
                                                    if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                                        return null;
                                                    }
                                                }
                                            } catch (Throwable unused) {
                                                return null;
                                            }
                                        } else {
                                            return null;
                                        }
                                    } else {
                                        return null;
                                    }
                                } else {
                                    return null;
                                }
                            } else {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                    return tL_secureValue;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean u1(Class cls) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type.getClass() == cls) {
                return false;
            }
        }
        return true;
    }

    public final void x1(tga tgaVar, int i, uh8 uh8Var, String str) {
        String str2 = tgaVar.c;
        this.r1.remove(tgaVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(uh8Var);
        } else if (i == 4) {
            this.o1.remove(tgaVar);
            this.l0.removeView(uh8Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(uh8Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(uh8Var);
        } else {
            this.m1.remove(tgaVar);
            this.h0.removeView(uh8Var);
        }
        HashMap hashMap = this.B1;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.C1;
        if (hashMap2 != null) {
            hashMap2.remove(str);
        }
        e2(i);
        if (str2 != null) {
            HashMap hashMap3 = this.s1;
            if (hashMap3.remove(str2) != null) {
                if (hashMap3.isEmpty()) {
                    this.P.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                ok4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final void y1() {
        TLMethod_account_deleteSecureValue tLMethod_account_deleteSecureValue = new TLMethod_account_deleteSecureValue();
        for (int i = 0; i < this.H.values.size(); i++) {
            tLMethod_account_deleteSecureValue.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_deleteSecureValue, new qg8(this, (byte) 2));
    }

    public final void z1() {
        m31.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(hwc.h(this.currentAccount).d()));
    }

    public wh8(int i, TL_account.authorizationForm authorizationform, TL_account.Password password, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureValue tL_secureValue, TLRPC.TL_secureRequiredType tL_secureRequiredType2, TLRPC.TL_secureValue tL_secureValue2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        this.y = new int[3];
        this.o0 = new ArrayList();
        this.x0 = new boolean[3];
        this.y0 = true;
        this.Y0 = new ArrayList();
        this.Z0 = new HashMap();
        this.a1 = new HashMap();
        this.b1 = new HashMap();
        this.m1 = new ArrayList();
        this.o1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.t1 = new HashMap();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.y1 = new HashMap();
        this.z1 = new HashMap();
        this.C1 = new HashMap();
        this.H1 = new zg8(this);
        this.b = i;
        this.H = authorizationform;
        this.I = tL_secureRequiredType;
        if (tL_secureRequiredType != null) {
            this.y0 = tL_secureRequiredType.native_names;
        }
        this.L = tL_secureValue;
        this.J = tL_secureRequiredType2;
        this.M = tL_secureValue2;
        this.N = password;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new o6b[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        if (i == 5) {
            if (hwc.h(this.currentAccount).n0 != null && hwc.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = hwc.h(this.currentAccount).n0;
                this.T0 = hwc.h(this.currentAccount).o0;
            }
            TL_account.Password password2 = this.N;
            if (password2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.m0(password2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (yxa.e0 == null) {
                TLMethod_help_getPassportConfig tLMethod_help_getPassportConfig = new TLMethod_help_getPassportConfig();
                tLMethod_help_getPassportConfig.hash = yxa.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_help_getPassportConfig, new lj2((byte) 3));
            }
        }
    }
}
