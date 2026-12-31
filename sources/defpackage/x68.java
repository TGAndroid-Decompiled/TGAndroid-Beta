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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class x68 extends e implements ss7 {
    public TextView A0;
    public HashMap A1;
    public pte B0;
    public HashMap B1;
    public pte C0;
    public final HashMap C1;
    public iga D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public a01 F1;
    public TextView G0;
    public boolean G1;
    public tdd H;
    public TextView H0;
    public final e68 H1;
    public final duc I;
    public TextView I0;
    public String I1;
    public duc J;
    public j44 J0;
    public sr7 J1;
    public ArrayList K;
    public hse K0;
    public nw3 K1;
    public final guc L;
    public hse L0;
    public a01 L1;
    public final guc M;
    public ImageView M0;
    public byte M1;
    public led N;
    public TextView N0;
    public final iqa[] N1;
    public ahd O;
    public TextView O0;
    public bf O1;
    public t7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public ex2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public ex2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public pte V;
    public s12 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public cse Y;
    public final ArrayList Y0;
    public cse Z;
    public final HashMap Z0;
    public String a;
    public cse a0;
    public final HashMap a1;
    public final int b;
    public pte b0;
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
    public x68 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public xi5 n0;
    public m2a n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public iga p0;
    public m2a p1;
    public iga q0;
    public m2a q1;
    public final String r;
    public hse r0;
    public final HashMap r1;
    public String s;
    public hse s0;
    public final HashMap s1;
    public hse t0;
    public final HashMap t1;
    public hse u0;
    public final HashMap u1;
    public pte v0;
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

    public x68(int i, long j, String str, String str2, String str3, String str4, String str5, tdd tddVar, led ledVar) {
        this(i, tddVar, ledVar, (duc) null, (guc) null, (duc) null, (guc) null, (HashMap) null, (HashMap) null);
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
        if (i == 0 && !tddVar.errors.isEmpty()) {
            try {
                Collections.sort(tddVar.errors, new ey6(this));
                int size = tddVar.errors.size();
                int i3 = 0;
                while (i3 < size) {
                    huc hucVar = tddVar.errors.get(i3);
                    byte[] bArr = null;
                    if (hucVar instanceof muc) {
                        muc mucVar = (muc) hucVar;
                        q1 = q1(mucVar.type);
                        str6 = mucVar.text;
                        bArr = mucVar.file_hash;
                        str7 = null;
                        str8 = "front";
                    } else if (hucVar instanceof nuc) {
                        nuc nucVar = (nuc) hucVar;
                        q1 = q1(nucVar.type);
                        str6 = nucVar.text;
                        bArr = nucVar.file_hash;
                        str7 = null;
                        str8 = "reverse";
                    } else if (hucVar instanceof ouc) {
                        ouc oucVar = (ouc) hucVar;
                        q1 = q1(oucVar.type);
                        str6 = oucVar.text;
                        bArr = oucVar.file_hash;
                        str7 = null;
                        str8 = "selfie";
                    } else {
                        if (hucVar instanceof puc) {
                            puc pucVar = (puc) hucVar;
                            q1 = q1(pucVar.type);
                            str6 = pucVar.text;
                            bArr = pucVar.file_hash;
                            str7 = null;
                        } else if (hucVar instanceof quc) {
                            quc qucVar = (quc) hucVar;
                            q1 = q1(qucVar.type);
                            str6 = qucVar.text;
                            str7 = null;
                        } else {
                            if (hucVar instanceof kuc) {
                                kuc kucVar = (kuc) hucVar;
                                q1 = q1(kucVar.type);
                                str6 = kucVar.text;
                                bArr = kucVar.file_hash;
                                str7 = null;
                            } else if (hucVar instanceof luc) {
                                luc lucVar = (luc) hucVar;
                                q1 = q1(lucVar.type);
                                str6 = lucVar.text;
                                str7 = null;
                            } else if (hucVar instanceof iuc) {
                                iuc iucVar = (iuc) hucVar;
                                q1 = q1(iucVar.type);
                                str6 = iucVar.text;
                                bArr = iucVar.hash;
                                str7 = null;
                                str8 = "error_all";
                            } else {
                                if (hucVar instanceof juc) {
                                    juc jucVar = (juc) hucVar;
                                    int i4 = 0;
                                    while (i4 < tddVar.values.size()) {
                                        qtc qtcVar = tddVar.values.get(i4).data;
                                        if (qtcVar != null && Arrays.equals(qtcVar.data_hash, jucVar.data_hash)) {
                                            q1 = q1(jucVar.type);
                                            str6 = jucVar.text;
                                            String str10 = jucVar.field;
                                            bArr = jucVar.data_hash;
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

    public static int H0(x68 x68Var) {
        return x68Var.currentAccount;
    }

    public static boolean a1(byte[] bArr, Long l) {
        if (bArr == null || bArr.length != 32) {
            return false;
        }
        int i = 0;
        for (byte b : bArr) {
            i += b & 255;
        }
        if (i % 255 != 239) {
            return false;
        }
        if (l != null && Utilities.g(Utilities.o(bArr.length, bArr, 0)) != l.longValue()) {
            return false;
        }
        return true;
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    bwe.l(editTextBoldCursor, 30, ave.A6, null);
                    if (z) {
                        bwe.l(editTextBoldCursor, 34, ave.B6, null);
                        bwe.l(editTextBoldCursor, 35, ave.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            bwe.F(editTextBoldCursor, ave.e6, ave.f6, ave.j7, null);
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
            byte[] s = Utilities.s(bArr2, bArr3);
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            int length = bArr.length;
            byte[] bArr6 = new byte[length];
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
            if (Arrays.equals(Utilities.o(length, bArr6, 0), bArr3)) {
                int i = bArr6[0] & 255;
                return new String(bArr6, i, length - i);
            }
            return null;
        }
        return null;
    }

    public static String o1(m2a m2aVar) {
        byte[] bArr;
        if (m2aVar != null) {
            stc stcVar = m2aVar.b;
            if (stcVar != null && (bArr = stcVar.file_hash) != null) {
                return Base64.encodeToString(bArr, 2);
            }
            byte[] bArr2 = m2aVar.f;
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

    public static String q1(suc sucVar) {
        if (sucVar == suc.secureValueTypePersonalDetails) {
            return "personal_details";
        }
        if (sucVar == suc.secureValueTypePassport) {
            return "passport";
        }
        if (sucVar == suc.secureValueTypeInternalPassport) {
            return "internal_passport";
        }
        if (sucVar == suc.secureValueTypeDriverLicense) {
            return "driver_license";
        }
        if (sucVar == suc.secureValueTypeIdentityCard) {
            return "identity_card";
        }
        if (sucVar == suc.secureValueTypeUtilityBill) {
            return "utility_bill";
        }
        if (sucVar == suc.secureValueTypeAddress) {
            return "address";
        }
        if (sucVar == suc.secureValueTypeBankStatement) {
            return "bank_statement";
        }
        if (sucVar == suc.secureValueTypeRentalAgreement) {
            return "rental_agreement";
        }
        if (sucVar == suc.secureValueTypeTemporaryRegistration) {
            return "temporary_registration";
        }
        if (sucVar == suc.secureValueTypePassportRegistration) {
            return "passport_registration";
        }
        if (sucVar == suc.secureValueTypeEmail) {
            return "email";
        }
        if (sucVar == suc.secureValueTypePhone) {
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

    public static String s1(suc sucVar) {
        if (sucVar == suc.secureValueTypePassport) {
            return rf6.M0(2131754671, null);
        }
        if (sucVar == suc.secureValueTypeDriverLicense) {
            return rf6.M0(2131754676, null);
        }
        if (sucVar == suc.secureValueTypeIdentityCard) {
            return rf6.M0(2131754673, null);
        }
        if (sucVar == suc.secureValueTypeUtilityBill) {
            return rf6.M0(2131754666, null);
        }
        if (sucVar == suc.secureValueTypeBankStatement) {
            return rf6.M0(2131754677, null);
        }
        if (sucVar == suc.secureValueTypeRentalAgreement) {
            return rf6.M0(2131754668, null);
        }
        if (sucVar == suc.secureValueTypeInternalPassport) {
            return rf6.M0(2131754672, null);
        }
        if (sucVar == suc.secureValueTypePassportRegistration) {
            return rf6.M0(2131754670, null);
        }
        if (sucVar == suc.secureValueTypeTemporaryRegistration) {
            return rf6.M0(2131754667, null);
        }
        if (sucVar == suc.secureValueTypePhone) {
            return rf6.M0(2131754669, null);
        }
        if (sucVar == suc.secureValueTypeEmail) {
            return rf6.M0(2131754675, null);
        }
        return "";
    }

    public static int t0(x68 x68Var) {
        return x68Var.currentAccount;
    }

    public static boolean v1(suc sucVar) {
        if (sucVar != suc.secureValueTypeUtilityBill && sucVar != suc.secureValueTypeBankStatement && sucVar != suc.secureValueTypePassportRegistration && sucVar != suc.secureValueTypeTemporaryRegistration && sucVar != suc.secureValueTypeRentalAgreement) {
            return false;
        }
        return true;
    }

    public static boolean w1(suc sucVar) {
        if (sucVar != suc.secureValueTypeDriverLicense && sucVar != suc.secureValueTypePassport && sucVar != suc.secureValueTypeInternalPassport && sucVar != suc.secureValueTypeIdentityCard) {
            return false;
        }
        return true;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ewd((byte) 17), new v58(this, (byte) 0), 10), this.classGuid);
        } else if (getParentActivity() == null) {
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            alertDialog$Builder.g(rf6.M0(2131745598, null), new u58(this, (byte) 4));
            String M0 = rf6.M0(2131745599, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131745601, null);
            showDialog(bfVar);
        }
    }

    public final void B1() {
        nef nefVar = new nef(this.currentAccount, 0, this.N);
        nefVar.b0 = true;
        presentFragment(nefVar);
    }

    public final void C1(mgd mgdVar) {
        led ledVar = this.N;
        ledVar.email_unconfirmed_pattern = mgdVar.email_pattern;
        presentFragment(new nef(this.currentAccount, 4, ledVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        duc ducVar;
        duc ducVar2;
        duc ducVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            cuc cucVar = this.H.required_types.get(i3);
            if (cucVar instanceof duc) {
                ducVar = (duc) cucVar;
            } else {
                if (cucVar instanceof euc) {
                    euc eucVar = (euc) cucVar;
                    if (eucVar.types.isEmpty()) {
                        continue;
                    } else {
                        cuc cucVar2 = eucVar.types.get(0);
                        if (cucVar2 instanceof duc) {
                            duc ducVar4 = (duc) cucVar2;
                            int size2 = eucVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    cuc cucVar3 = eucVar.types.get(i4);
                                    if (cucVar3 instanceof duc) {
                                        duc ducVar5 = (duc) cucVar3;
                                        if (t1(ducVar5, true) != null) {
                                            ducVar = ducVar5;
                                            break;
                                        }
                                    }
                                    i4++;
                                } else {
                                    ducVar = ducVar4;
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
            guc t1 = t1(ducVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                w68 w68Var = (w68) hashMap2.get(ducVar);
                if (w68Var == null && (ducVar2 = (duc) hashMap.get(ducVar)) != null) {
                    w68Var = (w68) hashMap2.get(ducVar2);
                }
                pm.E3(w68Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(ducVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                w68 w68Var2 = (w68) hashMap2.get(ducVar);
                if (w68Var2 == null && (ducVar3 = (duc) hashMap.get(ducVar)) != null) {
                    w68Var2 = (w68) hashMap2.get(ducVar3);
                }
                pm.E3(w68Var2);
                return;
            }
            boolean z = ducVar.selfie_required;
            boolean z2 = ducVar.translation_required;
            ?? obj = new Object();
            obj.a = t1;
            obj.b = z;
            obj.c = z2;
            arrayList2.add(obj);
        }
        Y1(false, true);
        ?? tLMethod = new TLMethod();
        tLMethod.value_hashes = new ArrayList<>();
        tLMethod.bot_id = this.c;
        tLMethod.scope = this.h;
        String str = this.r;
        tLMethod.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            f68 f68Var = (f68) arrayList2.get(i5);
            guc gucVar = f68Var.a;
            JSONObject jSONObject2 = new JSONObject();
            ztc ztcVar = gucVar.plain_data;
            if (ztcVar != null) {
                if (ztcVar instanceof auc) {
                    auc aucVar = (auc) ztcVar;
                } else if (ztcVar instanceof buc) {
                    buc bucVar = (buc) ztcVar;
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    qtc qtcVar = gucVar.data;
                    if (qtcVar != null) {
                        byte[] j1 = j1(qtcVar.secret, qtcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(gucVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (!gucVar.files.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = gucVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            stc stcVar = (stc) gucVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(stcVar.secret, stcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(stcVar.file_hash, 2));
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
                    rtc rtcVar = gucVar.front_side;
                    if (rtcVar instanceof stc) {
                        stc stcVar2 = (stc) rtcVar;
                        byte[] j13 = j1(stcVar2.secret, stcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(stcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    rtc rtcVar2 = gucVar.reverse_side;
                    if (rtcVar2 instanceof stc) {
                        stc stcVar3 = (stc) rtcVar2;
                        byte[] j14 = j1(stcVar3.secret, stcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(stcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (f68Var.b) {
                        rtc rtcVar3 = gucVar.selfie;
                        if (rtcVar3 instanceof stc) {
                            stc stcVar4 = (stc) rtcVar3;
                            byte[] j15 = j1(stcVar4.secret, stcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(stcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (f68Var.c && !gucVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = gucVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            stc stcVar5 = (stc) gucVar.translation.get(i8);
                            byte[] j16 = j1(stcVar5.secret, stcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(stcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(gucVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                ?? tLObject = new TLObject();
                tLObject.type = gucVar.type;
                tLObject.hash = gucVar.hash;
                tLMethod.value_hashes.add(tLObject);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            ?? tLObject2 = new TLObject();
            tLObject2.type = gucVar.type;
            tLObject2.hash = gucVar.hash;
            tLMethod.value_hashes.add(tLObject2);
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
        hm2 l1 = l1(pm.k1(jSONObject9.toString()));
        ?? tLObject3 = new TLObject();
        tLMethod.credentials = tLObject3;
        tLObject3.hash = (byte[]) l1.e;
        tLObject3.data = (byte[]) l1.d;
        try {
            String replace = str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "");
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(replace, 0))));
            tLMethod.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            qe4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new v58(this, b)), this.classGuid);
    }

    public final void E1(java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.E1(java.lang.String, boolean):void");
    }

    public final void F1(m2a m2aVar, int i) {
        String str = m2aVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            m2a m2aVar2 = this.n1;
            if (m2aVar2 != null) {
                v68 v68Var = (v68) hashMap.remove(m2aVar2);
                if (v68Var != null) {
                    this.k0.removeView(v68Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            m2a m2aVar3 = this.p1;
            if (m2aVar3 != null) {
                v68 v68Var2 = (v68) hashMap.remove(m2aVar3);
                if (v68Var2 != null) {
                    this.i0.removeView(v68Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            m2a m2aVar4 = this.q1;
            if (m2aVar4 != null) {
                v68 v68Var3 = (v68) hashMap.remove(m2aVar4);
                if (v68Var3 != null) {
                    this.j0.removeView(v68Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, m2aVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        le4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(m2aVar, i);
        e2(i);
    }

    public final void G1(jxb jxbVar, String str, a01 a01Var, TLObject tLObject, gyd gydVar) {
        if (jxbVar == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", str);
            x68 x68Var = new x68(7, this.H, this.N, this.I, (guc) null, (duc) null, (guc) null, hashMap, (HashMap) null);
            x68Var.currentAccount = this.currentAccount;
            x68Var.i1 = this.i1;
            x68Var.g1 = this.g1;
            x68Var.F1 = a01Var;
            x68Var.O = (ahd) tLObject;
            presentFragment(x68Var, true);
            return;
        }
        sk.c0(this.currentAccount, jxbVar, this, gydVar, str);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new v58(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        bf bfVar = this.O1;
        if (bfVar == null) {
            return;
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.O1 == null) {
            bf bfVar = new bf(3, null, getParentActivity());
            this.O1 = bfVar;
            bfVar.m0 = false;
            bfVar.show();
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
        pm.E3(view);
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
        pm.E3(this.c0[0]);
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
        Utilities.e.b(new pv6(this, z, obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        suc sucVar = suc.secureValueTypePhone;
        if (u1(sucVar)) {
            arrayList.add(rf6.M0(2131754669, null));
            arrayList2.add(sucVar);
        }
        suc sucVar2 = suc.secureValueTypeEmail;
        if (u1(sucVar2)) {
            arrayList.add(rf6.M0(2131754675, null));
            arrayList2.add(sucVar2);
        }
        suc sucVar3 = suc.secureValueTypePersonalDetails;
        if (u1(sucVar3)) {
            arrayList.add(rf6.M0(2131754674, null));
            arrayList2.add(sucVar3);
        }
        suc sucVar4 = suc.secureValueTypePassport;
        if (u1(sucVar4)) {
            arrayList.add(rf6.M0(2131754671, null));
            arrayList2.add(sucVar4);
        }
        suc sucVar5 = suc.secureValueTypeInternalPassport;
        if (u1(sucVar5)) {
            arrayList.add(rf6.M0(2131754672, null));
            arrayList2.add(sucVar5);
        }
        suc sucVar6 = suc.secureValueTypePassportRegistration;
        if (u1(sucVar6)) {
            arrayList.add(rf6.M0(2131754670, null));
            arrayList2.add(sucVar6);
        }
        suc sucVar7 = suc.secureValueTypeTemporaryRegistration;
        if (u1(sucVar7)) {
            arrayList.add(rf6.M0(2131754667, null));
            arrayList2.add(sucVar7);
        }
        suc sucVar8 = suc.secureValueTypeIdentityCard;
        if (u1(sucVar8)) {
            arrayList.add(rf6.M0(2131754673, null));
            arrayList2.add(sucVar8);
        }
        suc sucVar9 = suc.secureValueTypeDriverLicense;
        if (u1(sucVar9)) {
            arrayList.add(rf6.M0(2131754676, null));
            arrayList2.add(sucVar9);
        }
        suc sucVar10 = suc.secureValueTypeAddress;
        if (u1(sucVar10)) {
            arrayList.add(rf6.M0(2131754678, null));
            arrayList2.add(sucVar10);
        }
        suc sucVar11 = suc.secureValueTypeUtilityBill;
        if (u1(sucVar11)) {
            arrayList.add(rf6.M0(2131754666, null));
            arrayList2.add(sucVar11);
        }
        suc sucVar12 = suc.secureValueTypeBankStatement;
        if (u1(sucVar12)) {
            arrayList.add(rf6.M0(2131754677, null));
            arrayList2.add(sucVar12);
        }
        suc sucVar13 = suc.secureValueTypeRentalAgreement;
        if (u1(sucVar13)) {
            arrayList.add(rf6.M0(2131754668, null));
            arrayList2.add(sucVar13);
        }
        if (getParentActivity() != null && !arrayList.isEmpty()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131747028, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new cj((Object) this, arrayList2, (byte) 7));
            showDialog(bfVar);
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
            X1(rf6.M0(2131689472, null), rf6.a0("PassportUploadMaxReached", null, 2131746983, rf6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        s12 s12Var = this.V0;
        byte b2 = this.W0;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        s12Var.b3 = z;
        if (b2 == 0) {
            size = arrayList.size();
        } else {
            if (b2 == 4) {
                size = this.o1.size();
            }
            s12Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.C0();
            this.V0.u0();
            showDialog(this.V0);
        }
        i = 20 - size;
        s12Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        this.V0.u0();
        showDialog(this.V0);
    }

    public final void P1(duc ducVar, duc ducVar2, ArrayList arrayList, boolean z) {
        int i;
        suc sucVar;
        int i2;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        suc sucVar2 = ducVar.type;
        if (ducVar2 != null) {
            sucVar = ducVar2.type;
        } else {
            sucVar = null;
        }
        if (sucVar2 == suc.secureValueTypePersonalDetails) {
            i2 = 1;
        } else if (sucVar2 == suc.secureValueTypeAddress) {
            i2 = 2;
        } else if (sucVar2 == suc.secureValueTypePhone) {
            i2 = 3;
        } else if (sucVar2 == suc.secureValueTypeEmail) {
            i2 = 4;
        } else {
            i2 = -1;
        }
        if (i2 != -1) {
            HashMap hashMap4 = this.y1;
            if (!z) {
                hashMap = (HashMap) hashMap4.get(q1(sucVar2));
            } else {
                hashMap = null;
            }
            HashMap hashMap5 = (HashMap) hashMap4.get(q1(sucVar));
            guc t1 = t1(ducVar, false);
            guc t12 = t1(ducVar2, false);
            HashMap hashMap6 = hashMap;
            tdd tddVar = this.H;
            int i3 = i2;
            led ledVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(ducVar);
            if (ducVar2 != null) {
                hashMap2 = hashMap5;
                hashMap3 = (HashMap) hashMap7.get(ducVar2);
            } else {
                hashMap2 = hashMap5;
                hashMap3 = null;
            }
            x68 x68Var = new x68(i3, tddVar, ledVar, ducVar, t1, ducVar2, t12, hashMap8, hashMap3);
            x68Var.F1 = new a01(this, sucVar2, z, i);
            x68Var.currentAccount = this.currentAccount;
            x68Var.i1 = this.i1;
            x68Var.g1 = this.g1;
            x68Var.c = this.c;
            x68Var.A1 = hashMap6;
            x68Var.z0 = z;
            x68Var.B1 = hashMap2;
            x68Var.K = arrayList;
            if (i3 == 4) {
                x68Var.h1 = this.h1;
            }
            presentFragment(x68Var);
        }
    }

    public final void Q0(final m2a m2aVar, final int i) {
        String M0;
        String str;
        String v;
        if (i == 1) {
            this.n1 = m2aVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(m2aVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = m2aVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = m2aVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(m2aVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final v68 v68Var = new v68(this, getParentActivity());
        v68Var.setTag(m2aVar);
        rq9 L0 = ave.L0(true);
        xve M = bwe.M(ave.X5);
        xve M2 = bwe.M(ave.c6);
        v68Var.setBackground(L0);
        bwe.j(v68Var, L0, M, M2, null);
        this.r1.put(m2aVar, v68Var);
        String o1 = o1(m2aVar);
        if (i == 1) {
            M0 = rf6.M0(2131746995, null);
            this.k0.addView(v68Var, g2i.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = rf6.M0(2131753901, null);
            this.l0.addView(v68Var, g2i.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            suc sucVar = this.J.type;
            if (sucVar != suc.secureValueTypePassport && sucVar != suc.secureValueTypeInternalPassport) {
                M0 = rf6.M0(2131747100, null);
            } else {
                M0 = rf6.M0(2131747042, null);
            }
            this.i0.addView(v68Var, g2i.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = rf6.M0(2131747004, null);
            this.j0.addView(v68Var, g2i.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = rf6.M0(2131753901, null);
            this.h0.addView(v68Var, g2i.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = v68Var.b;
        if (hashMap != null && (v = (String) hashMap.get(str)) != null) {
            bwe.X(textView, ave.j7, null);
            this.C1.put(str, "");
        } else {
            v = rf6.v(m2aVar.b.date);
        }
        v68Var.a.setText(M0);
        textView.setText(v);
        wf0 wf0Var = v68Var.c;
        wf0Var.getClass();
        ?? obj = new Object();
        obj.h = m2aVar;
        wf0Var.l(obj, "48_48", null, null, null, null, 0, null);
        v68Var.f = m2aVar;
        v68Var.a(false);
        v68Var.setOnClickListener(new lb(this, i, (byte) 4));
        final String str2 = str;
        v68Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                final x68 x68Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x68Var.getParentActivity());
                final byte b = i;
                bf bfVar = alertDialog$Builder.a;
                if (b == 1) {
                    bfVar.X = rf6.M0(2131747114, null);
                } else {
                    bfVar.X = rf6.M0(2131747116, null);
                }
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.V = rf6.M0(2131689472, null);
                String M02 = rf6.M0(2131747363, null);
                final v68 v68Var2 = v68Var;
                final m2a m2aVar2 = m2aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new te() {
                    @Override
                    public final void q(bf bfVar2, int i2) {
                        x68Var.x1(m2aVar2, b, v68Var2, str3);
                    }
                });
                x68Var.showDialog(bfVar);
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
                File r0 = pm.r0(null, false);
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
                qe4.g(e, true);
            }
        }
    }

    public final void R0(stc stcVar, int i) {
        byte[] bArr = stcVar.secret;
        byte[] bArr2 = stcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new m2a(new n2a(bArr3, bArr4), stcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == suc.secureValueTypePersonalDetails) {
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
        Utilities.e.b(new vv6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rtc rtcVar = (rtc) arrayList.get(i);
            if (rtcVar instanceof stc) {
                R0((stc) rtcVar, 0);
            }
        }
    }

    public final void S1(duc ducVar) {
        if (ducVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (ducVar.type == this.H.values.get(i).type) {
                    this.H.values.remove(i);
                    return;
                }
            }
        }
    }

    public final defpackage.w68 T0(android.content.Context r28, defpackage.duc r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.T0(android.content.Context, duc, java.util.ArrayList, boolean, boolean):w68");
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
            rtc rtcVar = (rtc) arrayList.get(i);
            if (rtcVar instanceof stc) {
                R0((stc) rtcVar, 4);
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
                        editTextBoldCursor.setText(rf6.M0(2131747040, null));
                        break;
                    } else if ("female".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(rf6.M0(2131747101, null));
                        break;
                    }
                    break;
                case 2:
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.A(split[2]).intValue();
                            iArr[1] = Utilities.A(split[1]).intValue();
                            iArr[2] = Utilities.A(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(rf6.M0(2131747026, null));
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
                    j4h.r(parentActivity, Uri.parse(str + "&tg_passport=success"), true, true);
                } else if (!this.j1 && (i2 == 5 || i2 == 0)) {
                    Activity parentActivity2 = getParentActivity();
                    j4h.r(parentActivity2, Uri.parse(str + "&tg_passport=cancel"), true, true);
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
        iqa[] iqaVarArr = this.N1;
        iqa iqaVar = iqaVarArr[b];
        iqa iqaVar2 = iqaVarArr[i];
        this.M1 = i;
        iqaVar2.m(bundle, false);
        iqaVar2.j();
        if (z) {
            Point point = pm.q;
            iqaVar2.setTranslationX(point.x);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(iqaVar, "translationX", -point.x), ObjectAnimator.ofFloat(iqaVar2, "translationX", 0.0f));
            animatorSet.addListener(new j68((Object) iqaVar2, (View) iqaVar, (byte) 0));
            animatorSet.start();
            return;
        }
        iqaVar2.setTranslationX(0.0f);
        iqaVar2.setVisibility(0);
        if (iqaVar != iqaVar2) {
            iqaVar.setVisibility(8);
        }
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str != null && !str.equals(n1())) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(rf6.M0(2131747112, null), new u58(this, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                String M0 = rf6.M0(2131751328, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131747111, null);
                showDialog(bfVar);
            }
            return true;
        }
        return false;
    }

    public final void W1(defpackage.duc r35, java.lang.String r36, java.lang.String r37, defpackage.duc r38, java.lang.String r39, boolean r40, int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.W1(duc, java.lang.String, java.lang.String, duc, java.lang.String, boolean, int):void");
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
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final boolean Y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.Y0():boolean");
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
                ex2 ex2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ex2Var, property4, 0.1f);
                ex2 ex2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ex2Var2, property5, 0.1f);
                ex2 ex2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ex2Var3, property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property6, 1.0f));
            }
            this.Q.addListener(new i68(this, z2, (byte) 0));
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
                ex2 ex2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ex2Var4, property10, 0.1f);
                ex2 ex2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ex2Var5, property11, 0.1f);
                ex2 ex2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ex2Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.S, property10, 1.0f), ObjectAnimator.ofFloat(this.S, property11, 1.0f), ObjectAnimator.ofFloat(this.S, property12, 1.0f));
            }
            this.Q.addListener(new i68(this, z2, (byte) 1));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        String str;
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str2 = (String) this.c1.get(this.w);
            String str3 = (String) oia.n().get(this.w);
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
                    bwe.Z(this.q0, getParentActivity(), 2131231238, ave.V6);
                }
                this.u0.setText(rf6.a0("PassportNativeInfo", null, 2131747030, str2));
                if (str3 != null) {
                    str = rf6.K0("PassportLanguage_".concat(str3));
                } else {
                    str = null;
                }
                xi5 xi5Var = this.n0;
                if (str != null) {
                    xi5Var.setText(rf6.a0("PassportNativeHeaderLang", null, 2131747031, str));
                } else {
                    xi5Var.setText(rf6.M0(2131747032, null));
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                                if (str != null) {
                                    editTextBoldCursorArr2[i4].setHintText(rf6.M0(2131746990, null));
                                } else {
                                    editTextBoldCursorArr2[i4].setHintText(rf6.a0("PassportSurnameCountry", null, 2131746989, str2));
                                }
                            }
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                            if (str != null) {
                                editTextBoldCursorArr3[i4].setHintText(rf6.M0(2131747039, null));
                            } else {
                                editTextBoldCursorArr3[i4].setHintText(rf6.a0("PassportMidnameCountry", null, 2131747038, str2));
                            }
                        }
                    } else {
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                        if (str != null) {
                            editTextBoldCursorArr4[i4].setHintText(rf6.M0(2131747036, null));
                        } else {
                            editTextBoldCursorArr4[i4].setHintText(rf6.a0("PassportNameCountry", null, 2131747034, str2));
                        }
                    }
                }
                if (z) {
                    pm.h3(new r58(this, (byte) 2));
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
                    bwe.Z(this.q0, getParentActivity(), 2131231238, ave.V6);
                } else {
                    bwe.Z(this.q0, getParentActivity(), 2131231239, ave.V6);
                }
            }
        }
    }

    public final void Z1(boolean z, String str, sr7 sr7Var, nw3 nw3Var, a01 a01Var) {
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
                        alertDialog$Builder.a.V = rf6.M0(2131689472, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        String M0 = rf6.M0(2131754228, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        this.P1 = showDialog(bfVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = nw3Var;
                    this.J1 = sr7Var;
                    this.L1 = a01Var;
                    return;
                }
            }
        } else {
            z3 = true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        dub dubVar = new dub();
        tLMethod.settings = dubVar;
        if (z2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        dubVar.allow_flashcall = z4;
        dubVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (tLMethod.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z5 = n21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (tLMethod.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                dub dubVar2 = tLMethod.settings;
                if (!isEmpty) {
                    dubVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    dub dubVar3 = tLMethod.settings;
                    if (!dubVar3.current_number) {
                        dubVar3.allow_flashcall = false;
                    }
                } else {
                    dubVar2.unknown_number = true;
                    dubVar2.current_number = false;
                }
            } catch (Exception e) {
                tLMethod.settings.allow_flashcall = false;
                qe4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gv0((Object) this, str, (Object) a01Var, (Object) tLMethod, (byte) 13), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.y7));
        hashSet.add(Integer.valueOf(ave.x7));
        hashSet.add(Integer.valueOf(ave.vi));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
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
                spannableStringBuilder.setSpan(new nq4(ave.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        duc ducVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (ducVar != null) {
            aVar.setTitle(s1(ducVar.type));
        } else {
            aVar.setTitle(rf6.M0(2131747024, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    public final void c1(Context context) {
        long j;
        ?? r9;
        String str;
        int i;
        String str2;
        CharSequence charSequence;
        suc sucVar;
        String str3;
        String str4;
        String str5;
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
            qe4.g(e, true);
        }
        hse hseVar = new hse(context);
        this.t0 = hseVar;
        int i2 = ave.V6;
        bwe.Z(hseVar, context, 2131231240, i2);
        this.t0.setPadding(0, pm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, g2i.o(-1, -2));
        b1(true);
        duc ducVar = this.J;
        if (ducVar != null) {
            suc sucVar2 = ducVar.type;
            suc sucVar3 = suc.secureValueTypeTemporaryRegistration;
            suc sucVar4 = suc.secureValueTypePassportRegistration;
            j = 0;
            suc sucVar5 = suc.secureValueTypeUtilityBill;
            suc sucVar6 = suc.secureValueTypeBankStatement;
            suc sucVar7 = suc.secureValueTypeRentalAgreement;
            if (sucVar2 == sucVar7) {
                this.actionBar.setTitle(rf6.M0(2131754668, null));
            } else if (sucVar2 == sucVar6) {
                this.actionBar.setTitle(rf6.M0(2131754677, null));
            } else if (sucVar2 == sucVar5) {
                this.actionBar.setTitle(rf6.M0(2131754666, null));
            } else if (sucVar2 == sucVar4) {
                this.actionBar.setTitle(rf6.M0(2131754670, null));
            } else if (sucVar2 == sucVar3) {
                this.actionBar.setTitle(rf6.M0(2131754667, null));
            }
            xi5 xi5Var = new xi5(context);
            this.n0 = xi5Var;
            xi5Var.setText(rf6.M0(2131747108, null));
            xi5 xi5Var2 = this.n0;
            int i3 = ave.X5;
            bwe.h(i3, null, xi5Var2);
            this.g0.addView(this.n0, g2i.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, g2i.o(-1, -2));
            pte pteVar = new pte(context);
            this.V = pteVar;
            rq9 L0 = ave.L0(true);
            xve M = bwe.M(i3);
            int i4 = ave.c6;
            xve M2 = bwe.M(i4);
            pteVar.setBackground(L0);
            bwe.j(pteVar, L0, M, M2, null);
            this.g0.addView(this.V, g2i.o(-1, -2));
            this.V.setOnClickListener(new q58(this, (byte) 7));
            hse hseVar2 = new hse(context);
            this.r0 = hseVar2;
            bwe.Z(hseVar2, context, 2131231238, i2);
            if (this.c != 0) {
                String M0 = rf6.M0(2131747159, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                suc sucVar8 = this.J.type;
                if (sucVar8 == sucVar7) {
                    String M02 = rf6.M0(2131747157, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (sucVar8 == sucVar5) {
                    String M03 = rf6.M0(2131747153, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (sucVar8 == sucVar4) {
                    String M04 = rf6.M0(2131747143, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (sucVar8 == sucVar3) {
                    String M05 = rf6.M0(2131747141, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (sucVar8 == sucVar6) {
                    String M06 = rf6.M0(2131747155, null);
                    this.D1 = M06;
                    str2 = M06;
                } else {
                    this.D1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.B1;
            HashMap hashMap2 = this.C1;
            if (hashMap == null || (str5 = (String) hashMap.get("files_all")) == null) {
                charSequence = "\n\n";
                sucVar = sucVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                sucVar = sucVar6;
                spannableStringBuilder.setSpan(new nq4(ave.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, g2i.o(-1, -2));
            if (this.J.translation_required) {
                xi5 xi5Var3 = new xi5(context);
                this.n0 = xi5Var3;
                xi5Var3.setText(rf6.M0(2131746987, null));
                bwe.h(i3, null, this.n0);
                this.g0.addView(this.n0, g2i.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, g2i.o(-1, -2));
                pte pteVar2 = new pte(context);
                this.b0 = pteVar2;
                rq9 L02 = ave.L0(true);
                xve M3 = bwe.M(i3);
                xve M4 = bwe.M(i4);
                pteVar2.setBackground(L02);
                bwe.j(pteVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, g2i.o(-1, -2));
                this.b0.setOnClickListener(new q58(this, (byte) 8));
                hse hseVar3 = new hse(context);
                this.s0 = hseVar3;
                bwe.Z(hseVar3, context, 2131231238, i2);
                if (this.c != 0) {
                    String M07 = rf6.M0(2131747135, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    suc sucVar9 = this.J.type;
                    if (sucVar9 == sucVar7) {
                        String M08 = rf6.M0(2131747140, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (sucVar9 == sucVar5) {
                        String M09 = rf6.M0(2131747138, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (sucVar9 == sucVar4) {
                        String M010 = rf6.M0(2131747137, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (sucVar9 == sucVar3) {
                        String M011 = rf6.M0(2131747136, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (sucVar9 == sucVar) {
                        String M012 = rf6.M0(2131747139, null);
                        this.E1 = M012;
                        str4 = M012;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap3 = this.B1;
                String str6 = str4;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str4;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append(charSequence);
                        spannableStringBuilder2.append((CharSequence) this.E1);
                        spannableStringBuilder2.setSpan(new nq4(ave.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, g2i.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(rf6.M0(2131747134, null));
        }
        xi5 xi5Var4 = new xi5(context);
        this.n0 = xi5Var4;
        xi5Var4.setText(rf6.M0(2131747133, r9));
        bwe.h(ave.X5, r9, this.n0);
        this.g0.addView(this.n0, g2i.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        for (int i5 = 0; i5 < 6; i5++) {
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i5] = editTextBoldCursor;
            a68 a68Var = new a68(context, editTextBoldCursor, (byte) 0);
            a68Var.setWillNotDraw(false);
            this.g0.addView(a68Var, g2i.o(-1, -2));
            int i6 = ave.X5;
            bwe.h(i6, null, a68Var);
            int i7 = 5;
            if (i5 == 5) {
                View view = new View(context);
                this.W = view;
                bwe.h(i6, null, view);
                this.g0.addView(this.W, g2i.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                a68Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i5].setTag(Integer.valueOf(i5));
            this.c0[i5].setSupportRtlHint(true);
            this.c0[i5].setTextSize(1, 16.0f);
            bwe.A(this.c0[i5], ave.B6, null);
            bwe.z(this.c0[i5], ave.F6, null);
            this.c0[i5].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i5];
            int i8 = ave.A6;
            bwe.X(editTextBoldCursor2, i8, null);
            this.c0[i5].setBackgroundDrawable(null);
            bwe.v(this.c0[i5], i8, null);
            this.c0[i5].setCursorSize(pm.M(20.0f));
            this.c0[i5].setCursorWidth(1.5f);
            bwe.F(this.c0[i5], ave.e6, ave.f6, ave.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i5 == 5) {
                editTextBoldCursorArr[i5].setOnTouchListener(new s58(this, (byte) 2));
                this.c0[i5].setInputType(0);
                this.c0[i5].setFocusable(false);
            } else {
                editTextBoldCursorArr[i5].setInputType(16385);
                this.c0[i5].setImeOptions(268435461);
            }
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    this.c0[i5].setHintText(rf6.M0(2131747126, null));
                                    str = "country_code";
                                }
                            } else {
                                this.c0[i5].setHintText(rf6.M0(2131746993, null));
                                str = "state";
                            }
                        } else {
                            this.c0[i5].setHintText(rf6.M0(2131747127, null));
                            str = "city";
                        }
                    } else {
                        this.c0[i5].setHintText(rf6.M0(2131747012, null));
                        str = "post_code";
                    }
                } else {
                    this.c0[i5].setHintText(rf6.M0(2131746991, null));
                    str = "street_line2";
                }
            } else {
                this.c0[i5].setHintText(rf6.M0(2131746992, null));
                str = "street_line1";
            }
            U1(this.w1, this.c0[i5], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i5 == 2) {
                editTextBoldCursorArr2[i5].addTextChangedListener(new b68(this, editTextBoldCursor, str));
                i = 0;
                this.c0[i5].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                i = 0;
                editTextBoldCursorArr2[i5].addTextChangedListener(new c68(this, editTextBoldCursor, str, (byte) 0));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i5];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i5].setPadding(i, i, i, i);
            EditTextBoldCursor editTextBoldCursor4 = this.c0[i5];
            if (!rf6.a0) {
                i7 = 3;
            }
            editTextBoldCursor4.setGravity(i7 | 16);
            a68Var.addView(this.c0[i5], g2i.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i5].setOnEditorActionListener(new t58(this, (byte) 3));
        }
        iga igaVar = new iga(context, (dd8) null);
        this.p0 = igaVar;
        this.g0.addView(igaVar, g2i.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        int i9 = (this.c > j ? 1 : (this.c == j ? 0 : -1));
        guc gucVar = this.M;
        if (((i9 != 0 || this.J == null) && this.L != null && !this.z0) || gucVar != null) {
            if (gucVar != null) {
                S0(gucVar.files);
                U0(gucVar.translation);
            }
            iga igaVar2 = this.p0;
            int i10 = ave.V6;
            bwe.Z(igaVar2, context, 2131231238, i10);
            pte pteVar3 = new pte(context);
            bwe.X(pteVar3.getTextView(), ave.j7, null);
            rq9 L03 = ave.L0(true);
            xve M5 = bwe.M(ave.X5);
            xve M6 = bwe.M(ave.c6);
            pteVar3.setBackground(L03);
            bwe.j(pteVar3, L03, M5, M6, null);
            if (this.J == null) {
                pteVar3.b(rf6.M0(2131747119, null), false);
            } else {
                pteVar3.b(rf6.M0(2131747124, null), false);
            }
            this.g0.addView(pteVar3, g2i.o(-1, -2));
            pteVar3.setOnClickListener(new q58(this, (byte) 10));
            iga igaVar3 = new iga(context, (dd8) null);
            this.p0 = igaVar3;
            bwe.Z(igaVar3, context, 2131231239, i10);
            this.g0.addView(this.p0, g2i.o(-1, -2));
        } else {
            iga igaVar4 = this.p0;
            int i11 = ave.V6;
            bwe.Z(igaVar4, context, 2131231239, i11);
            if (this.z0 && this.J != null) {
                bwe.Z(this.r0, context, 2131231239, i11);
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
        if (!u1(suc.secureValueTypePhone) && !u1(suc.secureValueTypeEmail) && !u1(suc.secureValueTypePersonalDetails) && !u1(suc.secureValueTypePassport) && !u1(suc.secureValueTypeInternalPassport) && !u1(suc.secureValueTypeIdentityCard) && !u1(suc.secureValueTypeDriverLicense) && !u1(suc.secureValueTypeAddress) && !u1(suc.secureValueTypeUtilityBill) && !u1(suc.secureValueTypePassportRegistration) && !u1(suc.secureValueTypeTemporaryRegistration) && !u1(suc.secureValueTypeBankStatement) && !u1(suc.secureValueTypeRentalAgreement)) {
            this.B0.setVisibility(8);
        } else {
            this.B0.setVisibility(0);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        if (getParentActivity() != null && this.V0 == null) {
            s12 s12Var = new s12(getParentActivity(), this, false, false);
            this.V0 = s12Var;
            s12Var.g3 = new fx6(this, (byte) 7);
        }
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            led ledVar = this.N;
            if (ledVar != null && this.R0 == 0) {
                boolean z = ledVar.has_password;
                hse hseVar = this.K0;
                if (!z) {
                    hseVar.setVisibility(0);
                    this.M0.setVisibility(0);
                    this.N0.setVisibility(0);
                    this.O0.setVisibility(0);
                    this.P0.setVisibility(8);
                    this.d0[0].setVisibility(8);
                    this.P.setVisibility(8);
                    this.Q0.setVisibility(8);
                    this.L0.setVisibility(8);
                    this.K0.setLayoutParams(g2i.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                    this.J0.setVisibility(8);
                    return;
                }
                hseVar.setVisibility(0);
                this.M0.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.J0.setVisibility(8);
                this.P0.setVisibility(0);
                this.d0[0].setVisibility(0);
                this.P.setVisibility(0);
                this.Q0.setVisibility(0);
                this.L0.setVisibility(0);
                this.K0.setLayoutParams(g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                if (this.c0 != null) {
                    led ledVar2 = this.N;
                    if (ledVar2 != null && !TextUtils.isEmpty(ledVar2.hint)) {
                        this.c0[0].setHint(this.N.hint);
                        return;
                    } else {
                        this.c0[0].setHint(rf6.M0(2131748332, null));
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
        v68 v68Var;
        t7 t7Var;
        if (i == ws7.W1) {
            String str = (String) objArr[0];
            HashMap hashMap = this.s1;
            m2a m2aVar = (m2a) hashMap.get(str);
            if (m2aVar != null) {
                m2aVar.d = (t1c) objArr[1];
                hashMap.remove(str);
                if (hashMap.isEmpty() && (t7Var = this.P) != null) {
                    t7Var.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                HashMap hashMap2 = this.r1;
                if (hashMap2 != null && (v68Var = (v68) hashMap2.get(m2aVar)) != null) {
                    v68Var.a(true);
                }
                HashMap hashMap3 = this.C1;
                if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                    hashMap3.remove("error_document_all");
                    b1(false);
                }
                byte b = m2aVar.i;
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
        } else if (i != ws7.X1 && i == ws7.r0) {
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.c0[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    ?? tLObject = new TLObject();
                    this.N = tLObject;
                    tLObject.current_algo = (umc) objArr[1];
                    tLObject.new_secure_algo = (vtc) objArr[2];
                    tLObject.secure_random = (byte[]) objArr[3];
                    tLObject.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    led ledVar = this.N;
                    ledVar.hint = (String) objArr[5];
                    ledVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    ledVar.srp_B = bArr;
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
        s12 s12Var = this.V0;
        if (s12Var != null && this.visibleDialog == s12Var) {
            s12Var.s1.q0(false);
            this.V0.d();
            this.V0.s1.z0(true);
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
        alertDialog$Builder.j(rf6.M0(2131747363, null), new jk6(this, zArr, (byte) 17));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        boolean z = this.z0;
        suc sucVar = suc.secureValueTypePersonalDetails;
        suc sucVar2 = suc.secureValueTypeAddress;
        duc ducVar = this.I;
        if (z && this.J == null && ducVar.type == sucVar2) {
            bfVar.X = rf6.M0(2131747125, null);
        } else if (z && this.J == null && ducVar.type == sucVar) {
            bfVar.X = rf6.M0(2131747118, null);
        } else {
            bfVar.X = rf6.M0(2131747122, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            bh2 bh2Var = new bh2(getParentActivity(), 1);
            rq9 L0 = ave.L0(false);
            xve M3 = bwe.M(ave.c6);
            bh2Var.setBackground(L0);
            bwe.j(bh2Var, L0, null, M3, null);
            suc sucVar3 = ducVar.type;
            if (sucVar3 == sucVar2) {
                bh2Var.e(rf6.M0(2131747123, null), "", true, false, false);
            } else if (sucVar3 == sucVar) {
                bh2Var.e(rf6.M0(2131747121, null), "", true, false, false);
            }
            if (rf6.a0) {
                M = pm.M(16.0f);
            } else {
                M = pm.M(8.0f);
            }
            if (rf6.a0) {
                M2 = pm.M(8.0f);
            } else {
                M2 = pm.M(16.0f);
            }
            bh2Var.setPadding(M, 0, M2, 0);
            frameLayout.addView(bh2Var, g2i.e(-1, 48, 51));
            bh2Var.setOnClickListener(new nf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(bfVar);
    }

    public final void e2(int i) {
        suc sucVar;
        boolean z = true;
        int i2 = 0;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                pte pteVar = this.V;
                if (size >= 1) {
                    pteVar.b(rf6.M0(2131746985, null), false);
                } else {
                    pteVar.b(rf6.M0(2131746984, null), false);
                }
            }
        } else if (i == 1) {
            cse cseVar = this.a0;
            if (cseVar != null) {
                if (this.n1 != null) {
                    i2 = 8;
                }
                cseVar.setVisibility(i2);
            }
        } else if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                pte pteVar2 = this.b0;
                if (size2 >= 1) {
                    pteVar2.b(rf6.M0(2131746985, null), false);
                } else {
                    pteVar2.b(rf6.M0(2131746984, null), false);
                }
            }
        } else {
            suc sucVar2 = suc.secureValueTypeDriverLicense;
            suc sucVar3 = suc.secureValueTypeIdentityCard;
            if (i == 2) {
                cse cseVar2 = this.Y;
                if (cseVar2 != null) {
                    duc ducVar = this.J;
                    if (ducVar == null || (!ducVar.selfie_required && (sucVar = ducVar.type) != sucVar3 && sucVar != sucVar2)) {
                        z = false;
                    }
                    suc sucVar4 = ducVar.type;
                    if (sucVar4 != suc.secureValueTypePassport && sucVar4 != suc.secureValueTypeInternalPassport) {
                        cseVar2.a(rf6.M0(2131747100, null), rf6.M0(2131747099, null), z);
                    } else {
                        cseVar2.a(rf6.M0(2131747042, null), rf6.M0(2131747041, null), z);
                    }
                    cse cseVar3 = this.Y;
                    if (this.p1 != null) {
                        i2 = 8;
                    }
                    cseVar3.setVisibility(i2);
                }
            } else if (i == 3 && this.Z != null) {
                suc sucVar5 = this.J.type;
                if (sucVar5 != sucVar3 && sucVar5 != sucVar2) {
                    this.j0.setVisibility(8);
                    this.Z.setVisibility(8);
                    return;
                }
                this.j0.setVisibility(0);
                cse cseVar4 = this.Z;
                if (this.q1 != null) {
                    i2 = 8;
                }
                cseVar4.setVisibility(i2);
            }
        }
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
            qe4.g(e, true);
        }
        hse hseVar = new hse(context);
        this.t0 = hseVar;
        int i5 = ave.V6;
        bwe.Z(hseVar, context, 2131231240, i5);
        this.t0.setPadding(0, pm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, g2i.o(-1, -2));
        b1(true);
        duc ducVar = this.J;
        duc ducVar2 = this.I;
        wue wueVar = null;
        if (ducVar != null) {
            xi5 xi5Var = new xi5(context);
            this.n0 = xi5Var;
            if (this.z0) {
                xi5Var.setText(rf6.M0(2131747108, null));
            } else {
                xi5Var.setText(rf6.M0(2131747007, null));
            }
            xi5 xi5Var2 = this.n0;
            i = ave.X5;
            bwe.h(i, null, xi5Var2);
            this.g0.addView(this.n0, g2i.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, g2i.o(-1, -2));
            cse cseVar = new cse(context);
            this.Y = cseVar;
            rq9 L0 = ave.L0(true);
            xve M = bwe.M(i);
            int i6 = ave.c6;
            xve M2 = bwe.M(i6);
            cseVar.setBackground(L0);
            bwe.j(cseVar, L0, M, M2, null);
            this.g0.addView(this.Y, g2i.o(-1, -2));
            this.Y.setOnClickListener(new q58(this, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, g2i.o(-1, -2));
            boolean z = this.J.selfie_required;
            cse cseVar2 = new cse(context);
            this.Z = cseVar2;
            rq9 L02 = ave.L0(true);
            xve M3 = bwe.M(i);
            xve M4 = bwe.M(i6);
            cseVar2.setBackground(L02);
            bwe.j(cseVar2, L02, M3, M4, null);
            this.Z.a(rf6.M0(2131747004, null), rf6.M0(2131747003, null), z);
            this.g0.addView(this.Z, g2i.o(-1, -2));
            this.Z.setOnClickListener(new q58(this, (byte) 3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, g2i.o(-1, -2));
                cse cseVar3 = new cse(context);
                this.a0 = cseVar3;
                rq9 L03 = ave.L0(true);
                xve M5 = bwe.M(i);
                xve M6 = bwe.M(i6);
                cseVar3.setBackground(L03);
                bwe.j(cseVar3, L03, M5, M6, null);
                this.a0.a(rf6.M0(2131746995, null), rf6.M0(2131746994, null), ducVar2.translation_required);
                this.g0.addView(this.a0, g2i.o(-1, -2));
                this.a0.setOnClickListener(new q58(this, (byte) 4));
            }
            hse hseVar2 = new hse(context);
            this.r0 = hseVar2;
            bwe.Z(hseVar2, context, 2131231238, i5);
            this.r0.setText(rf6.M0(2131747021, null));
            this.g0.addView(this.r0, g2i.o(-1, -2));
            if (this.J.translation_required) {
                xi5 xi5Var3 = new xi5(context);
                this.n0 = xi5Var3;
                xi5Var3.setText(rf6.M0(2131746987, null));
                bwe.h(i, null, this.n0);
                this.g0.addView(this.n0, g2i.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, g2i.o(-1, -2));
                pte pteVar = new pte(context);
                this.b0 = pteVar;
                rq9 L04 = ave.L0(true);
                xve M7 = bwe.M(i);
                xve M8 = bwe.M(i6);
                pteVar.setBackground(L04);
                bwe.j(pteVar, L04, M7, M8, null);
                this.g0.addView(this.b0, g2i.o(-1, -2));
                this.b0.setOnClickListener(new q58(this, (byte) 5));
                hse hseVar3 = new hse(context);
                this.s0 = hseVar3;
                bwe.Z(hseVar3, context, 2131231238, i5);
                if (this.c != 0) {
                    String M0 = rf6.M0(2131747135, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    suc sucVar = this.J.type;
                    if (sucVar == suc.secureValueTypePassport) {
                        String M02 = rf6.M0(2131747145, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (sucVar == suc.secureValueTypeInternalPassport) {
                        String M03 = rf6.M0(2131747148, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (sucVar == suc.secureValueTypeIdentityCard) {
                        String M04 = rf6.M0(2131747150, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (sucVar == suc.secureValueTypeDriverLicense) {
                        String M05 = rf6.M0(2131747151, null);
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
                        spannableStringBuilder.setSpan(new nq4(ave.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, g2i.o(-1, -2));
            }
        } else {
            pte pteVar2 = new pte(context);
            this.v0 = pteVar2;
            rq9 L05 = ave.L0(true);
            int i7 = ave.X5;
            xve M9 = bwe.M(i7);
            xve M10 = bwe.M(ave.c6);
            pteVar2.setBackground(L05);
            bwe.j(pteVar2, L05, M9, M10, null);
            this.v0.b(rf6.M0(2131747002, null), false);
            this.g0.addView(this.v0, g2i.o(-1, -2));
            this.v0.setOnClickListener(new q58(this, (byte) 6));
            hse hseVar4 = new hse(context);
            this.r0 = hseVar4;
            bwe.Z(hseVar4, context, 2131231238, i5);
            this.r0.setText(rf6.M0(2131747001, null));
            this.g0.addView(this.r0, g2i.o(-1, -2));
            i = i7;
        }
        xi5 xi5Var4 = new xi5(context);
        this.n0 = xi5Var4;
        if (this.z0) {
            xi5Var4.setText(rf6.M0(2131747110, null));
        } else {
            xi5Var4.setText(rf6.M0(2131747024, null));
        }
        bwe.h(i, null, this.n0);
        this.g0.addView(this.n0, g2i.o(-1, -2));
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
                a68 a68Var = new a68(context, editTextBoldCursor, (byte) 1);
                a68Var.setWillNotDraw(false);
                this.g0.addView(a68Var, g2i.o(-1, 64));
                int i10 = ave.X5;
                bwe.h(i10, wueVar, a68Var);
                if (i9 == i2 - 1) {
                    View view = new View(context);
                    this.W = view;
                    bwe.h(i10, wueVar, view);
                    this.g0.addView(this.W, g2i.o(-1, 6));
                }
                if (this.z0 && this.J != null && i9 < i8) {
                    a68Var.setVisibility(8);
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                this.c0[i9].setTag(Integer.valueOf(i9));
                this.c0[i9].setSupportRtlHint(true);
                this.c0[i9].setTextSize(1, 16.0f);
                bwe.A(this.c0[i9], ave.B6, null);
                EditTextBoldCursor editTextBoldCursor2 = this.c0[i9];
                int i11 = ave.A6;
                bwe.X(editTextBoldCursor2, i11, null);
                bwe.z(this.c0[i9], ave.F6, null);
                this.c0[i9].setTransformHintToHeader(true);
                this.c0[i9].setBackgroundDrawable(null);
                bwe.v(this.c0[i9], i11, null);
                this.c0[i9].setCursorSize(pm.M(20.0f));
                this.c0[i9].setCursorWidth(1.5f);
                bwe.F(this.c0[i9], ave.e6, ave.f6, ave.j7, null);
                if (i9 != 5 && i9 != 6) {
                    if (i9 != 3 && i9 != 8) {
                        EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                        if (i9 == 4) {
                            editTextBoldCursorArr[i9].setOnTouchListener(new s58(this, (byte) 1));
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
                    this.c0[i9].setOnTouchListener(new s58(this, (byte) 0));
                    this.c0[i9].setInputType(0);
                }
                HashMap hashMap3 = this.x1;
                switch (i9) {
                    case 0:
                        boolean z2 = ducVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                        if (z2) {
                            editTextBoldCursorArr2[i9].setHintText(rf6.M0(2131747033, null));
                        } else {
                            editTextBoldCursorArr2[i9].setHintText(rf6.M0(2131747036, null));
                        }
                        str2 = "first_name";
                        break;
                    case 1:
                        boolean z3 = ducVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                        if (z3) {
                            editTextBoldCursorArr3[i9].setHintText(rf6.M0(2131747037, null));
                        } else {
                            editTextBoldCursorArr3[i9].setHintText(rf6.M0(2131747039, null));
                        }
                        str2 = "middle_name";
                        break;
                    case 2:
                        boolean z4 = ducVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                        if (z4) {
                            editTextBoldCursorArr4[i9].setHintText(rf6.M0(2131746988, null));
                        } else {
                            editTextBoldCursorArr4[i9].setHintText(rf6.M0(2131746990, null));
                        }
                        str2 = "last_name";
                        break;
                    case 3:
                        this.c0[i9].setHintText(rf6.M0(2131747129, null));
                        str2 = "birth_date";
                        break;
                    case 4:
                        this.c0[i9].setHintText(rf6.M0(2131747098, null));
                        str2 = "gender";
                        break;
                    case 5:
                        this.c0[i9].setHintText(rf6.M0(2131747128, null));
                        str2 = "country_code";
                        break;
                    case 6:
                        this.c0[i9].setHintText(rf6.M0(2131747006, null));
                        str2 = "residence_country_code";
                        break;
                    case 7:
                        this.c0[i9].setHintText(rf6.M0(2131747109, null));
                        str3 = "document_no";
                        String str7 = str3;
                        hashMap2 = hashMap3;
                        str2 = str7;
                        break;
                    case 8:
                        this.c0[i9].setHintText(rf6.M0(2131747102, null));
                        str3 = "expiry_date";
                        String str72 = str3;
                        hashMap2 = hashMap3;
                        str2 = str72;
                        break;
                    default:
                        i9++;
                        i8 = 7;
                        wueVar = null;
                }
                U1(hashMap2, this.c0[i9], str2);
                EditTextBoldCursor editTextBoldCursor3 = this.c0[i9];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                if (i9 != 0 && i9 != 2 && i9 != 1) {
                    this.c0[i9].addTextChangedListener(new d68(this, editTextBoldCursor, str2, hashMap2));
                } else {
                    this.c0[i9].addTextChangedListener(new c68(this, editTextBoldCursor, str2, (byte) 1));
                }
                this.c0[i9].setPadding(0, 0, 0, 0);
                EditTextBoldCursor editTextBoldCursor4 = this.c0[i9];
                if (rf6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                editTextBoldCursor4.setGravity(i4 | 16);
                a68Var.addView(this.c0[i9], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                this.c0[i9].setOnEditorActionListener(new t58(this, (byte) 1));
                i9++;
                i8 = 7;
                wueVar = null;
            } else {
                iga igaVar = new iga(context, (dd8) null);
                this.q0 = igaVar;
                this.g0.addView(igaVar, g2i.o(-1, -2));
                xi5 xi5Var5 = new xi5(context);
                this.n0 = xi5Var5;
                bwe.h(ave.X5, null, xi5Var5);
                this.g0.addView(this.n0, g2i.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
                    this.e0[i12] = editTextBoldCursor5;
                    a68 a68Var2 = new a68(context, editTextBoldCursor5, (byte) 2);
                    a68Var2.setWillNotDraw(false);
                    this.g0.addView(a68Var2, g2i.o(-1, 64));
                    int i14 = ave.X5;
                    bwe.h(i14, null, a68Var2);
                    if (i12 == 2) {
                        View view3 = new View(context);
                        this.X = view3;
                        bwe.h(i14, null, view3);
                        this.g0.addView(this.X, g2i.o(-1, 6));
                    }
                    this.e0[i12].setTag(Integer.valueOf(i12));
                    this.e0[i12].setSupportRtlHint(true);
                    this.e0[i12].setTextSize(1, 16.0f);
                    bwe.A(this.e0[i12], ave.B6, null);
                    EditTextBoldCursor editTextBoldCursor6 = this.e0[i12];
                    int i15 = ave.A6;
                    bwe.X(editTextBoldCursor6, i15, null);
                    bwe.z(this.e0[i12], ave.F6, null);
                    this.e0[i12].setTransformHintToHeader(true);
                    this.e0[i12].setBackgroundDrawable(null);
                    bwe.v(this.e0[i12], i15, null);
                    this.e0[i12].setCursorSize(pm.M(20.0f));
                    this.e0[i12].setCursorWidth(1.5f);
                    bwe.F(this.e0[i12], ave.e6, ave.f6, ave.j7, null);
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
                        this.e0[i12].addTextChangedListener(new c68(this, editTextBoldCursor5, str, (byte) 2));
                    }
                    this.e0[i12].setPadding(0, 0, 0, 0);
                    EditTextBoldCursor editTextBoldCursor8 = this.e0[i12];
                    if (rf6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    editTextBoldCursor8.setGravity(i3 | 16);
                    a68Var2.addView(this.e0[i12], g2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i12].setOnEditorActionListener(new t58(this, (byte) 2));
                    i12++;
                }
                hse hseVar5 = new hse(context);
                this.u0 = hseVar5;
                this.g0.addView(hseVar5, g2i.o(-1, -2));
                int i16 = (this.c > 0L ? 1 : (this.c == 0L ? 0 : -1));
                guc gucVar = this.M;
                if (((i16 != 0 || this.J == null) && this.L != null && !this.z0) || gucVar != null) {
                    if (gucVar != null) {
                        S0(gucVar.files);
                        rtc rtcVar = gucVar.front_side;
                        if (rtcVar instanceof stc) {
                            R0((stc) rtcVar, 2);
                        }
                        rtc rtcVar2 = gucVar.reverse_side;
                        if (rtcVar2 instanceof stc) {
                            R0((stc) rtcVar2, 3);
                        }
                        rtc rtcVar3 = gucVar.selfie;
                        if (rtcVar3 instanceof stc) {
                            R0((stc) rtcVar3, 1);
                        }
                        U0(gucVar.translation);
                    }
                    pte pteVar3 = new pte(context);
                    bwe.X(pteVar3.getTextView(), ave.j7, null);
                    rq9 L06 = ave.L0(true);
                    xve M11 = bwe.M(ave.X5);
                    xve M12 = bwe.M(ave.c6);
                    pteVar3.setBackground(L06);
                    bwe.j(pteVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        pteVar3.b(rf6.M0(2131747119, null), false);
                    } else {
                        pteVar3.b(rf6.M0(2131747124, null), false);
                    }
                    this.g0.addView(pteVar3, g2i.o(-1, -2));
                    pteVar3.setOnClickListener(new q58(this, (byte) 2));
                    hse hseVar6 = this.u0;
                    int i17 = ave.V6;
                    bwe.Z(hseVar6, context, 2131231238, i17);
                    iga igaVar2 = new iga(context, (dd8) null);
                    this.p0 = igaVar2;
                    bwe.Z(igaVar2, context, 2131231239, i17);
                    this.g0.addView(this.p0, g2i.o(-1, -2));
                } else {
                    bwe.Z(this.u0, context, 2131231239, ave.V6);
                }
                b2();
                Z0(false);
                return;
            }
        }
    }

    public final void g1(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x68.g1(android.content.Context):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new dwe((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X6));
            i2++;
        }
        for (Map.Entry entry : this.r1.entrySet()) {
            arrayList.add(new dwe((v68) entry.getValue(), 268435456, new Class[]{v68.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        }
        int i3 = ave.X5;
        arrayList.add(new dwe(this.g0, 268435456, new Class[]{cse.class}, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.g0, 268435456, new Class[]{pte.class}, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.g0, 268435456, new Class[]{w68.class}, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new dwe((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                arrayList.add(new dwe(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                arrayList.add(new dwe(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
                arrayList.add(new dwe(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
                arrayList.add(new dwe(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
                i4++;
            }
        } else {
            arrayList.add(new dwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
            arrayList.add(new dwe((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
            arrayList.add(new dwe((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
            arrayList.add(new dwe((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
            arrayList.add(new dwe((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new dwe((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                arrayList.add(new dwe(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                arrayList.add(new dwe(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
                arrayList.add(new dwe(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
                arrayList.add(new dwe(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.j7));
                i++;
            }
        }
        arrayList.add(new dwe(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.ai));
        arrayList.add(new dwe(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(rf6.M0(2131747020, null));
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
            qe4.g(e, true);
        }
        Collections.sort(this.Y0, new wa((byte) 9));
        String str3 = zhf.h(this.currentAccount).f().phone;
        pte pteVar = new pte(context);
        bwe.X(pteVar.getTextView(), ave.k6, null);
        rq9 L0 = ave.L0(true);
        int i = ave.X5;
        xve M = bwe.M(i);
        xve M2 = bwe.M(ave.c6);
        pteVar.setBackground(L0);
        bwe.j(pteVar, L0, M, M2, null);
        pteVar.b(rf6.a0("PassportPhoneUseSame", null, 2131747016, oc8.g().f("+" + str3)), false);
        this.g0.addView(pteVar, g2i.o(-1, -2));
        pteVar.setOnClickListener(new q58(this, (byte) 16));
        hse hseVar = new hse(context);
        this.r0 = hseVar;
        bwe.Z(hseVar, context, 2131231239, ave.V6);
        this.r0.setText(rf6.M0(2131747014, null));
        this.g0.addView(this.r0, g2i.o(-1, -2));
        xi5 xi5Var = new xi5(context);
        this.n0 = xi5Var;
        xi5Var.setText(rf6.M0(2131747017, null));
        bwe.h(i, null, this.n0);
        this.g0.addView(this.n0, g2i.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new rj5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = dd8.j(context, 0);
                this.g0.addView(frameLayout, g2i.o(-1, 50));
                bwe.h(ave.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, g2i.o(-1, 50));
                bwe.h(ave.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            bwe.D(this.c0[i2], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = ave.A6;
            bwe.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            bwe.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(pm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new s58(this, (byte) 3));
                this.c0[i2].setText(rf6.M0(2131752057, null));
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
                bwe.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, g2i.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(pm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], g2i.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new k68(this, (byte) 1));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(rf6.M0(2131746904, null));
                    frameLayout.addView(this.c0[i2], g2i.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new hk2(this, (byte) 3));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, pm.M(6.0f));
                    EditTextBoldCursor editTextBoldCursor3 = this.c0[i2];
                    if (!rf6.a0) {
                        i4 = 3;
                    }
                    editTextBoldCursor3.setGravity(i4);
                    frameLayout.addView(this.c0[i2], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new t58(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new z6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                bwe.h(ave.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            hse hseVar2 = new hse(context);
            this.r0 = hseVar2;
            bwe.Z(hseVar2, context, 2131231239, ave.V6);
            this.r0.setText(rf6.M0(2131747018, null));
            this.g0.addView(this.r0, g2i.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        hse hseVar22 = new hse(context);
        this.r0 = hseVar22;
        bwe.Z(hseVar22, context, 2131231239, ave.V6);
        this.r0.setText(rf6.M0(2131747018, null));
        this.g0.addView(this.r0, g2i.o(-1, -2));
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
        byte[] s = Utilities.s(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(s, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(s, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void k1(final duc ducVar, final duc ducVar2, final ArrayList arrayList, final boolean z, final r58 r58Var, final u58 u58Var, final boolean z2) {
        if (ducVar == null) {
            return;
        }
        dwd dwdVar = new dwd();
        if (z2 && ducVar2 != null) {
            dwdVar.types.add(ducVar2.type);
        } else {
            if (z) {
                dwdVar.types.add(ducVar.type);
            }
            if (ducVar2 != null) {
                dwdVar.types.add(ducVar2.type);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dwdVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new cc7(x68.this, jxbVar, u58Var, z2, ducVar2, ducVar, z, arrayList, r58Var));
            }
        });
    }

    public final hm2 l1(byte[] bArr) {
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
        byte[] o = Utilities.o(length, bArr3, 0);
        byte[] s = Utilities.s(r1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(s, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(s, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.i1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.i1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.g1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] s2 = Utilities.s(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(s2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(s2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(r1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        hm2 hm2Var = new hm2((byte) 12, false);
        hm2Var.d = bArr3;
        hm2Var.b = bArr11;
        hm2Var.e = o;
        hm2Var.c = r1;
        hm2Var.f = new n2a(bArr4, bArr5);
        return hm2Var;
    }

    public final void m1(Bundle bundle, ahd ahdVar, boolean z) {
        bundle.putString("phoneHash", ahdVar.phone_code_hash);
        igd igdVar = ahdVar.next_type;
        if (igdVar == igd.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (igdVar == igd.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (igdVar == igd.codeTypeSms) {
            bundle.putInt("nextType", 2);
        }
        int i = ahdVar.timeout;
        if (i == 0) {
            i = 60;
            ahdVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        ogd ogdVar = ahdVar.type;
        if (ogdVar instanceof qgd) {
            bundle.putInt("type", 4);
            bundle.putInt("length", ahdVar.type.length);
            V1(bundle, 2, z);
        } else if (ogdVar instanceof tgd) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", ahdVar.type.pattern);
            V1(bundle, 1, z);
        } else if (ogdVar instanceof xgd) {
            bundle.putInt("type", 2);
            bundle.putInt("length", ahdVar.type.length);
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
            sb.append(((m2a) arrayList.get(i3)).b.id);
        }
        m2a m2aVar = this.p1;
        if (m2aVar != null) {
            sb.append(m2aVar.b.id);
        }
        m2a m2aVar2 = this.q1;
        if (m2aVar2 != null) {
            sb.append(m2aVar2.b.id);
        }
        m2a m2aVar3 = this.n1;
        if (m2aVar3 != null) {
            sb.append(m2aVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((m2a) arrayList2.get(i4)).b.id);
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
                        Toast.makeText(getParentActivity(), rf6.M0(2131743246, null), 0).show();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            d1();
            s12 s12Var = this.V0;
            if (s12Var != null) {
                s12Var.s1.E0(i, intent, this.U0);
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
                iqa[] iqaVarArr = this.N1;
                iqaVarArr[b].c(true);
                for (iqa iqaVar : iqaVarArr) {
                    if (iqaVar != null) {
                        iqaVar.f();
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
        ws7.f(this.currentAccount).b(this, ws7.W1);
        ws7.f(this.currentAccount).b(this, ws7.X1);
        ws7.f(this.currentAccount).b(this, ws7.r0);
        ws7.f(this.currentAccount).b(this, ws7.t0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.W1);
        ws7.f(this.currentAccount).n(this, ws7.X1);
        ws7.f(this.currentAccount).n(this, ws7.r0);
        ws7.f(this.currentAccount).n(this, ws7.t0);
        int i = 0;
        V0(false);
        s12 s12Var = this.V0;
        if (s12Var != null) {
            s12Var.d();
            this.V0.B0();
        }
        if (this.b == 7) {
            while (true) {
                iqa[] iqaVarArr = this.N1;
                if (i >= iqaVarArr.length) {
                    break;
                }
                iqa iqaVar = iqaVarArr[i];
                if (iqaVar != null) {
                    iqaVar.f();
                }
                i++;
            }
            bf bfVar = this.O1;
            if (bfVar != null) {
                try {
                    bfVar.dismiss();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        s12 s12Var = this.V0;
        if (s12Var != null) {
            s12Var.E0();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        s12 s12Var;
        pte pteVar;
        int i2 = this.b;
        if ((i2 == 1 || i2 == 2) && (s12Var = this.V0) != null) {
            if (i == 17) {
                s12Var.s1.k0(false);
            } else if (i == 21) {
                if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131689472, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131746844, null);
                    alertDialog$Builder.g(rf6.M0(2131746832, null), new u58(this, (byte) 0));
                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                    alertDialog$Builder.o();
                }
            } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                Q1(0);
            } else if (i == 22 && iArr != null && iArr.length > 0 && iArr[0] == 0 && (pteVar = this.v0) != null) {
                pteVar.callOnClick();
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
        s12 s12Var = this.V0;
        if (s12Var != null) {
            s12Var.F0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
            this.c0[0].requestFocus();
            pm.J3(this.c0[0]);
            pm.i3(new r58(this, (byte) 0), 200L);
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        try {
            ScrollView scrollView = this.f0;
            boolean z2 = false;
            if (scrollView != null) {
                pm.z3(scrollView, ave.v0(null, ave.m8, false));
            }
            int i = this.b;
            if (i != 2 && i != 1) {
                z = false;
            } else {
                z = true;
            }
            int v0 = ave.v0(null, ave.e6, false);
            int v02 = ave.v0(null, ave.f6, false);
            int v03 = ave.v0(null, ave.j7, false);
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
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            pm.h3(new r58(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    pm.J3(this.c0[0]);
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
                pm.J3(this.c0[0]);
            }
        } else if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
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

    public final guc t1(duc ducVar, boolean z) {
        String[] strArr;
        if (ducVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                guc gucVar = this.H.values.get(i);
                if (ducVar.type == gucVar.type) {
                    if (z) {
                        if (!ducVar.selfie_required || (gucVar.selfie instanceof stc)) {
                            if (!ducVar.translation_required || !gucVar.translation.isEmpty()) {
                                if (!v1(ducVar.type) || !gucVar.files.isEmpty()) {
                                    if (!w1(ducVar.type) || (gucVar.front_side instanceof stc)) {
                                        suc sucVar = ducVar.type;
                                        if ((sucVar != suc.secureValueTypeDriverLicense && sucVar != suc.secureValueTypeIdentityCard) || (gucVar.reverse_side instanceof stc)) {
                                            if (sucVar != suc.secureValueTypePersonalDetails) {
                                                if (sucVar == suc.secureValueTypeAddress) {
                                                    strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                                                }
                                            } else {
                                                strArr = ducVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                                            }
                                            try {
                                                qtc qtcVar = gucVar.data;
                                                JSONObject jSONObject = new JSONObject(i1(qtcVar.data, j1(qtcVar.secret, qtcVar.data_hash), gucVar.data.data_hash));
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
                    return gucVar;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean u1(suc sucVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == sucVar) {
                return false;
            }
        }
        return true;
    }

    public final void x1(m2a m2aVar, int i, v68 v68Var, String str) {
        String str2 = m2aVar.c;
        this.r1.remove(m2aVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(v68Var);
        } else if (i == 4) {
            this.o1.remove(m2aVar);
            this.l0.removeView(v68Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(v68Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(v68Var);
        } else {
            this.m1.remove(m2aVar);
            this.h0.removeView(v68Var);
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
                le4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final void y1() {
        dwd dwdVar = new dwd();
        for (int i = 0; i < this.H.values.size(); i++) {
            dwdVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dwdVar, new v58(this, (byte) 2));
    }

    public final void z1() {
        j4h.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(zhf.h(this.currentAccount).d()));
    }

    public x68(int i, tdd tddVar, led ledVar, duc ducVar, guc gucVar, duc ducVar2, guc gucVar2, HashMap hashMap, HashMap hashMap2) {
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
        this.H1 = new e68(this);
        this.b = i;
        this.H = tddVar;
        this.I = ducVar;
        if (ducVar != null) {
            this.y0 = ducVar.native_names;
        }
        this.L = gucVar;
        this.J = ducVar2;
        this.M = gucVar2;
        this.N = ledVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new iqa[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        if (i == 5) {
            if (zhf.h(this.currentAccount).n0 != null && zhf.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = zhf.h(this.currentAccount).n0;
                this.T0 = zhf.h(this.currentAccount).o0;
            }
            led ledVar2 = this.N;
            if (ledVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.m0(ledVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (oia.e0 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.hash = oia.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mf1((byte) 5));
            }
        }
    }
}
