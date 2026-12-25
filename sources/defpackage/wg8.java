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
public final class wg8 extends e implements r28 {
    public TextView A0;
    public HashMap A1;
    public u5c B0;
    public HashMap B1;
    public u5c C0;
    public final HashMap C1;
    public qua D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public dg8 F1;
    public TextView G0;
    public boolean G1;
    public TL_account.authorizationForm H;
    public TextView H0;
    public final zf8 H1;
    public final TLRPC.TL_secureRequiredType I;
    public TextView I0;
    public String I1;
    public TLRPC.TL_secureRequiredType J;
    public aa4 J0;
    public p18 J1;
    public ArrayList K;
    public m4c K0;
    public at4 K1;
    public final TLRPC.TL_secureValue L;
    public m4c L0;
    public dg8 L1;
    public final TLRPC.TL_secureValue M;
    public ImageView M0;
    public byte M1;
    public TL_account.Password N;
    public TextView N0;
    public final p5b[] N1;
    public TLRPC.TL_auth_sentCode O;
    public TextView O0;
    public ef O1;
    public t7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public s13 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public s13 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public u5c V;
    public y42 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public h4c Y;
    public final ArrayList Y0;
    public h4c Z;
    public final HashMap Z0;
    public String a;
    public h4c a0;
    public final HashMap a1;
    public final int b;
    public u5c b0;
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
    public wg8 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public tr5 n0;
    public ufa n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public qua p0;
    public ufa p1;
    public qua q0;
    public ufa q1;
    public final String r;
    public m4c r0;
    public final HashMap r1;
    public String s;
    public m4c s0;
    public final HashMap s1;
    public m4c t0;
    public final HashMap t1;
    public m4c u0;
    public final HashMap u1;
    public u5c v0;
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

    public wg8(int i, long j, String str, String str2, String str3, String str4, String str5, TL_account.authorizationForm authorizationform, TL_account.Password password) {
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
                    f8c.l(editTextBoldCursor, 30, d7c.A6, null);
                    if (z) {
                        f8c.l(editTextBoldCursor, 34, d7c.B6, null);
                        f8c.l(editTextBoldCursor, 35, d7c.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            f8c.F(editTextBoldCursor, d7c.e6, d7c.f6, d7c.j7, null);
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

    public static String o1(ufa ufaVar) {
        byte[] bArr;
        if (ufaVar != null) {
            TLRPC.TL_secureFile tL_secureFile = ufaVar.b;
            if (tL_secureFile != null && (bArr = tL_secureFile.file_hash) != null) {
                return Base64.encodeToString(bArr, 2);
            }
            byte[] bArr2 = ufaVar.f;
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
            return uo6.M0(2131754671, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
            return uo6.M0(2131754676, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
            return uo6.M0(2131754673, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
            return uo6.M0(2131754666, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
            return uo6.M0(2131754677, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
            return uo6.M0(2131754668, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
            return uo6.M0(2131754672, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
            return uo6.M0(2131754670, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
            return uo6.M0(2131754667, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            return uo6.M0(2131754669, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            return uo6.M0(2131754675, null);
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
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_auth_requestPasswordRecovery(), new qf8(this, (byte) 0), 10), this.classGuid);
        } else if (getParentActivity() == null) {
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            alertDialog$Builder.g(uo6.M0(2131745631, null), new pf8(this, (byte) 4));
            String M0 = uo6.M0(2131745632, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131745634, null);
            showDialog(efVar);
        }
    }

    public final void B1() {
        lrc lrcVar = new lrc(this.currentAccount, 0, this.N);
        lrcVar.b0 = true;
        presentFragment(lrcVar);
    }

    public final void C1(TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery) {
        TL_account.Password password = this.N;
        password.email_unconfirmed_pattern = tL_auth_passwordRecovery.email_pattern;
        presentFragment(new lrc(this.currentAccount, 4, password));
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
                vg8 vg8Var = (vg8) hashMap2.get(tL_secureRequiredType);
                if (vg8Var == null && (tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    vg8Var = (vg8) hashMap2.get(tL_secureRequiredType2);
                }
                cn.D3(vg8Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(tL_secureRequiredType.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                vg8 vg8Var2 = (vg8) hashMap2.get(tL_secureRequiredType);
                if (vg8Var2 == null && (tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    vg8Var2 = (vg8) hashMap2.get(tL_secureRequiredType3);
                }
                cn.D3(vg8Var2);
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
            ag8 ag8Var = (ag8) arrayList2.get(i5);
            TLRPC.TL_secureValue tL_secureValue = ag8Var.a;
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
                    if (ag8Var.b) {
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
                    if (ag8Var.c && !tL_secureValue.translation.isEmpty()) {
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
        pq2 l1 = l1(cn.k1(jSONObject9.toString()));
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
            rk4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_acceptAuthorization, new qf8(this, b)), this.classGuid);
    }

    public final void E1(java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.E1(java.lang.String, boolean):void");
    }

    public final void F1(ufa ufaVar, int i) {
        String str = ufaVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            ufa ufaVar2 = this.n1;
            if (ufaVar2 != null) {
                ug8 ug8Var = (ug8) hashMap.remove(ufaVar2);
                if (ug8Var != null) {
                    this.k0.removeView(ug8Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            ufa ufaVar3 = this.p1;
            if (ufaVar3 != null) {
                ug8 ug8Var2 = (ug8) hashMap.remove(ufaVar3);
                if (ug8Var2 != null) {
                    this.i0.removeView(ug8Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            ufa ufaVar4 = this.q1;
            if (ufaVar4 != null) {
                ug8 ug8Var3 = (ug8) hashMap.remove(ufaVar4);
                if (ug8Var3 != null) {
                    this.j0.removeView(ug8Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, ufaVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        mk4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(ufaVar, i);
        e2(i);
    }

    public final void G1(TLRPC.TL_error tL_error, String str, dg8 dg8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        if (tL_error == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", str);
            wg8 wg8Var = new wg8(7, this.H, this.N, this.I, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
            wg8Var.currentAccount = this.currentAccount;
            wg8Var.i1 = this.i1;
            wg8Var.g1 = this.g1;
            wg8Var.F1 = dg8Var;
            wg8Var.O = (TLRPC.TL_auth_sentCode) tLObject;
            presentFragment(wg8Var, true);
            return;
        }
        el.c0(this.currentAccount, tL_error, this, tLMethod_account_sendVerifyPhoneCode, str);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new qf8(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        ef efVar = this.O1;
        if (efVar == null) {
            return;
        }
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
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
        Utilities.e.b(new r47(this, z, obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (u1(TLRPC.TL_secureValueTypePhone.class)) {
            arrayList.add(uo6.M0(2131754669, null));
            arrayList2.add(TLRPC.TL_secureValueTypePhone.class);
        }
        if (u1(TLRPC.TL_secureValueTypeEmail.class)) {
            arrayList.add(uo6.M0(2131754675, null));
            arrayList2.add(TLRPC.TL_secureValueTypeEmail.class);
        }
        if (u1(TLRPC.TL_secureValueTypePersonalDetails.class)) {
            arrayList.add(uo6.M0(2131754674, null));
            arrayList2.add(TLRPC.TL_secureValueTypePersonalDetails.class);
        }
        if (u1(TLRPC.TL_secureValueTypePassport.class)) {
            arrayList.add(uo6.M0(2131754671, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassport.class);
        }
        if (u1(TLRPC.TL_secureValueTypeInternalPassport.class)) {
            arrayList.add(uo6.M0(2131754672, null));
            arrayList2.add(TLRPC.TL_secureValueTypeInternalPassport.class);
        }
        if (u1(TLRPC.TL_secureValueTypePassportRegistration.class)) {
            arrayList.add(uo6.M0(2131754670, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassportRegistration.class);
        }
        if (u1(TLRPC.TL_secureValueTypeTemporaryRegistration.class)) {
            arrayList.add(uo6.M0(2131754667, null));
            arrayList2.add(TLRPC.TL_secureValueTypeTemporaryRegistration.class);
        }
        if (u1(TLRPC.TL_secureValueTypeIdentityCard.class)) {
            arrayList.add(uo6.M0(2131754673, null));
            arrayList2.add(TLRPC.TL_secureValueTypeIdentityCard.class);
        }
        if (u1(TLRPC.TL_secureValueTypeDriverLicense.class)) {
            arrayList.add(uo6.M0(2131754676, null));
            arrayList2.add(TLRPC.TL_secureValueTypeDriverLicense.class);
        }
        if (u1(TLRPC.TL_secureValueTypeAddress.class)) {
            arrayList.add(uo6.M0(2131754678, null));
            arrayList2.add(TLRPC.TL_secureValueTypeAddress.class);
        }
        if (u1(TLRPC.TL_secureValueTypeUtilityBill.class)) {
            arrayList.add(uo6.M0(2131754666, null));
            arrayList2.add(TLRPC.TL_secureValueTypeUtilityBill.class);
        }
        if (u1(TLRPC.TL_secureValueTypeBankStatement.class)) {
            arrayList.add(uo6.M0(2131754677, null));
            arrayList2.add(TLRPC.TL_secureValueTypeBankStatement.class);
        }
        if (u1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            arrayList.add(uo6.M0(2131754668, null));
            arrayList2.add(TLRPC.TL_secureValueTypeRentalAgreement.class);
        }
        if (getParentActivity() != null && !arrayList.isEmpty()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131747061, null);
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
            X1(uo6.M0(2131689472, null), uo6.a0("PassportUploadMaxReached", null, 2131747016, uo6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        y42 y42Var = this.V0;
        byte b2 = this.W0;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        y42Var.b3 = z;
        if (b2 == 0) {
            size = arrayList.size();
        } else {
            if (b2 == 4) {
                size = this.o1.size();
            }
            y42Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        i = 20 - size;
        y42Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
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
            wg8 wg8Var = new wg8(i3, authorizationform, password, tL_secureRequiredType, t1, tL_secureRequiredType2, t12, hashMap8, hashMap3);
            wg8Var.F1 = new dg8(this, secureValueType2, z, i);
            wg8Var.currentAccount = this.currentAccount;
            wg8Var.i1 = this.i1;
            wg8Var.g1 = this.g1;
            wg8Var.c = this.c;
            wg8Var.A1 = hashMap6;
            wg8Var.z0 = z;
            wg8Var.B1 = hashMap2;
            wg8Var.K = arrayList;
            if (i3 == 4) {
                wg8Var.h1 = this.h1;
            }
            presentFragment(wg8Var);
        }
    }

    public final void Q0(final ufa ufaVar, final int i) {
        String M0;
        String str;
        String v;
        if (i == 1) {
            this.n1 = ufaVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(ufaVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = ufaVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = ufaVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(ufaVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final ug8 ug8Var = new ug8(this, getParentActivity());
        ug8Var.setTag(ufaVar);
        k3a L0 = d7c.L0(true);
        b8c M = f8c.M(d7c.X5);
        b8c M2 = f8c.M(d7c.c6);
        ug8Var.setBackground(L0);
        f8c.j(ug8Var, L0, M, M2, null);
        this.r1.put(ufaVar, ug8Var);
        String o1 = o1(ufaVar);
        if (i == 1) {
            M0 = uo6.M0(2131747028, null);
            this.k0.addView(ug8Var, eff.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = uo6.M0(2131753901, null);
            this.l0.addView(ug8Var, eff.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            TLRPC.SecureValueType secureValueType = this.J.type;
            if (!(secureValueType instanceof TLRPC.TL_secureValueTypePassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                M0 = uo6.M0(2131747133, null);
            } else {
                M0 = uo6.M0(2131747075, null);
            }
            this.i0.addView(ug8Var, eff.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = uo6.M0(2131747037, null);
            this.j0.addView(ug8Var, eff.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = uo6.M0(2131753901, null);
            this.h0.addView(ug8Var, eff.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = ug8Var.b;
        if (hashMap != null && (v = (String) hashMap.get(str)) != null) {
            f8c.X(textView, d7c.j7, null);
            this.C1.put(str, "");
        } else {
            v = uo6.v(ufaVar.b.date);
        }
        ug8Var.a.setText(M0);
        textView.setText(v);
        yg0 yg0Var = ug8Var.c;
        yg0Var.getClass();
        ?? obj = new Object();
        obj.h = ufaVar;
        yg0Var.l(obj, "48_48", null, null, null, null, 0, null);
        ug8Var.f = ufaVar;
        ug8Var.a(false);
        ug8Var.setOnClickListener(new lb(this, i, (byte) 4));
        final String str2 = str;
        ug8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                final wg8 wg8Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg8Var.getParentActivity());
                final byte b = i;
                ef efVar = alertDialog$Builder.a;
                if (b == 1) {
                    efVar.X = uo6.M0(2131747147, null);
                } else {
                    efVar.X = uo6.M0(2131747149, null);
                }
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                efVar.V = uo6.M0(2131689472, null);
                String M02 = uo6.M0(2131747396, null);
                final ug8 ug8Var2 = ug8Var;
                final ufa ufaVar2 = ufaVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new we() {
                    @Override
                    public final void y(ef efVar2, int i2) {
                        wg8Var.x1(ufaVar2, b, ug8Var2, str3);
                    }
                });
                wg8Var.showDialog(efVar);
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
                rk4.g(e, true);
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
        Q0(new ufa(new vfa(bArr3, bArr4), tL_secureFile, null, null, null), i);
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
        Utilities.e.b(new y47(this, arrayList, this.W0, z2));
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

    public final defpackage.vg8 T0(android.content.Context r28, org.telegram.tgnet.TLRPC.TL_secureRequiredType r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.T0(android.content.Context, org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.util.ArrayList, boolean, boolean):vg8");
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
                        editTextBoldCursor.setText(uo6.M0(2131747073, null));
                        break;
                    } else if ("female".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(uo6.M0(2131747134, null));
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
                    editTextBoldCursor.setText(uo6.M0(2131747059, null));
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
                    k31.r(parentActivity, Uri.parse(str + "&tg_passport=success"), true, true);
                } else if (!this.j1 && (i2 == 5 || i2 == 0)) {
                    Activity parentActivity2 = getParentActivity();
                    k31.r(parentActivity2, Uri.parse(str + "&tg_passport=cancel"), true, true);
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
        p5b[] p5bVarArr = this.N1;
        p5b p5bVar = p5bVarArr[b];
        p5b p5bVar2 = p5bVarArr[i];
        this.M1 = i;
        p5bVar2.m(bundle, false);
        p5bVar2.j();
        if (z) {
            Point point = cn.q;
            p5bVar2.setTranslationX(point.x);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(p5bVar, "translationX", -point.x), ObjectAnimator.ofFloat(p5bVar2, "translationX", 0.0f));
            animatorSet.addListener(new fg8((Object) p5bVar2, (View) p5bVar, (byte) 0));
            animatorSet.start();
            return;
        }
        p5bVar2.setTranslationX(0.0f);
        p5bVar2.setVisibility(0);
        if (p5bVar != p5bVar2) {
            p5bVar.setVisibility(8);
        }
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str != null && !str.equals(n1())) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(uo6.M0(2131747145, null), new pf8(this, (byte) 1));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                String M0 = uo6.M0(2131751328, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131747144, null);
                showDialog(efVar);
            }
            return true;
        }
        return false;
    }

    public final void W1(org.telegram.tgnet.TLRPC.TL_secureRequiredType r31, java.lang.String r32, java.lang.String r33, org.telegram.tgnet.TLRPC.TL_secureRequiredType r34, java.lang.String r35, boolean r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.W1(org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.lang.String, boolean, int):void");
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
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = str;
        efVar.X = str2;
        showDialog(efVar);
    }

    public final boolean Y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.Y0():boolean");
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
                s13 s13Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(s13Var, property4, 0.1f);
                s13 s13Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(s13Var2, property5, 0.1f);
                s13 s13Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(s13Var3, property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property6, 1.0f));
            }
            this.Q.addListener(new eg8(this, z2, (byte) 0));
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
                s13 s13Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(s13Var4, property10, 0.1f);
                s13 s13Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(s13Var5, property11, 0.1f);
                s13 s13Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(s13Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.S, property10, 1.0f), ObjectAnimator.ofFloat(this.S, property11, 1.0f), ObjectAnimator.ofFloat(this.S, property12, 1.0f));
            }
            this.Q.addListener(new eg8(this, z2, (byte) 1));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        String str;
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str2 = (String) this.c1.get(this.w);
            String str3 = (String) xwa.n().get(this.w);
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
                    f8c.Z(this.q0, getParentActivity(), 2131231238, d7c.V6);
                }
                this.u0.setText(uo6.a0("PassportNativeInfo", null, 2131747063, str2));
                if (str3 != null) {
                    str = uo6.K0("PassportLanguage_".concat(str3));
                } else {
                    str = null;
                }
                tr5 tr5Var = this.n0;
                if (str != null) {
                    tr5Var.setText(uo6.a0("PassportNativeHeaderLang", null, 2131747064, str));
                } else {
                    tr5Var.setText(uo6.M0(2131747065, null));
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                                if (str != null) {
                                    editTextBoldCursorArr2[i4].setHintText(uo6.M0(2131747023, null));
                                } else {
                                    editTextBoldCursorArr2[i4].setHintText(uo6.a0("PassportSurnameCountry", null, 2131747022, str2));
                                }
                            }
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                            if (str != null) {
                                editTextBoldCursorArr3[i4].setHintText(uo6.M0(2131747072, null));
                            } else {
                                editTextBoldCursorArr3[i4].setHintText(uo6.a0("PassportMidnameCountry", null, 2131747071, str2));
                            }
                        }
                    } else {
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                        if (str != null) {
                            editTextBoldCursorArr4[i4].setHintText(uo6.M0(2131747069, null));
                        } else {
                            editTextBoldCursorArr4[i4].setHintText(uo6.a0("PassportNameCountry", null, 2131747067, str2));
                        }
                    }
                }
                if (z) {
                    cn.g3(new mf8(this, (byte) 2));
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
                    f8c.Z(this.q0, getParentActivity(), 2131231238, d7c.V6);
                } else {
                    f8c.Z(this.q0, getParentActivity(), 2131231239, d7c.V6);
                }
            }
        }
    }

    public final void Z1(boolean z, String str, p18 p18Var, at4 at4Var, dg8 dg8Var) {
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
                        alertDialog$Builder.a.V = uo6.M0(2131689472, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        String M0 = uo6.M0(2131754228, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = M0;
                        this.P1 = showDialog(efVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = at4Var;
                    this.J1 = p18Var;
                    this.L1 = dg8Var;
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
            boolean z5 = e41.a;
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
                rk4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_sendVerifyPhoneCode, new vw0((Object) this, str, (Object) dg8Var, (Object) tLMethod_account_sendVerifyPhoneCode, (byte) 13), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.y7));
        hashSet.add(Integer.valueOf(d7c.x7));
        hashSet.add(Integer.valueOf(d7c.vi));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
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
                spannableStringBuilder.setSpan(new dx4(d7c.j7, null), 0, spannableStringBuilder.length(), 33);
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
            aVar.setTitle(uo6.M0(2131747057, null));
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
            rk4.g(e, true);
        }
        m4c m4cVar = new m4c(context);
        this.t0 = m4cVar;
        int i = d7c.V6;
        f8c.Z(m4cVar, context, 2131231240, i);
        this.t0.setPadding(0, cn.M(7.0f), 0, 0);
        this.g0.addView(this.t0, eff.o(-1, -2));
        b1(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.J;
        if (tL_secureRequiredType != null) {
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                this.actionBar.setTitle(uo6.M0(2131754668, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
                this.actionBar.setTitle(uo6.M0(2131754677, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                this.actionBar.setTitle(uo6.M0(2131754666, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                this.actionBar.setTitle(uo6.M0(2131754670, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                this.actionBar.setTitle(uo6.M0(2131754667, null));
            }
            tr5 tr5Var = new tr5(context);
            this.n0 = tr5Var;
            tr5Var.setText(uo6.M0(2131747141, null));
            tr5 tr5Var2 = this.n0;
            int i2 = d7c.X5;
            f8c.h(i2, null, tr5Var2);
            j = 0;
            this.g0.addView(this.n0, eff.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, eff.o(-1, -2));
            u5c u5cVar = new u5c(context);
            this.V = u5cVar;
            k3a L0 = d7c.L0(true);
            b8c M = f8c.M(i2);
            int i3 = d7c.c6;
            b8c M2 = f8c.M(i3);
            u5cVar.setBackground(L0);
            f8c.j(u5cVar, L0, M, M2, null);
            this.g0.addView(this.V, eff.o(-1, -2));
            this.V.setOnClickListener(new nf8(this, (byte) 7));
            m4c m4cVar2 = new m4c(context);
            this.r0 = m4cVar2;
            f8c.Z(m4cVar2, context, 2131231238, i);
            if (this.c != 0) {
                String M0 = uo6.M0(2131747192, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                TLRPC.SecureValueType secureValueType2 = this.J.type;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                    String M02 = uo6.M0(2131747190, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                    String M03 = uo6.M0(2131747186, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                    String M04 = uo6.M0(2131747176, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                    String M05 = uo6.M0(2131747174, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                    String M06 = uo6.M0(2131747188, null);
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
                    spannableStringBuilder.setSpan(new dx4(d7c.j7, null), 0, str5.length(), 33);
                    hashMap2.put("files_all", "");
                    str4 = spannableStringBuilder;
                }
            }
            this.r0.setText(str4);
            this.g0.addView(this.r0, eff.o(-1, -2));
            if (this.J.translation_required) {
                tr5 tr5Var3 = new tr5(context);
                this.n0 = tr5Var3;
                tr5Var3.setText(uo6.M0(2131747020, null));
                f8c.h(i2, null, this.n0);
                this.g0.addView(this.n0, eff.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, eff.o(-1, -2));
                u5c u5cVar2 = new u5c(context);
                this.b0 = u5cVar2;
                k3a L02 = d7c.L0(true);
                b8c M3 = f8c.M(i2);
                b8c M4 = f8c.M(i3);
                u5cVar2.setBackground(L02);
                f8c.j(u5cVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, eff.o(-1, -2));
                this.b0.setOnClickListener(new nf8(this, (byte) 8));
                m4c m4cVar3 = new m4c(context);
                this.s0 = m4cVar3;
                f8c.Z(m4cVar3, context, 2131231238, i);
                if (this.c != 0) {
                    String M07 = uo6.M0(2131747168, null);
                    this.E1 = M07;
                    str3 = M07;
                } else {
                    TLRPC.SecureValueType secureValueType3 = this.J.type;
                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                        String M08 = uo6.M0(2131747173, null);
                        this.E1 = M08;
                        str3 = M08;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                        String M09 = uo6.M0(2131747171, null);
                        this.E1 = M09;
                        str3 = M09;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                        String M010 = uo6.M0(2131747170, null);
                        this.E1 = M010;
                        str3 = M010;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                        String M011 = uo6.M0(2131747169, null);
                        this.E1 = M011;
                        str3 = M011;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                        String M012 = uo6.M0(2131747172, null);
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
                        spannableStringBuilder2.setSpan(new dx4(d7c.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, eff.o(-1, -2));
            }
        } else {
            j = 0;
            this.actionBar.setTitle(uo6.M0(2131747167, null));
        }
        tr5 tr5Var4 = new tr5(context);
        this.n0 = tr5Var4;
        tr5Var4.setText(uo6.M0(2131747166, null));
        f8c.h(d7c.X5, null, this.n0);
        this.g0.addView(this.n0, eff.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        for (int i4 = 0; i4 < 6; i4++) {
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            vf8 vf8Var = new vf8(context, editTextBoldCursor, (byte) 0);
            vf8Var.setWillNotDraw(false);
            this.g0.addView(vf8Var, eff.o(-1, -2));
            int i5 = d7c.X5;
            f8c.h(i5, null, vf8Var);
            int i6 = 5;
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                f8c.h(i5, null, view);
                this.g0.addView(this.W, eff.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                vf8Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            f8c.A(this.c0[i4], d7c.B6, null);
            f8c.z(this.c0[i4], d7c.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i7 = d7c.A6;
            f8c.X(editTextBoldCursor2, i7, null);
            this.c0[i4].setBackgroundDrawable(null);
            f8c.v(this.c0[i4], i7, null);
            this.c0[i4].setCursorSize(cn.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            f8c.F(this.c0[i4], d7c.e6, d7c.f6, d7c.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new of8(this, (byte) 2));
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
                                    this.c0[i4].setHintText(uo6.M0(2131747159, null));
                                    str = "country_code";
                                }
                            } else {
                                this.c0[i4].setHintText(uo6.M0(2131747026, null));
                                str = "state";
                            }
                        } else {
                            this.c0[i4].setHintText(uo6.M0(2131747160, null));
                            str = "city";
                        }
                    } else {
                        this.c0[i4].setHintText(uo6.M0(2131747045, null));
                        str = "post_code";
                    }
                } else {
                    this.c0[i4].setHintText(uo6.M0(2131747024, null));
                    str = "street_line2";
                }
            } else {
                this.c0[i4].setHintText(uo6.M0(2131747025, null));
                str = "street_line1";
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new wf8(this, editTextBoldCursor, str));
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                editTextBoldCursorArr2[i4].addTextChangedListener(new xf8(this, editTextBoldCursor, str, (byte) 0));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.c0[i4];
            if (!uo6.a0) {
                i6 = 3;
            }
            editTextBoldCursor4.setGravity(i6 | 16);
            vf8Var.addView(this.c0[i4], eff.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new lf8(this, (byte) 4));
        }
        qua quaVar = new qua(context, (hd9) null);
        this.p0 = quaVar;
        this.g0.addView(quaVar, eff.o(-1, -2));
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
            qua quaVar2 = this.p0;
            int i9 = d7c.V6;
            f8c.Z(quaVar2, context, 2131231238, i9);
            u5c u5cVar3 = new u5c(context);
            f8c.X(u5cVar3.getTextView(), d7c.j7, null);
            k3a L03 = d7c.L0(true);
            b8c M5 = f8c.M(d7c.X5);
            b8c M6 = f8c.M(d7c.c6);
            u5cVar3.setBackground(L03);
            f8c.j(u5cVar3, L03, M5, M6, null);
            if (this.J == null) {
                u5cVar3.b(uo6.M0(2131747152, null), false);
            } else {
                u5cVar3.b(uo6.M0(2131747157, null), false);
            }
            this.g0.addView(u5cVar3, eff.o(-1, -2));
            u5cVar3.setOnClickListener(new nf8(this, (byte) 9));
            qua quaVar3 = new qua(context, (hd9) null);
            this.p0 = quaVar3;
            f8c.Z(quaVar3, context, 2131231239, i9);
            this.g0.addView(this.p0, eff.o(-1, -2));
        } else {
            qua quaVar4 = this.p0;
            int i10 = d7c.V6;
            f8c.Z(quaVar4, context, 2131231239, i10);
            if (this.z0 && this.J != null) {
                f8c.Z(this.r0, context, 2131231239, i10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        if (getParentActivity() != null && this.V0 == null) {
            y42 y42Var = new y42(getParentActivity(), this, false, false);
            this.V0 = y42Var;
            y42Var.g3 = new sp4(this, (byte) 27);
        }
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            TL_account.Password password = this.N;
            if (password != null && this.R0 == 0) {
                boolean z = password.has_password;
                m4c m4cVar = this.K0;
                if (!z) {
                    m4cVar.setVisibility(0);
                    this.M0.setVisibility(0);
                    this.N0.setVisibility(0);
                    this.O0.setVisibility(0);
                    this.P0.setVisibility(8);
                    this.d0[0].setVisibility(8);
                    this.P.setVisibility(8);
                    this.Q0.setVisibility(8);
                    this.L0.setVisibility(8);
                    this.K0.setLayoutParams(eff.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                    this.J0.setVisibility(8);
                    return;
                }
                m4cVar.setVisibility(0);
                this.M0.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.J0.setVisibility(8);
                this.P0.setVisibility(0);
                this.d0[0].setVisibility(0);
                this.P.setVisibility(0);
                this.Q0.setVisibility(0);
                this.L0.setVisibility(0);
                this.K0.setLayoutParams(eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                if (this.c0 != null) {
                    TL_account.Password password2 = this.N;
                    if (password2 != null && !TextUtils.isEmpty(password2.hint)) {
                        this.c0[0].setHint(this.N.hint);
                        return;
                    } else {
                        this.c0[0].setHint(uo6.M0(2131748365, null));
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
        ug8 ug8Var;
        t7 t7Var;
        if (i == v28.W1) {
            String str = (String) objArr[0];
            HashMap hashMap = this.s1;
            ufa ufaVar = (ufa) hashMap.get(str);
            if (ufaVar != null) {
                ufaVar.d = (TLRPC.TL_inputFile) objArr[1];
                hashMap.remove(str);
                if (hashMap.isEmpty() && (t7Var = this.P) != null) {
                    t7Var.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                HashMap hashMap2 = this.r1;
                if (hashMap2 != null && (ug8Var = (ug8) hashMap2.get(ufaVar)) != null) {
                    ug8Var.a(true);
                }
                HashMap hashMap3 = this.C1;
                if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                    hashMap3.remove("error_document_all");
                    b1(false);
                }
                byte b = ufaVar.i;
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
        } else if (i != v28.X1 && i == v28.r0) {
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
        y42 y42Var = this.V0;
        if (y42Var != null && this.visibleDialog == y42Var) {
            y42Var.s1.q0(false);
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
        alertDialog$Builder.j(uo6.M0(2131747396, null), new tu6(this, zArr, (byte) 16));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        String M0 = uo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        boolean z = this.z0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.I;
        if (z && this.J == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeAddress)) {
            efVar.X = uo6.M0(2131747158, null);
        } else if (z && this.J == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            efVar.X = uo6.M0(2131747151, null);
        } else {
            efVar.X = uo6.M0(2131747155, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            hl2 hl2Var = new hl2(getParentActivity(), 1);
            k3a L0 = d7c.L0(false);
            b8c M3 = f8c.M(d7c.c6);
            hl2Var.setBackground(L0);
            f8c.j(hl2Var, L0, null, M3, null);
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                hl2Var.e(uo6.M0(2131747156, null), "", true, false, false);
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                hl2Var.e(uo6.M0(2131747154, null), "", true, false, false);
            }
            if (uo6.a0) {
                M = cn.M(16.0f);
            } else {
                M = cn.M(8.0f);
            }
            if (uo6.a0) {
                M2 = cn.M(8.0f);
            } else {
                M2 = cn.M(16.0f);
            }
            hl2Var.setPadding(M, 0, M2, 0);
            frameLayout.addView(hl2Var, eff.e(-1, 48, 51));
            hl2Var.setOnClickListener(new zf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(efVar);
    }

    public final void e2(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.e2(int):void");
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
            rk4.g(e, true);
        }
        m4c m4cVar = new m4c(context);
        this.t0 = m4cVar;
        int i5 = d7c.V6;
        f8c.Z(m4cVar, context, 2131231240, i5);
        this.t0.setPadding(0, cn.M(7.0f), 0, 0);
        int i6 = -1;
        this.g0.addView(this.t0, eff.o(-1, -2));
        b1(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.J;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.I;
        z6c z6cVar = null;
        if (tL_secureRequiredType != null) {
            tr5 tr5Var = new tr5(context);
            this.n0 = tr5Var;
            if (this.z0) {
                tr5Var.setText(uo6.M0(2131747141, null));
            } else {
                tr5Var.setText(uo6.M0(2131747040, null));
            }
            tr5 tr5Var2 = this.n0;
            i = d7c.X5;
            f8c.h(i, null, tr5Var2);
            this.g0.addView(this.n0, eff.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, eff.o(-1, -2));
            h4c h4cVar = new h4c(context);
            this.Y = h4cVar;
            k3a L0 = d7c.L0(true);
            b8c M = f8c.M(i);
            int i7 = d7c.c6;
            b8c M2 = f8c.M(i7);
            h4cVar.setBackground(L0);
            f8c.j(h4cVar, L0, M, M2, null);
            this.g0.addView(this.Y, eff.o(-1, -2));
            this.Y.setOnClickListener(new nf8(this, (byte) 0));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, eff.o(-1, -2));
            boolean z = this.J.selfie_required;
            h4c h4cVar2 = new h4c(context);
            this.Z = h4cVar2;
            k3a L02 = d7c.L0(true);
            b8c M3 = f8c.M(i);
            b8c M4 = f8c.M(i7);
            h4cVar2.setBackground(L02);
            f8c.j(h4cVar2, L02, M3, M4, null);
            this.Z.a(uo6.M0(2131747037, null), uo6.M0(2131747036, null), z);
            this.g0.addView(this.Z, eff.o(-1, -2));
            this.Z.setOnClickListener(new nf8(this, (byte) 2));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, eff.o(-1, -2));
                h4c h4cVar3 = new h4c(context);
                this.a0 = h4cVar3;
                k3a L03 = d7c.L0(true);
                b8c M5 = f8c.M(i);
                b8c M6 = f8c.M(i7);
                h4cVar3.setBackground(L03);
                f8c.j(h4cVar3, L03, M5, M6, null);
                this.a0.a(uo6.M0(2131747028, null), uo6.M0(2131747027, null), tL_secureRequiredType2.translation_required);
                this.g0.addView(this.a0, eff.o(-1, -2));
                this.a0.setOnClickListener(new nf8(this, (byte) 3));
            }
            m4c m4cVar2 = new m4c(context);
            this.r0 = m4cVar2;
            f8c.Z(m4cVar2, context, 2131231238, i5);
            this.r0.setText(uo6.M0(2131747054, null));
            this.g0.addView(this.r0, eff.o(-1, -2));
            if (this.J.translation_required) {
                tr5 tr5Var3 = new tr5(context);
                this.n0 = tr5Var3;
                tr5Var3.setText(uo6.M0(2131747020, null));
                f8c.h(i, null, this.n0);
                this.g0.addView(this.n0, eff.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, eff.o(-1, -2));
                u5c u5cVar = new u5c(context);
                this.b0 = u5cVar;
                k3a L04 = d7c.L0(true);
                b8c M7 = f8c.M(i);
                b8c M8 = f8c.M(i7);
                u5cVar.setBackground(L04);
                f8c.j(u5cVar, L04, M7, M8, null);
                this.g0.addView(this.b0, eff.o(-1, -2));
                this.b0.setOnClickListener(new nf8(this, (byte) 4));
                m4c m4cVar3 = new m4c(context);
                this.s0 = m4cVar3;
                f8c.Z(m4cVar3, context, 2131231238, i5);
                if (this.c != 0) {
                    String M0 = uo6.M0(2131747168, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    TLRPC.SecureValueType secureValueType = this.J.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
                        String M02 = uo6.M0(2131747178, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                        String M03 = uo6.M0(2131747181, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                        String M04 = uo6.M0(2131747183, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                        String M05 = uo6.M0(2131747184, null);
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
                        spannableStringBuilder.setSpan(new dx4(d7c.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, eff.o(-1, -2));
            }
        } else {
            u5c u5cVar2 = new u5c(context);
            this.v0 = u5cVar2;
            k3a L05 = d7c.L0(true);
            i = d7c.X5;
            b8c M9 = f8c.M(i);
            b8c M10 = f8c.M(d7c.c6);
            u5cVar2.setBackground(L05);
            f8c.j(u5cVar2, L05, M9, M10, null);
            this.v0.b(uo6.M0(2131747035, null), false);
            this.g0.addView(this.v0, eff.o(-1, -2));
            this.v0.setOnClickListener(new nf8(this, (byte) 5));
            m4c m4cVar4 = new m4c(context);
            this.r0 = m4cVar4;
            f8c.Z(m4cVar4, context, 2131231238, i5);
            this.r0.setText(uo6.M0(2131747034, null));
            this.g0.addView(this.r0, eff.o(-1, -2));
        }
        tr5 tr5Var4 = new tr5(context);
        this.n0 = tr5Var4;
        if (this.z0) {
            tr5Var4.setText(uo6.M0(2131747143, null));
        } else {
            tr5Var4.setText(uo6.M0(2131747057, null));
        }
        f8c.h(i, null, this.n0);
        this.g0.addView(this.n0, eff.o(-1, -2));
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
                vf8 vf8Var = new vf8(context, editTextBoldCursor, (byte) 1);
                vf8Var.setWillNotDraw(false);
                this.g0.addView(vf8Var, eff.o(i6, 64));
                int i10 = d7c.X5;
                f8c.h(i10, z6cVar, vf8Var);
                if (i9 == i2 - 1) {
                    View view = new View(context);
                    this.W = view;
                    f8c.h(i10, z6cVar, view);
                    this.g0.addView(this.W, eff.o(i6, 6));
                }
                if (this.z0 && this.J != null && i9 < i8) {
                    vf8Var.setVisibility(8);
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                this.c0[i9].setTag(Integer.valueOf(i9));
                this.c0[i9].setSupportRtlHint(true);
                this.c0[i9].setTextSize(1, 16.0f);
                f8c.A(this.c0[i9], d7c.B6, null);
                EditTextBoldCursor editTextBoldCursor2 = this.c0[i9];
                int i11 = d7c.A6;
                f8c.X(editTextBoldCursor2, i11, null);
                f8c.z(this.c0[i9], d7c.F6, null);
                this.c0[i9].setTransformHintToHeader(true);
                this.c0[i9].setBackgroundDrawable(null);
                f8c.v(this.c0[i9], i11, null);
                this.c0[i9].setCursorSize(cn.M(20.0f));
                this.c0[i9].setCursorWidth(1.5f);
                f8c.F(this.c0[i9], d7c.e6, d7c.f6, d7c.j7, null);
                if (i9 != 5 && i9 != 6) {
                    if (i9 != 3 && i9 != 8) {
                        EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                        if (i9 == 4) {
                            editTextBoldCursorArr[i9].setOnTouchListener(new of8(this, (byte) 1));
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
                    this.c0[i9].setOnTouchListener(new of8(this, (byte) 0));
                    this.c0[i9].setInputType(0);
                }
                HashMap hashMap3 = this.x1;
                switch (i9) {
                    case 0:
                        boolean z2 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                        if (z2) {
                            editTextBoldCursorArr2[i9].setHintText(uo6.M0(2131747066, null));
                        } else {
                            editTextBoldCursorArr2[i9].setHintText(uo6.M0(2131747069, null));
                        }
                        str2 = "first_name";
                        break;
                    case 1:
                        boolean z3 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                        if (z3) {
                            editTextBoldCursorArr3[i9].setHintText(uo6.M0(2131747070, null));
                        } else {
                            editTextBoldCursorArr3[i9].setHintText(uo6.M0(2131747072, null));
                        }
                        str2 = "middle_name";
                        break;
                    case 2:
                        boolean z4 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                        if (z4) {
                            editTextBoldCursorArr4[i9].setHintText(uo6.M0(2131747021, null));
                        } else {
                            editTextBoldCursorArr4[i9].setHintText(uo6.M0(2131747023, null));
                        }
                        str2 = "last_name";
                        break;
                    case 3:
                        this.c0[i9].setHintText(uo6.M0(2131747162, null));
                        str2 = "birth_date";
                        break;
                    case 4:
                        this.c0[i9].setHintText(uo6.M0(2131747131, null));
                        str2 = "gender";
                        break;
                    case 5:
                        this.c0[i9].setHintText(uo6.M0(2131747161, null));
                        str2 = "country_code";
                        break;
                    case 6:
                        this.c0[i9].setHintText(uo6.M0(2131747039, null));
                        str2 = "residence_country_code";
                        break;
                    case 7:
                        this.c0[i9].setHintText(uo6.M0(2131747142, null));
                        str3 = "document_no";
                        str2 = str3;
                        hashMap2 = hashMap3;
                        break;
                    case 8:
                        this.c0[i9].setHintText(uo6.M0(2131747135, null));
                        str3 = "expiry_date";
                        str2 = str3;
                        hashMap2 = hashMap3;
                        break;
                    default:
                        i9++;
                        i8 = 7;
                        i6 = -1;
                        z6cVar = null;
                }
                U1(hashMap2, this.c0[i9], str2);
                EditTextBoldCursor editTextBoldCursor3 = this.c0[i9];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                if (i9 != 0 && i9 != 2 && i9 != 1) {
                    this.c0[i9].addTextChangedListener(new yf8(this, editTextBoldCursor, str2, hashMap2));
                } else {
                    this.c0[i9].addTextChangedListener(new xf8(this, editTextBoldCursor, str2, (byte) 1));
                }
                this.c0[i9].setPadding(0, 0, 0, 0);
                EditTextBoldCursor editTextBoldCursor4 = this.c0[i9];
                if (uo6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                editTextBoldCursor4.setGravity(i4 | 16);
                vf8Var.addView(this.c0[i9], eff.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                this.c0[i9].setOnEditorActionListener(new lf8(this, (byte) 1));
                i9++;
                i8 = 7;
                i6 = -1;
                z6cVar = null;
            } else {
                qua quaVar = new qua(context, (hd9) null);
                this.q0 = quaVar;
                this.g0.addView(quaVar, eff.o(-1, -2));
                tr5 tr5Var5 = new tr5(context);
                this.n0 = tr5Var5;
                f8c.h(d7c.X5, null, tr5Var5);
                this.g0.addView(this.n0, eff.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
                    this.e0[i12] = editTextBoldCursor5;
                    vf8 vf8Var2 = new vf8(context, editTextBoldCursor5, (byte) 2);
                    vf8Var2.setWillNotDraw(false);
                    this.g0.addView(vf8Var2, eff.o(-1, 64));
                    int i14 = d7c.X5;
                    f8c.h(i14, null, vf8Var2);
                    if (i12 == 2) {
                        View view3 = new View(context);
                        this.X = view3;
                        f8c.h(i14, null, view3);
                        this.g0.addView(this.X, eff.o(-1, 6));
                    }
                    this.e0[i12].setTag(Integer.valueOf(i12));
                    this.e0[i12].setSupportRtlHint(true);
                    this.e0[i12].setTextSize(1, 16.0f);
                    f8c.A(this.e0[i12], d7c.B6, null);
                    EditTextBoldCursor editTextBoldCursor6 = this.e0[i12];
                    int i15 = d7c.A6;
                    f8c.X(editTextBoldCursor6, i15, null);
                    f8c.z(this.e0[i12], d7c.F6, null);
                    this.e0[i12].setTransformHintToHeader(true);
                    this.e0[i12].setBackgroundDrawable(null);
                    f8c.v(this.e0[i12], i15, null);
                    this.e0[i12].setCursorSize(cn.M(20.0f));
                    this.e0[i12].setCursorWidth(1.5f);
                    f8c.F(this.e0[i12], d7c.e6, d7c.f6, d7c.j7, null);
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
                        this.e0[i12].addTextChangedListener(new xf8(this, editTextBoldCursor5, str, (byte) 2));
                    }
                    this.e0[i12].setPadding(0, 0, 0, 0);
                    EditTextBoldCursor editTextBoldCursor8 = this.e0[i12];
                    if (uo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    editTextBoldCursor8.setGravity(i3 | 16);
                    vf8Var2.addView(this.e0[i12], eff.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i12].setOnEditorActionListener(new lf8(this, (byte) 2));
                    i12++;
                }
                m4c m4cVar5 = new m4c(context);
                this.u0 = m4cVar5;
                this.g0.addView(m4cVar5, eff.o(-1, -2));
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
                    u5c u5cVar3 = new u5c(context);
                    f8c.X(u5cVar3.getTextView(), d7c.j7, null);
                    k3a L06 = d7c.L0(true);
                    b8c M11 = f8c.M(d7c.X5);
                    b8c M12 = f8c.M(d7c.c6);
                    u5cVar3.setBackground(L06);
                    f8c.j(u5cVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        u5cVar3.b(uo6.M0(2131747152, null), false);
                    } else {
                        u5cVar3.b(uo6.M0(2131747157, null), false);
                    }
                    this.g0.addView(u5cVar3, eff.o(-1, -2));
                    u5cVar3.setOnClickListener(new nf8(this, (byte) 1));
                    m4c m4cVar6 = this.u0;
                    int i17 = d7c.V6;
                    f8c.Z(m4cVar6, context, 2131231238, i17);
                    qua quaVar2 = new qua(context, (hd9) null);
                    this.p0 = quaVar2;
                    f8c.Z(quaVar2, context, 2131231239, i17);
                    this.g0.addView(this.p0, eff.o(-1, -2));
                } else {
                    f8c.Z(this.u0, context, 2131231239, d7c.V6);
                }
                b2();
                Z0(false);
                return;
            }
        }
    }

    public final void g1(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg8.g1(android.content.Context):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new h8c((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X6));
            i2++;
        }
        for (Map.Entry entry : this.r1.entrySet()) {
            arrayList.add(new h8c((ug8) entry.getValue(), 268435456, new Class[]{ug8.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        }
        int i3 = d7c.X5;
        arrayList.add(new h8c(this.g0, 268435456, new Class[]{h4c.class}, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.g0, 268435456, new Class[]{u5c.class}, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.g0, 268435456, new Class[]{vg8.class}, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new h8c((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
                arrayList.add(new h8c(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
                arrayList.add(new h8c(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
                arrayList.add(new h8c(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
                arrayList.add(new h8c(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.j7));
                i4++;
            }
        } else {
            arrayList.add(new h8c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
            arrayList.add(new h8c((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
            arrayList.add(new h8c((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
            arrayList.add(new h8c((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
            arrayList.add(new h8c((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
            arrayList.add(new h8c((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new h8c((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
                arrayList.add(new h8c(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
                arrayList.add(new h8c(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.e6));
                arrayList.add(new h8c(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f6));
                arrayList.add(new h8c(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.j7));
                i++;
            }
        }
        arrayList.add(new h8c(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ai));
        arrayList.add(new h8c(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(uo6.M0(2131747053, null));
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
            rk4.g(e, true);
        }
        Collections.sort(this.Y0, new wa((byte) 9));
        String str3 = yuc.h(this.currentAccount).f().phone;
        u5c u5cVar = new u5c(context);
        f8c.X(u5cVar.getTextView(), d7c.k6, null);
        k3a L0 = d7c.L0(true);
        int i = d7c.X5;
        b8c M = f8c.M(i);
        b8c M2 = f8c.M(d7c.c6);
        u5cVar.setBackground(L0);
        f8c.j(u5cVar, L0, M, M2, null);
        u5cVar.b(uo6.a0("PassportPhoneUseSame", null, 2131747049, an8.g().f("+" + str3)), false);
        this.g0.addView(u5cVar, eff.o(-1, -2));
        u5cVar.setOnClickListener(new nf8(this, (byte) 16));
        m4c m4cVar = new m4c(context);
        this.r0 = m4cVar;
        f8c.Z(m4cVar, context, 2131231239, d7c.V6);
        this.r0.setText(uo6.M0(2131747047, null));
        this.g0.addView(this.r0, eff.o(-1, -2));
        tr5 tr5Var = new tr5(context);
        this.n0 = tr5Var;
        tr5Var.setText(uo6.M0(2131747050, null));
        f8c.h(i, null, this.n0);
        this.g0.addView(this.n0, eff.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new ns5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = hd9.j(context, 0);
                this.g0.addView(frameLayout, eff.o(-1, 50));
                f8c.h(d7c.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, eff.o(-1, 50));
                f8c.h(d7c.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            f8c.D(this.c0[i2], d7c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = d7c.A6;
            f8c.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            f8c.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(cn.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new of8(this, (byte) 3));
                this.c0[i2].setText(uo6.M0(2131752057, null));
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
                f8c.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, eff.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(cn.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], eff.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new ig8(this, (byte) 1));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(uo6.M0(2131746937, null));
                    frameLayout.addView(this.c0[i2], eff.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new oo2(this, (byte) 3));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, cn.M(6.0f));
                    EditTextBoldCursor editTextBoldCursor3 = this.c0[i2];
                    if (!uo6.a0) {
                        i4 = 3;
                    }
                    editTextBoldCursor3.setGravity(i4);
                    frameLayout.addView(this.c0[i2], eff.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new lf8(this, (byte) 0));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new y6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                f8c.h(d7c.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            m4c m4cVar2 = new m4c(context);
            this.r0 = m4cVar2;
            f8c.Z(m4cVar2, context, 2131231239, d7c.V6);
            this.r0.setText(uo6.M0(2131747051, null));
            this.g0.addView(this.r0, eff.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        m4c m4cVar22 = new m4c(context);
        this.r0 = m4cVar22;
        f8c.Z(m4cVar22, context, 2131231239, d7c.V6);
        this.r0.setText(uo6.M0(2131747051, null));
        this.g0.addView(this.r0, eff.o(-1, -2));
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

    public final void k1(final TLRPC.TL_secureRequiredType tL_secureRequiredType, final TLRPC.TL_secureRequiredType tL_secureRequiredType2, final ArrayList arrayList, final boolean z, final mf8 mf8Var, final pf8 pf8Var, final boolean z2) {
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
                cn.g3(new em7(wg8.this, tL_error, pf8Var, z2, tL_secureRequiredType2, tL_secureRequiredType, z, arrayList, mf8Var));
            }
        });
    }

    public final pq2 l1(byte[] bArr) {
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
        pq2 pq2Var = new pq2((byte) 10, false);
        pq2Var.d = bArr3;
        pq2Var.b = bArr11;
        pq2Var.e = o;
        pq2Var.c = r1;
        pq2Var.f = new vfa(bArr4, bArr5);
        return pq2Var;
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
            sb.append(((ufa) arrayList.get(i3)).b.id);
        }
        ufa ufaVar = this.p1;
        if (ufaVar != null) {
            sb.append(ufaVar.b.id);
        }
        ufa ufaVar2 = this.q1;
        if (ufaVar2 != null) {
            sb.append(ufaVar2.b.id);
        }
        ufa ufaVar3 = this.n1;
        if (ufaVar3 != null) {
            sb.append(ufaVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((ufa) arrayList2.get(i4)).b.id);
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
                        Toast.makeText(getParentActivity(), uo6.M0(2131743282, null), 0).show();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            d1();
            y42 y42Var = this.V0;
            if (y42Var != null) {
                y42Var.s1.F0(i, intent, this.U0);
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
                p5b[] p5bVarArr = this.N1;
                p5bVarArr[b].c(true);
                for (p5b p5bVar : p5bVarArr) {
                    if (p5bVar != null) {
                        p5bVar.e();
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
        v28.f(this.currentAccount).b(this, v28.W1);
        v28.f(this.currentAccount).b(this, v28.X1);
        v28.f(this.currentAccount).b(this, v28.r0);
        v28.f(this.currentAccount).b(this, v28.t0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.W1);
        v28.f(this.currentAccount).n(this, v28.X1);
        v28.f(this.currentAccount).n(this, v28.r0);
        v28.f(this.currentAccount).n(this, v28.t0);
        int i = 0;
        V0(false);
        y42 y42Var = this.V0;
        if (y42Var != null) {
            y42Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                p5b[] p5bVarArr = this.N1;
                if (i >= p5bVarArr.length) {
                    break;
                }
                p5b p5bVar = p5bVarArr[i];
                if (p5bVar != null) {
                    p5bVar.e();
                }
                i++;
            }
            ef efVar = this.O1;
            if (efVar != null) {
                try {
                    efVar.dismiss();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        y42 y42Var = this.V0;
        if (y42Var != null) {
            y42Var.F0();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        y42 y42Var;
        u5c u5cVar;
        int i2 = this.b;
        if ((i2 == 1 || i2 == 2) && (y42Var = this.V0) != null) {
            if (i == 17) {
                y42Var.s1.k0(false);
            } else if (i == 21) {
                if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131689472, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131746877, null);
                    alertDialog$Builder.g(uo6.M0(2131746865, null), new pf8(this, (byte) 0));
                    alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                    alertDialog$Builder.o();
                }
            } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                Q1(0);
            } else if (i == 22 && iArr != null && iArr.length > 0 && iArr[0] == 0 && (u5cVar = this.v0) != null) {
                u5cVar.callOnClick();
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
        y42 y42Var = this.V0;
        if (y42Var != null) {
            y42Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
            this.c0[0].requestFocus();
            cn.I3(this.c0[0]);
            cn.h3(new mf8(this, (byte) 0), 200L);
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
                cn.y3(scrollView, d7c.v0(null, d7c.m8, false));
            }
            int i = this.b;
            if (i != 2 && i != 1) {
                z = false;
            } else {
                z = true;
            }
            int v0 = d7c.v0(null, d7c.e6, false);
            int v02 = d7c.v0(null, d7c.f6, false);
            int v03 = d7c.v0(null, d7c.j7, false);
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
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            cn.g3(new mf8(this, (byte) 1));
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

    public final void x1(ufa ufaVar, int i, ug8 ug8Var, String str) {
        String str2 = ufaVar.c;
        this.r1.remove(ufaVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(ug8Var);
        } else if (i == 4) {
            this.o1.remove(ufaVar);
            this.l0.removeView(ug8Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(ug8Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(ug8Var);
        } else {
            this.m1.remove(ufaVar);
            this.h0.removeView(ug8Var);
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
                mk4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final void y1() {
        TLMethod_account_deleteSecureValue tLMethod_account_deleteSecureValue = new TLMethod_account_deleteSecureValue();
        for (int i = 0; i < this.H.values.size(); i++) {
            tLMethod_account_deleteSecureValue.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_deleteSecureValue, new qf8(this, (byte) 2));
    }

    public final void z1() {
        k31.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(yuc.h(this.currentAccount).d()));
    }

    public wg8(int i, TL_account.authorizationForm authorizationform, TL_account.Password password, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureValue tL_secureValue, TLRPC.TL_secureRequiredType tL_secureRequiredType2, TLRPC.TL_secureValue tL_secureValue2, HashMap hashMap, HashMap hashMap2) {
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
        this.H1 = new zf8(this);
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
            this.N1 = new p5b[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        if (i == 5) {
            if (yuc.h(this.currentAccount).n0 != null && yuc.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = yuc.h(this.currentAccount).n0;
                this.T0 = yuc.h(this.currentAccount).o0;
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
            if (xwa.e0 == null) {
                TLMethod_help_getPassportConfig tLMethod_help_getPassportConfig = new TLMethod_help_getPassportConfig();
                tLMethod_help_getPassportConfig.hash = xwa.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_help_getPassportConfig, new jj2((byte) 3));
            }
        }
    }
}
