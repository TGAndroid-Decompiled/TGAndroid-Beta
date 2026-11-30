package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class zh4 implements ana, i09, r9, wl5, tha, ab8, j08, l2a, lj2, ckc, mt3, uy2, ny8, l44, kh8, l43, pc8, pic, z11, bwb, o7, rp5 {
    public static zh4 c;
    public static zh4 d;
    public final byte a;
    public Object b;

    public zh4(String str, Charset charset) {
        int i;
        int i2;
        this.a = (byte) 18;
        lt3 lt3Var = new lt3(str, charset);
        CharsetEncoder[] charsetEncoderArr = lt3Var.a;
        int i3 = 0;
        int i4 = -1;
        if (charsetEncoderArr.length == 1) {
            this.b = new int[str.length()];
            while (i3 < ((int[]) this.b).length) {
                char charAt = str.charAt(i3);
                int[] iArr = (int[]) this.b;
                if (charAt == 65535) {
                    charAt = 1000;
                }
                iArr[i3] = charAt;
                i3++;
            }
            return;
        }
        int length = str.length();
        pi7[][] pi7VarArr = (pi7[][]) Array.newInstance(pi7.class, length + 1, charsetEncoderArr.length);
        F(str, lt3Var, pi7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                pi7 pi7Var = pi7VarArr[i5][i6];
                if (pi7Var != null && i5 < length) {
                    F(str, lt3Var, pi7VarArr, i5, pi7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                pi7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            pi7 pi7Var2 = pi7VarArr[length][i9];
            if (pi7Var2 != null && (i2 = pi7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            pi7 pi7Var3 = pi7VarArr[length][i4];
            while (pi7Var3 != null) {
                pi7 pi7Var4 = pi7Var3.c;
                int i10 = pi7Var3.b;
                char c2 = pi7Var3.a;
                if (c2 == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (pi7Var4 == null) {
                    i = 0;
                } else {
                    i = pi7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(lk1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                pi7Var3 = pi7Var4;
            }
            int size = arrayList.size();
            int[] iArr2 = new int[size];
            while (i3 < size) {
                iArr2[i3] = ((Integer) arrayList.get(i3)).intValue();
                i3++;
            }
            this.b = iArr2;
            return;
        }
        llb.g(uv6.o("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void F(String str, lt3 lt3Var, pi7[][] pi7VarArr, int i, pi7 pi7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = lt3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = lt3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                pi7 pi7Var2 = new pi7(charAt, lt3Var, i2, pi7Var);
                pi7[] pi7VarArr2 = pi7VarArr[i + 1];
                pi7 pi7Var3 = pi7VarArr2[i2];
                if (pi7Var3 == null || pi7Var3.d > pi7Var2.d) {
                    pi7VarArr2[i2] = pi7Var2;
                }
            }
            i2++;
        }
    }

    public static zh4 K(boolean z) {
        if (z) {
            zh4 zh4Var = d;
            if (zh4Var == null) {
                Point point = hl.q;
                zh4 zh4Var2 = new zh4("pip_round_", point.x, point.y);
                d = zh4Var2;
                return zh4Var2;
            }
            return zh4Var;
        }
        zh4 zh4Var3 = c;
        if (zh4Var3 == null) {
            Point point2 = hl.q;
            zh4 zh4Var4 = new zh4("pip_floating_", point2.x, point2.y);
            c = zh4Var4;
            return zh4Var4;
        }
        return zh4Var3;
    }

    @Override
    public final void A(String str) {
        ((yc8) this.b).l0(str);
    }

    @Override
    public final boolean B() {
        if (hl.D3()) {
            ((lb5) this.b).d1().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void B0(float f, int i) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar != null && (arrayList = zbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zbb) zp8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void C(long j, boolean z) {
        zp8 zp8Var = (zp8) this.b;
        if (!z) {
            zp8Var.m(j);
            return;
        }
        jjc jjcVar = zp8Var.e;
        if (jjcVar != null) {
            jjcVar.p0(j, true);
        } else if (zp8Var.i()) {
            zp8Var.F.m(j, true);
        } else {
            jjc jjcVar2 = zp8Var.E;
            if (jjcVar2 != null) {
                jjcVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void D() {
        h74 h74Var = ((jp6) this.b).Y;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override
    public final void D1(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        ql6Var.m(false, false, f);
        ql6Var.invalidate();
    }

    @Override
    public final void E(float f) {
        pf8 pf8Var = (pf8) this.b;
        fa8.e(pf8Var.F1).k(String.valueOf(w01.a.indexOf(pf8Var.M0.getCurrentBrush())), f);
        fkb fkbVar = pf8Var.A1;
        fkbVar.c = f;
        pf8Var.u0(fkbVar, null);
    }

    @Override
    public final void E1(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.E = f;
        zbbVar.j = true;
        zp8Var.w(true);
    }

    @Override
    public final void F0(boolean z) {
        ((pb8) this.b).c.setAspectLock(z);
    }

    public final void H(int r23, int r24, defpackage.ob3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh4.H(int, int, ob3):void");
    }

    @Override
    public final void H0(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.P = f;
        zp8Var.b();
    }

    @Override
    public final t44 J() {
        return ((ueb) this.b).z0;
    }

    @Override
    public final void L() {
        RectF rectF = ProfileActivity.Z6;
        dy9.d(new wl8((ProfileActivity) this.b, (byte) 4));
    }

    public final uq6 M(ou4 ou4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        gv4 gv4Var = (gv4) sparseArray.get(ou4Var.a);
        if (gv4Var == null) {
            int i = ou4Var.b;
            int i2 = ou4Var.a;
            long j = ou4Var.d;
            String str = ou4Var.e;
            gv4Var = new gv4(ou4Var, new uq6(i, i2, ou4Var.f, ou4Var.g, ou4Var.h, ou4Var.i, j, ou4Var.j, str, ou4Var.c));
            sparseArray.put(i2, gv4Var);
        }
        return gv4Var.b;
    }

    public final void N(int i, long j) {
        do6 do6Var = (do6) this.b;
        boolean z = false;
        if (i != 136) {
            if (i != 137) {
                if (i != 145) {
                    if (i != 146) {
                        if (i != 240) {
                            if (i != 241) {
                                if (i != 20529) {
                                    if (i != 20530) {
                                        if (i != 29636) {
                                            if (i != 29637) {
                                                switch (i) {
                                                    case 131:
                                                        int i2 = (int) j;
                                                        if (i2 != 1) {
                                                            if (i2 != 2) {
                                                                if (i2 != 17) {
                                                                    if (i2 != 33) {
                                                                        do6Var.h(i);
                                                                        do6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    do6Var.h(i);
                                                                    do6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                do6Var.h(i);
                                                                do6Var.B.f = 3;
                                                                return;
                                                            }
                                                            do6Var.h(i);
                                                            do6Var.B.f = 1;
                                                            return;
                                                        }
                                                        do6Var.h(i);
                                                        do6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        zn6 k = do6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        do6Var.X = do6Var.p(j);
                                                        return;
                                                    case 159:
                                                        do6Var.h(i);
                                                        do6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        do6Var.h(i);
                                                        do6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!do6Var.C) {
                                                            do6Var.g(i);
                                                            do6Var.H = do6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        do6Var.h(i);
                                                        do6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        do6Var.h(i);
                                                        do6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        do6Var.T = do6Var.p(j);
                                                        return;
                                                    case 238:
                                                        do6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!do6Var.C) {
                                                            do6Var.g(i);
                                                            do6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        do6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        do6Var.h(i);
                                                        do6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw l18.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw l18.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw l18.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw l18.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw l18.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        do6Var.E = j + do6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        do6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        do6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                do6Var.B.z = 1;
                                                                return;
                                                            }
                                                            do6Var.B.z = 2;
                                                            return;
                                                        }
                                                        do6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        do6Var.h(i);
                                                        do6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        do6Var.h(i);
                                                        do6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        do6Var.h(i);
                                                        do6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        do6Var.h(i);
                                                        co6 co6Var = do6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        co6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        do6Var.h(i);
                                                        do6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        do6Var.h(i);
                                                        do6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        do6Var.h(i);
                                                        do6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        do6Var.h(i);
                                                        do6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        do6Var.h(i);
                                                        do6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        do6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        do6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        do6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                do6Var.B.u = 2;
                                                                return;
                                                            }
                                                            do6Var.B.u = 1;
                                                            return;
                                                        }
                                                        do6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        do6Var.h(i);
                                                        do6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        do6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                do6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        do6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                do6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                do6Var.h(i);
                                                                int g = lm2.g((int) j);
                                                                if (g != -1) {
                                                                    do6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                do6Var.h(i);
                                                                int f = lm2.f((int) j);
                                                                if (f != -1) {
                                                                    do6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                do6Var.h(i);
                                                                do6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                do6Var.h(i);
                                                                do6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            do6Var.h(i);
                                            do6Var.B.e = j;
                                            return;
                                        }
                                        do6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw l18.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw l18.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!do6Var.C) {
                                do6Var.g(i);
                                if (do6Var.J == -1) {
                                    do6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!do6Var.C) {
                            do6Var.g(i);
                            if (do6Var.K == -1) {
                                do6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    do6Var.k(i).c = j;
                    return;
                }
                do6Var.k(i).b = j;
                return;
            }
            do6Var.k(i).e = j;
            return;
        }
        do6Var.h(i);
        co6 co6Var2 = do6Var.B;
        if (j == 1) {
            z = true;
        }
        co6Var2.b0 = z;
    }

    public final ou4 O(uq6 uq6Var) {
        gv4 gv4Var = (gv4) ((SparseArray) this.b).get(uq6Var.C);
        if (gv4Var != null && gv4Var.b == uq6Var) {
            return gv4Var.a;
        }
        return null;
    }

    @Override
    public final void O1(float f, int i) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar != null && (arrayList = zbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zbb) zp8Var.d.T.get(i)).W = f;
        }
    }

    public final void P(oj6 oj6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        zj6 zj6Var = (zj6) this.b;
        boolean z5 = true;
        zj6Var.O = true;
        ak6 ak6Var = zj6Var.h0;
        ak6Var.K = false;
        ak6Var.A1(0, false);
        if (hl.M1()) {
            if (ak6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (ak6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && ak6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && ak6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            wj6 wj6Var = zj6Var.a;
            if (wj6Var != null && "888".equals(wj6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (ak6Var.w) {
                ak6Var.r.clear();
                if (!z) {
                    ak6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    ak6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    ak6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    ak6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ak6Var.r.isEmpty()) {
                    SharedPreferences e1 = ef7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !ak6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ak6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ak6Var.getParentActivity().requestPermissions((String[]) ak6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                    alertDialog$Builder.j(xd6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    id idVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        idVar.U = xd6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        idVar.U = xd6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        idVar.U = xd6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = xrb.L5;
                    alertDialog$Builder.l(i2, 46, xrb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ak6Var.h = ak6Var.showDialog(idVar);
                    zj6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        yj6 yj6Var = new yj6((byte) 0, this, oj6Var);
        int i4 = oj6.G;
        oj6Var.h.f(z5, z5);
        hl.e3(yj6Var, 400L);
    }

    @Override
    public final void P1(float f) {
        zbb zbbVar = ((zp8) this.b).d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.a0 = f;
        zbbVar.j = true;
    }

    public final void Q(fy6 fy6Var, kx6 kx6Var, ArrayList arrayList) {
        s15 s15Var = (s15) this.b;
        if (fy6Var == s15Var.y && kx6Var != null) {
            ny6 ny6Var = s15Var.x.a;
            String d2 = kx6Var.d();
            oy6 oy6Var = new oy6(ny6Var, d2, s15Var.b(ny6Var, d2), false);
            oy6Var.i(kx6Var);
            if (s15Var.d != oy6Var) {
                s15Var.h(s15Var, oy6Var, s15Var.y, 3, s15Var.x, arrayList);
                s15Var.x = null;
                s15Var.y = null;
            }
        } else if (fy6Var == s15Var.e) {
            if (kx6Var != null) {
                s15Var.n(s15Var.d, kx6Var);
            }
            s15Var.d.n(arrayList);
        }
    }

    @Override
    public final TextureView R() {
        return null;
    }

    public final void S(String str, Bitmap bitmap) {
        ps psVar = MediaMetadataCompat.d;
        if (psVar.containsKey(str) && ((Integer) psVar.get(str)).intValue() != 2) {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void S0(boolean z) {
        ob8 ob8Var = ((pb8) this.b).a;
        if (ob8Var != null) {
            ((be8) ob8Var).b(z);
        }
    }

    @Override
    public final void S1() {
        ((zp8) this.b).p(null);
    }

    public final void T(long j) {
        ps psVar = MediaMetadataCompat.d;
        if (psVar.containsKey("android.media.metadata.DURATION") && ((Integer) psVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            wd6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        }
    }

    @Override
    public final boolean T0(float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        View view = null;
        ql6Var.P = null;
        int childCount = ql6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ql6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !ql6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void U(String str, String str2) {
        ps psVar = MediaMetadataCompat.d;
        if (psVar.containsKey(str) && ((Integer) psVar.get(str)).intValue() != 1) {
            wd6.i(uv6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final void V() {
        zp8 zp8Var = (zp8) this.b;
        zp8Var.s(null, null, true);
        qfb qfbVar = ((ffb) zp8Var).D0;
        ffb ffbVar = qfbVar.Y0;
        if (ffbVar != null) {
            ffbVar.s(null, null, true);
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            uebVar.n0();
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null) {
            gfbVar.setHasRoundVideo(false);
        }
        zbb zbbVar = qfbVar.L1;
        if (zbbVar != null) {
            File file = zbbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zbbVar = qfbVar.L1;
                zbbVar.o0 = null;
            }
            if (zbbVar.p0 != null) {
                try {
                    new File(qfbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                qfbVar.L1.p0 = null;
            }
        }
    }

    public final void W(long j, int i, long j2) {
        do6 do6Var = (do6) this.b;
        do6Var.q0.getClass();
        if (i != 128) {
            if (i != 160) {
                if (i != 174) {
                    if (i != 187) {
                        if (i != 19899) {
                            if (i != 20533) {
                                if (i != 408125543) {
                                    if (i != 475249515) {
                                        if (i != 524531317) {
                                            if (i != 182) {
                                                if (i == 183 && !do6Var.C) {
                                                    do6Var.g(i);
                                                    do6Var.I = -1;
                                                    do6Var.J = -1L;
                                                    do6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            do6Var.A = obj;
                                            return;
                                        } else if (do6Var.P != -1 && !do6Var.S) {
                                            do6Var.Q = true;
                                            return;
                                        } else {
                                            do6Var.m();
                                            return;
                                        }
                                    } else if (!do6Var.C) {
                                        do6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = do6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw l18.a("Multiple Segment elements not supported", null);
                                }
                                do6Var.u = j;
                                do6Var.t = j2;
                                return;
                            }
                            do6Var.h(i);
                            do6Var.B.j = true;
                            return;
                        }
                        do6Var.D = -1;
                        do6Var.E = -1L;
                        return;
                    } else if (!do6Var.C) {
                        do6Var.g(i);
                        do6Var.H = -9223372036854775807L;
                        return;
                    } else {
                        return;
                    }
                }
                ?? obj2 = new Object();
                obj2.o = -1;
                obj2.p = -1;
                obj2.q = -1;
                obj2.r = -1;
                obj2.s = -1;
                obj2.t = 0;
                obj2.u = -1;
                obj2.v = 0.0f;
                obj2.w = 0.0f;
                obj2.x = 0.0f;
                obj2.y = null;
                obj2.z = -1;
                obj2.A = -1;
                obj2.B = -1;
                obj2.C = -1;
                obj2.D = 1000;
                obj2.E = 200;
                obj2.F = -1.0f;
                obj2.G = -1.0f;
                obj2.H = -1.0f;
                obj2.I = -1.0f;
                obj2.J = -1.0f;
                obj2.K = -1.0f;
                obj2.L = -1.0f;
                obj2.M = -1.0f;
                obj2.N = -1.0f;
                obj2.O = -1.0f;
                obj2.Q = 1;
                obj2.R = -1;
                obj2.S = -1;
                obj2.T = 8000;
                obj2.U = 0L;
                obj2.V = 0L;
                obj2.X = false;
                obj2.b0 = true;
                obj2.c0 = "eng";
                do6Var.B = obj2;
                obj2.a = do6Var.y;
                return;
            }
            do6Var.f0 = false;
            do6Var.g0 = 0L;
            return;
        }
        do6Var.k(i).h = null;
        do6Var.k(i).i = null;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        hl.r(ql6Var.I);
        ql6.k(ql6Var);
        ql6Var.m(true, false, f);
        ql6Var.invalidate();
        ql6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void X(boolean z, float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar != null) {
            zbbVar.Z = f;
            zbbVar.j = true;
            jjc jjcVar = zp8Var.e;
            if (jjcVar != null && jjcVar.U() != -9223372036854775807L) {
                zp8Var.m(f * ((float) zp8Var.e.U()));
            }
        }
    }

    @Override
    public final void X0() {
        ob8 ob8Var = ((pb8) this.b).a;
        if (ob8Var != null) {
            PhotoViewer photoViewer = ((be8) ob8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final void Y(int i, String str) {
        do6 do6Var = (do6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            do6Var.h(i);
                            do6Var.B.c0 = str;
                            return;
                        }
                        do6Var.h(i);
                        do6Var.B.b = str;
                        return;
                    }
                    do6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw l18.a("DocType " + str + " not supported", null);
                } else {
                    do6Var.y = str.equals("webm");
                    return;
                }
            }
            do6Var.h(i);
            do6Var.B.c = str;
            return;
        }
        do6Var.k(i).h = str;
    }

    @Override
    public final boolean Y1() {
        return true;
    }

    public final void Z(nv4 nv4Var, fv4 fv4Var) {
        boolean z;
        ou4 ou4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            gv4 gv4Var = (gv4) ((SparseArray) this.b).valueAt(size);
            ou4 ou4Var2 = gv4Var.a;
            ou4 b = nv4Var.b(ou4Var2.a, ou4Var2.c);
            if (b == null) {
                b = nv4Var.b(gv4Var.a.a, !ou4Var.c);
            }
            if (b == null) {
                if (!fv4Var.c(gv4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (b != gv4Var.a) {
                uq6 uq6Var = gv4Var.b;
                if (TextUtils.equals(uq6Var.I, b.e) && uq6Var.H == b.j && uq6Var.D == b.d) {
                    z = false;
                } else {
                    z = true;
                }
                uq6Var.B = b.b;
                uq6Var.D = b.d;
                uq6Var.I = b.e;
                uq6Var.J = b.f;
                uq6Var.E = b.g;
                uq6Var.F = b.h;
                uq6Var.G = b.i;
                uq6Var.H = b.j;
                if (z) {
                    synchronized (uq6Var) {
                        uq6Var.V = false;
                        uq6Var.W = false;
                        uq6Var.m = 0L;
                        uq6Var.P = 0L;
                        uq6Var.b = b.c;
                    }
                }
                gv4Var.a = b;
            } else {
                continue;
            }
        }
    }

    @Override
    public final void Z1(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.t0 = f;
        zbbVar.j = true;
        zp8Var.y(true);
    }

    @Override
    public final void b() {
        yc8 yc8Var = (yc8) this.b;
        yc8Var.a.b0();
        yc8Var.b.b0();
    }

    @Override
    public final void b0(a77 a77Var) {
        ((agb) ((t98) this.b).G1).f(false);
    }

    @Override
    public final void b1(long j) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.r0 = j;
        zbbVar.j = true;
        zp8Var.y(true);
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar != null && (arrayList = zbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zbb) zp8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        ((gh8) this.b).g(true, k11Var, fv0Var, d52Var);
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!i(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                js3.g(String.valueOf(i));
                return (char) 0;
            }
            wd6.i(se4.o(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        js3.g(String.valueOf(i));
        return (char) 0;
    }

    @Override
    public final void d() {
        ueb uebVar = (ueb) this.b;
        uebVar.C0(null, true);
        if (uebVar.C0) {
            qfb qfbVar = uebVar.u2;
            qfbVar.d1.f.d();
            qfbVar.l0(-1, false, true);
            uebVar.C0 = false;
        }
        uebVar.N0(false);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void e1(boolean z) {
        gt9 gt9Var;
        qfb qfbVar = ((ffb) ((zp8) this.b)).D0;
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            gt9 gt9Var2 = null;
            if (!z) {
                if (uebVar.getSelectedEntity() instanceof gt9) {
                    qfbVar.w1.C0(null, true);
                }
            } else if (!(uebVar.getSelectedEntity() instanceof gt9)) {
                c08 c08Var = qfbVar.w1.H0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < c08Var.getChildCount()) {
                        View childAt = c08Var.getChildAt(i2);
                        if (childAt instanceof gt9) {
                            gt9Var = (gt9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        gt9Var = null;
                        break;
                    }
                }
                if (gt9Var != null) {
                    ueb uebVar2 = qfbVar.w1;
                    c08 c08Var2 = uebVar2.H0;
                    while (true) {
                        if (i >= c08Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = c08Var2.getChildAt(i);
                        if (childAt2 instanceof gt9) {
                            gt9Var2 = (gt9) childAt2;
                            break;
                        }
                        i++;
                    }
                    uebVar2.C0(gt9Var2, true);
                }
            }
        }
    }

    @Override
    public final void f(int i) {
        ul2 ul2Var = ((zp8) this.b).F;
        if (ul2Var != null) {
            ArrayList arrayList = ul2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tl2 tl2Var = (tl2) obj;
                if (tl2Var.a == i) {
                    tl2Var.b.e(true, 1.0f);
                    ul2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void g(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        ql6Var.m(false, true, f);
        hl.e3(ql6Var.I, 450L);
        View view2 = ql6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        ql6Var.P = null;
        ql6Var.invalidate();
        ql6Var.R.a(false, true);
    }

    @Override
    public final void g2(long j) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.D = j;
        zbbVar.j = true;
        zp8Var.w(true);
    }

    @Override
    public final float get() {
        pf8 pf8Var = (pf8) this.b;
        w01 currentBrush = pf8Var.M0.getCurrentBrush();
        int i = pf8Var.F1;
        if (currentBrush == null) {
            return fa8.e(i).i;
        }
        return fa8.e(i).f(String.valueOf(w01.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final int h(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (i(i)) {
                return iArr[i] - 256;
            }
            wd6.i(se4.o(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        js3.g(String.valueOf(i));
        return 0;
    }

    @Override
    public final boolean i(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 > 255 && i2 <= 999) {
                    return true;
                }
                return false;
            }
        }
        js3.g(String.valueOf(i));
        return false;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void j() {
        ((qs7) this.b).a();
    }

    @Override
    public final void k(Object obj) {
        int i;
        Map map = (Map) obj;
        mr4 mr4Var = (mr4) this.b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = ir4Var.a;
        if (mr4Var.c.p(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final void m(ArrayList arrayList) {
        ((cq5) this.b).e(arrayList, false);
    }

    @Override
    public final void m0(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.s0 = f;
        zbbVar.j = true;
        zp8Var.y(true);
    }

    @Override
    public final void n(a77 a77Var) {
        ((agb) ((t98) this.b).G1).f(true);
    }

    @Override
    public final void o(boolean z, float f) {
        String a0;
        ua6 ua6Var = (ua6) this.b;
        wa6 wa6Var = ua6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != oa6.c()) {
            oa6.g = xxe.b(round, 0, 100);
            oa6.k();
            oa6.d(false);
            wa6Var.c0();
            ArrayList arrayList = wa6Var.s;
            if (arrayList.isEmpty()) {
                wa6Var.b0();
            } else if (arrayList.size() >= 2) {
                if (oa6.c() <= 0) {
                    a0 = xd6.M0(2131748617, null);
                } else if (oa6.c() >= 100) {
                    a0 = xd6.M0(2131748616, null);
                } else {
                    a0 = xd6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(oa6.c())));
                }
                arrayList.set(1, new qa6(2, 0, 0, 0, a0));
                wa6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ua6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        jp6 jp6Var = (jp6) this.b;
        Surface surface = jp6Var.v1;
        if (surface != null) {
            jp6Var.c1.s(surface);
            jp6Var.y1 = true;
        }
    }

    @Override
    public final void p(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ((gh8) this.b).g(false, k11Var, l11Var, gwVar);
    }

    @Override
    public final void p1(float f, int i) {
        ArrayList arrayList;
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar != null && (arrayList = zbbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zbb) zp8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void q() {
        jp6 jp6Var = (jp6) this.b;
        if (jp6Var.v1 != null) {
            jp6Var.Y0(0, 1);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        ql6 ql6Var = (ql6) this.b;
        ql6.n(view, f, f2);
        ql6Var.m(false, true, f);
        hl.e3(ql6Var.I, 450L);
        ql6Var.P = null;
        ql6Var.invalidate();
        ql6Var.R.a(false, true);
    }

    @Override
    public final void s(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.u0 = f;
        zbbVar.j = true;
        zp8Var.b();
    }

    @Override
    public final void s1(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.F = f;
        zbbVar.j = true;
        zp8Var.w(true);
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!i(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    wd6.i(se4.o(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        js3.g(String.valueOf(i));
        return null;
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        pw8 pw8Var = ((sw8) this.b).h.H0;
        if (pw8Var != null) {
            pw8Var.d();
        }
    }

    @Override
    public final void t0() {
        ob8 ob8Var = ((pb8) this.b).a;
        if (ob8Var != null) {
            ((be8) ob8Var).a.f0.invalidate();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (i(i)) {
                        sb.append("ECI(");
                        sb.append(h(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((cq5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void v(ry2 ry2Var) {
        eo7 eo7Var = (eo7) this.b;
        eo7Var.x1 = true;
        String str = ry2Var.c;
        eo7Var.H1.setText(str);
        eo7Var.H0(str, ry2Var);
        eo7Var.x1 = false;
        hl.e3(new qg7(this, (byte) 6), 300L);
        eo7Var.J1.requestFocus();
        do7 do7Var = eo7Var.J1;
        do7Var.setSelection(do7Var.length());
    }

    @Override
    public final void v0(boolean z) {
        zp8 zp8Var = (zp8) this.b;
        if (zp8Var.i()) {
            zp8Var.F.getClass();
        }
        zp8Var.x(-4, z);
    }

    @Override
    public final void y(float f) {
        zp8 zp8Var = (zp8) this.b;
        zbb zbbVar = zp8Var.d;
        if (zbbVar == null) {
            return;
        }
        zbbVar.G = f;
        zbbVar.j = true;
        zp8Var.b();
    }

    @Override
    public final void a(fkc fkcVar) {
    }

    @Override
    public final void e(ys7 ys7Var) {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final Object mo8get() {
        mj4 mj4Var = (mj4) ((h44) this.b).b;
        mj4Var.getClass();
        oda odaVar = oda.a;
        return oda.a(mj4Var);
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    public zh4(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                return;
            case 16:
                this.b = new Bundle();
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public zh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zh4(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 16;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        wz6.C(bundle);
    }

    public zh4(String str, int i, int i2) {
        this.a = (byte) 2;
        this.b = a.b.getSharedPreferences(b00.h(i, i2, str, "_"), 0);
    }
}
