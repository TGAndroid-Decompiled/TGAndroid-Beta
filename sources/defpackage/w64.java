package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.p;
public final class w64 implements gra, t49, t9, hp5, vla, gf8, u49, o48, k6a, al2, moc, iv3, n03, ii9, tg8, p2a, ty7, rnc, qkb {
    public static w64 c;
    public static w64 d;
    public final byte a;
    public Object b;

    public w64(String str, Charset charset) {
        int i;
        int i2;
        this.a = (byte) 21;
        hv3 hv3Var = new hv3(str, charset);
        CharsetEncoder[] charsetEncoderArr = hv3Var.a;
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
        ul7[][] ul7VarArr = (ul7[][]) Array.newInstance(ul7.class, length + 1, charsetEncoderArr.length);
        E(str, hv3Var, ul7VarArr, 0, null);
        for (int i5 = 1; i5 <= length; i5++) {
            for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                ul7 ul7Var = ul7VarArr[i5][i6];
                if (ul7Var != null && i5 < length) {
                    E(str, hv3Var, ul7VarArr, i5, ul7Var);
                }
            }
            for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                ul7VarArr[i5 - 1][i7] = null;
            }
        }
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
            ul7 ul7Var2 = ul7VarArr[length][i9];
            if (ul7Var2 != null && (i2 = ul7Var2.d) < i8) {
                i4 = i9;
                i8 = i2;
            }
        }
        if (i4 >= 0) {
            ArrayList arrayList = new ArrayList();
            ul7 ul7Var3 = ul7VarArr[length][i4];
            while (ul7Var3 != null) {
                ul7 ul7Var4 = ul7Var3.c;
                int i10 = ul7Var3.b;
                char c2 = ul7Var3.a;
                if (c2 == 1000) {
                    arrayList.add(0, 1000);
                } else {
                    byte[] bytes = String.valueOf(c2).getBytes(charsetEncoderArr[i10].charset());
                    for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                        arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                    }
                }
                if (ul7Var4 == null) {
                    i = 0;
                } else {
                    i = ul7Var4.b;
                }
                if (i != i10) {
                    arrayList.add(0, Integer.valueOf(sl1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                }
                ul7Var3 = ul7Var4;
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
        xpb.d(ah4.y("Failed to encode \"", str, "\""));
        throw null;
    }

    public static void E(String str, hv3 hv3Var, ul7[][] ul7VarArr, int i, ul7 ul7Var) {
        char charAt = str.charAt(i);
        CharsetEncoder[] charsetEncoderArr = hv3Var.a;
        int length = charsetEncoderArr.length;
        int i2 = hv3Var.b;
        if (i2 >= 0 && (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt)))) {
            length = i2 + 1;
        } else {
            i2 = 0;
        }
        while (i2 < length) {
            if (charAt == 65535 || charsetEncoderArr[i2].canEncode(String.valueOf(charAt))) {
                ul7 ul7Var2 = new ul7(charAt, hv3Var, i2, ul7Var);
                ul7[] ul7VarArr2 = ul7VarArr[i + 1];
                ul7 ul7Var3 = ul7VarArr2[i2];
                if (ul7Var3 == null || ul7Var3.d > ul7Var2.d) {
                    ul7VarArr2[i2] = ul7Var2;
                }
            }
            i2++;
        }
    }

    public static w64 J(boolean z) {
        if (z) {
            w64 w64Var = d;
            if (w64Var == null) {
                Point point = am.q;
                w64 w64Var2 = new w64("pip_round_", point.x, point.y);
                d = w64Var2;
                return w64Var2;
            }
            return w64Var;
        }
        w64 w64Var3 = c;
        if (w64Var3 == null) {
            Point point2 = am.q;
            w64 w64Var4 = new w64("pip_floating_", point2.x, point2.y);
            c = w64Var4;
            return w64Var4;
        }
        return w64Var3;
    }

    @Override
    public final boolean A() {
        boolean z;
        fjb fjbVar = (fjb) this.b;
        if (fjbVar.j0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            fjbVar.x0(null, true);
        }
        return z;
    }

    @Override
    public final void B() {
        e94 e94Var = ((ws6) this.b).Y;
        if (e94Var != null) {
            e94Var.a();
        }
    }

    @Override
    public final boolean C() {
        if (am.F3()) {
            ((xe5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void D(k03 k03Var) {
        fr7 fr7Var = (fr7) this.b;
        fr7Var.t1 = true;
        String str = k03Var.c;
        fr7Var.D1.setText(str);
        fr7Var.B0(str, k03Var);
        fr7Var.t1 = false;
        am.g3(new qa7(this, (byte) 11), 300L);
        fr7Var.F1.requestFocus();
        er7 er7Var = fr7Var.F1;
        er7Var.setSelection(er7Var.length());
    }

    @Override
    public final void E1(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        ep6Var.m(false, false, f);
        ep6Var.invalidate();
    }

    @Override
    public final void F() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((lt5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        aq8 aq8Var = (aq8) this.b;
        xv5 g = kbdVar.a.g(519);
        aq8Var.r = g;
        aq8Var.d.setPadding(g.a, g.b, g.c, g.d);
        aq8Var.c.requestLayout();
        return kbd.b;
    }

    public final void G(int r23, int r24, defpackage.kd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w64.G(int, int, kd3):void");
    }

    public final y55 I() {
        e56 e56Var = (e56) this.b;
        f5f.j("no included points", !Double.isNaN(e56Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(e56Var.b, e56Var.d), new LatLng(e56Var.c, e56Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final void K() {
        fjb fjbVar = (fjb) this.b;
        fjbVar.d0.a.j();
        fjbVar.D0.setViewHidden(false);
    }

    @Override
    public final void L() {
        fjb fjbVar = (fjb) this.b;
        if (fjbVar.j0 != null) {
            fjbVar.x0(null, true);
        }
        fjbVar.D0.setViewHidden(true);
    }

    @Override
    public final boolean L0(int i, View view) {
        return false;
    }

    public final vt6 M(vw4 vw4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        ox4 ox4Var = (ox4) sparseArray.get(vw4Var.a);
        if (ox4Var == null) {
            int i = vw4Var.b;
            int i2 = vw4Var.a;
            long j = vw4Var.d;
            String str = vw4Var.e;
            ox4Var = new ox4(vw4Var, new vt6(i, i2, vw4Var.f, vw4Var.g, vw4Var.h, vw4Var.i, j, vw4Var.j, str, vw4Var.c));
            sparseArray.put(i2, ox4Var);
        }
        return ox4Var.b;
    }

    public final SparseIntArray N(long j) {
        return (SparseIntArray) ((vn6) this.b).f(j);
    }

    @Override
    public final void O(float f) {
        vj8 vj8Var = (vj8) this.b;
        le8.e(vj8Var.p1).k(String.valueOf(e21.a.indexOf(vj8Var.w0.getCurrentBrush())), f);
        rob robVar = vj8Var.k1;
        robVar.c = f;
        vj8Var.o0(robVar, null);
    }

    public final w64 P(mp5 mp5Var) {
        e56 e56Var = (e56) this.b;
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        e56Var.getClass();
        double d2 = e56Var.b;
        double d3 = latLng.a;
        e56Var.b = Math.min(d2, d3);
        e56Var.c = Math.max(e56Var.c, d3);
        boolean isNaN = Double.isNaN(e56Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            e56Var.d = d4;
            e56Var.e = d4;
            return this;
        }
        double d5 = e56Var.d;
        double d6 = e56Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                e56Var.d = d4;
                return this;
            }
            e56Var.e = d4;
        }
        return this;
    }

    public final void Q(int i, long j) {
        rr6 rr6Var = (rr6) this.b;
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
                                                                        rr6Var.h(i);
                                                                        rr6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    rr6Var.h(i);
                                                                    rr6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                rr6Var.h(i);
                                                                rr6Var.B.f = 3;
                                                                return;
                                                            }
                                                            rr6Var.h(i);
                                                            rr6Var.B.f = 1;
                                                            return;
                                                        }
                                                        rr6Var.h(i);
                                                        rr6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        nr6 k = rr6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        rr6Var.X = rr6Var.p(j);
                                                        return;
                                                    case 159:
                                                        rr6Var.h(i);
                                                        rr6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        rr6Var.h(i);
                                                        rr6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!rr6Var.C) {
                                                            rr6Var.g(i);
                                                            rr6Var.H = rr6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        rr6Var.h(i);
                                                        rr6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        rr6Var.h(i);
                                                        rr6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        rr6Var.T = rr6Var.p(j);
                                                        return;
                                                    case 238:
                                                        rr6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!rr6Var.C) {
                                                            rr6Var.g(i);
                                                            rr6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        rr6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        rr6Var.h(i);
                                                        rr6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw r58.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw r58.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw r58.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw r58.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw r58.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        rr6Var.E = j + rr6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        rr6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        rr6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                rr6Var.B.z = 1;
                                                                return;
                                                            }
                                                            rr6Var.B.z = 2;
                                                            return;
                                                        }
                                                        rr6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        rr6Var.h(i);
                                                        rr6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        rr6Var.h(i);
                                                        rr6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        rr6Var.h(i);
                                                        rr6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        rr6Var.h(i);
                                                        qr6 qr6Var = rr6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        qr6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        rr6Var.h(i);
                                                        rr6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        rr6Var.h(i);
                                                        rr6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        rr6Var.h(i);
                                                        rr6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        rr6Var.h(i);
                                                        rr6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        rr6Var.h(i);
                                                        rr6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        rr6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        rr6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        rr6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                rr6Var.B.u = 2;
                                                                return;
                                                            }
                                                            rr6Var.B.u = 1;
                                                            return;
                                                        }
                                                        rr6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        rr6Var.h(i);
                                                        rr6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        rr6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                rr6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        rr6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                rr6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                rr6Var.h(i);
                                                                int g = bo2.g((int) j);
                                                                if (g != -1) {
                                                                    rr6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                rr6Var.h(i);
                                                                int f = bo2.f((int) j);
                                                                if (f != -1) {
                                                                    rr6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                rr6Var.h(i);
                                                                rr6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                rr6Var.h(i);
                                                                rr6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            rr6Var.h(i);
                                            rr6Var.B.e = j;
                                            return;
                                        }
                                        rr6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw r58.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw r58.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!rr6Var.C) {
                                rr6Var.g(i);
                                if (rr6Var.J == -1) {
                                    rr6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!rr6Var.C) {
                            rr6Var.g(i);
                            if (rr6Var.K == -1) {
                                rr6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    rr6Var.k(i).c = j;
                    return;
                }
                rr6Var.k(i).b = j;
                return;
            }
            rr6Var.k(i).e = j;
            return;
        }
        rr6Var.h(i);
        qr6 qr6Var2 = rr6Var.B;
        if (j == 1) {
            z = true;
        }
        qr6Var2.b0 = z;
    }

    public final vw4 R(vt6 vt6Var) {
        ox4 ox4Var = (ox4) ((SparseArray) this.b).get(vt6Var.C);
        if (ox4Var != null && ox4Var.b == vt6Var) {
            return ox4Var.a;
        }
        return null;
    }

    @Override
    public final boolean R0(float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        View view = null;
        ep6Var.P = null;
        int childCount = ep6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ep6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !ep6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void S(bn6 bn6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        mn6 mn6Var = (mn6) this.b;
        boolean z5 = true;
        mn6Var.O = true;
        nn6 nn6Var = mn6Var.h0;
        nn6Var.K = false;
        nn6Var.C1(0, false);
        if (am.O1()) {
            if (nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (nn6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && nn6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            kn6 kn6Var = mn6Var.a;
            if (kn6Var != null && "888".equals(kn6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (nn6Var.w) {
                nn6Var.r.clear();
                if (!z) {
                    nn6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    nn6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    nn6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    nn6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!nn6Var.r.isEmpty()) {
                    SharedPreferences e1 = li7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !nn6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            nn6Var.getParentActivity().requestPermissions((String[]) nn6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    alertDialog$Builder.j(jh6.M0(2131751730, "Continue"), null);
                    int i2 = 2131623958;
                    ce ceVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        ceVar.U = jh6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        ceVar.U = jh6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624068;
                    } else {
                        ceVar.U = jh6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = jwb.L5;
                    alertDialog$Builder.l(i2, 46, jwb.x0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    nn6Var.h = nn6Var.showDialog(ceVar);
                    mn6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        ln6 ln6Var = new ln6((byte) 0, this, bn6Var);
        int i4 = bn6.G;
        bn6Var.h.b.a(z5, z5);
        am.g3(ln6Var, 400L);
    }

    public final void T(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if (!(exc instanceof f1) && !(exc instanceof g1)) {
            ck.t0(exc.getMessage(), pVar);
        } else {
            ck.t0(jh6.M0(2131747062, null), pVar);
        }
    }

    public final void U(long j, int i, long j2) {
        rr6 rr6Var = (rr6) this.b;
        rr6Var.q0.getClass();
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
                                                if (i == 183 && !rr6Var.C) {
                                                    rr6Var.g(i);
                                                    rr6Var.I = -1;
                                                    rr6Var.J = -1L;
                                                    rr6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            rr6Var.A = obj;
                                            return;
                                        } else if (rr6Var.P != -1 && !rr6Var.S) {
                                            rr6Var.Q = true;
                                            return;
                                        } else {
                                            rr6Var.m();
                                            return;
                                        }
                                    } else if (!rr6Var.C) {
                                        rr6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = rr6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw r58.a("Multiple Segment elements not supported", null);
                                }
                                rr6Var.u = j;
                                rr6Var.t = j2;
                                return;
                            }
                            rr6Var.h(i);
                            rr6Var.B.j = true;
                            return;
                        }
                        rr6Var.D = -1;
                        rr6Var.E = -1L;
                        return;
                    } else if (!rr6Var.C) {
                        rr6Var.g(i);
                        rr6Var.H = -9223372036854775807L;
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
                rr6Var.B = obj2;
                obj2.a = rr6Var.y;
                return;
            }
            rr6Var.f0 = false;
            rr6Var.g0 = 0L;
            return;
        }
        rr6Var.k(i).h = null;
        rr6Var.k(i).i = null;
    }

    @Override
    public final boolean U0(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        am.r(ep6Var.I);
        ep6.k(ep6Var);
        ep6Var.m(true, false, f);
        ep6Var.invalidate();
        ep6Var.R.a(true, true);
        return true;
    }

    public final void V(int i, String str) {
        rr6 rr6Var = (rr6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            rr6Var.h(i);
                            rr6Var.B.c0 = str;
                            return;
                        }
                        rr6Var.h(i);
                        rr6Var.B.b = str;
                        return;
                    }
                    rr6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw r58.a("DocType " + str + " not supported", null);
                } else {
                    rr6Var.y = str.equals("webm");
                    return;
                }
            }
            rr6Var.h(i);
            rr6Var.B.c = str;
            return;
        }
        rr6Var.k(i).h = str;
    }

    public final void W(vx4 vx4Var, nx4 nx4Var) {
        boolean z;
        vw4 vw4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            ox4 ox4Var = (ox4) ((SparseArray) this.b).valueAt(size);
            vw4 vw4Var2 = ox4Var.a;
            vw4 c2 = vx4Var.c(vw4Var2.a, vw4Var2.c);
            if (c2 == null) {
                c2 = vx4Var.c(ox4Var.a.a, !vw4Var.c);
            }
            if (c2 == null) {
                if (!nx4Var.d(ox4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != ox4Var.a) {
                vt6 vt6Var = ox4Var.b;
                if (TextUtils.equals(vt6Var.I, c2.e) && vt6Var.H == c2.j && vt6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                vt6Var.B = c2.b;
                vt6Var.D = c2.d;
                vt6Var.I = c2.e;
                vt6Var.J = c2.f;
                vt6Var.E = c2.g;
                vt6Var.F = c2.h;
                vt6Var.G = c2.i;
                vt6Var.H = c2.j;
                if (z) {
                    synchronized (vt6Var) {
                        vt6Var.V = false;
                        vt6Var.W = false;
                        vt6Var.m = 0L;
                        vt6Var.P = 0L;
                        vt6Var.b = c2.c;
                    }
                }
                ox4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean Y1() {
        return true;
    }

    @Override
    public final void a(float f) {
        dh8 dh8Var = (dh8) this.b;
        ch8[] ch8VarArr = dh8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || ch8VarArr[1].getVisibility() == 0) {
            if (dh8Var.w) {
                ch8 ch8Var = ch8VarArr[0];
                ch8Var.setTranslationX((-f) * ch8Var.getMeasuredWidth());
                ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth() - (f * ch8VarArr[0].getMeasuredWidth()));
            } else {
                ch8 ch8Var2 = ch8VarArr[0];
                ch8Var2.setTranslationX(ch8Var2.getMeasuredWidth() * f);
                ch8VarArr[1].setTranslationX((f * ch8VarArr[0].getMeasuredWidth()) - ch8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                ch8 ch8Var3 = ch8VarArr[0];
                ch8VarArr[0] = ch8VarArr[1];
                ch8VarArr[1] = ch8Var3;
                ch8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        dh8 dh8Var = (dh8) this.b;
        ch8[] ch8VarArr = dh8Var.n;
        if (ch8VarArr[0].e == i) {
            return;
        }
        if (i == dh8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        dh8Var.e = z2;
        ch8 ch8Var = ch8VarArr[1];
        ch8Var.e = i;
        ch8Var.setVisibility(0);
        dh8Var.p0(true);
        dh8Var.w = z;
        t7 t7Var = dh8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(jh6.M0(2131745417, null));
        } else {
            t7Var.setSearchFieldHint(jh6.M0(2131745420, null));
        }
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!s(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                fu3.g(String.valueOf(i));
                return (char) 0;
            }
            ih6.i(ah4.n(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        fu3.g(String.valueOf(i));
        return (char) 0;
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final int f(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (s(i)) {
                return iArr[i] - 256;
            }
            ih6.i(ah4.n(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        fu3.g(String.valueOf(i));
        return 0;
    }

    @Override
    public final void g() {
        hf8 hf8Var = (hf8) this.b;
        int size = hf8Var.b.size();
        vb vbVar = hf8Var.T;
        if (size == 0) {
            vbVar.setPivotX(0.0f);
            hf8Var.T.setPivotY(0.0f);
            hf8Var.c0(false);
            return;
        }
        vbVar.invalidate();
        hf8Var.c0(true);
    }

    @Override
    public final float get() {
        vj8 vj8Var = (vj8) this.b;
        e21 currentBrush = vj8Var.w0.getCurrentBrush();
        int i = vj8Var.p1;
        if (currentBrush == null) {
            return le8.e(i).i;
        }
        return le8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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
    public final int h0() {
        return 0;
    }

    @Override
    public final void i(ArrayList arrayList) {
        ((lt5) this.b).e(arrayList, false);
    }

    @Override
    public final void j(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        ep6Var.m(false, true, f);
        am.g3(ep6Var.I, 450L);
        View view2 = ep6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        ep6Var.P = null;
        ep6Var.invalidate();
        ep6Var.R.a(false, true);
    }

    @Override
    public final void k(Editable editable) {
        hf8 hf8Var = (hf8) this.b;
        vw3 vw3Var = hf8Var.P;
        hf8Var.a = editable;
        vw3Var.setText(editable);
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final void m(boolean z, float f) {
        String a0;
        ge6 ge6Var = (ge6) this.b;
        ie6 ie6Var = ge6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ae6.c()) {
            ae6.g = i2f.b(round, 0, 100);
            ae6.k();
            ae6.d(false);
            ie6Var.e0();
            ArrayList arrayList = ie6Var.s;
            if (arrayList.isEmpty()) {
                ie6Var.d0();
            } else if (arrayList.size() >= 2) {
                if (ae6.c() <= 0) {
                    a0 = jh6.M0(2131748598, null);
                } else if (ae6.c() >= 100) {
                    a0 = jh6.M0(2131748597, null);
                } else {
                    a0 = jh6.a0(null, null, 2131748599, String.format("%d%%", Integer.valueOf(ae6.c())));
                }
                arrayList.set(1, new ce6(2, 0, 0, 0, a0));
                ie6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ge6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void n(Object obj) {
        int i;
        Map map = (Map) obj;
        st4 st4Var = (st4) this.b;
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
        ot4 ot4Var = (ot4) st4Var.F.pollFirst();
        if (ot4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = ot4Var.a;
        if (st4Var.c.w(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, rkb rkbVar) {
        ImageReceiver imageReceiver;
        i39 i39Var;
        i39 i39Var2;
        i39 i39Var3;
        i39 i39Var4;
        rkbVar.b = null;
        rkbVar.c = null;
        gy8 gy8Var = (gy8) this.b;
        dy8 dy8Var = gy8Var.h;
        ArrayList arrayList = gy8Var.x;
        if (gy8Var.O < 0.2f) {
            rkbVar.b = dy8Var.getImageReceiver();
            rkbVar.c = null;
            rkbVar.a = dy8Var;
            rkbVar.h = 0.0f;
            rkbVar.i = am.q.y;
            rkbVar.g = (View) gy8Var.getParent();
            rkbVar.d = gy8Var.E;
            rkbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                i39 i39Var5 = (i39) arrayList.get(i4);
                if (i39Var5.e >= 1.0f && i39Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        i39Var3 = (i39) arrayList.get(i5);
                    } else {
                        i39Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        i39Var4 = (i39) arrayList.get(i6);
                    } else {
                        i39Var4 = null;
                    }
                    i39 d2 = ProfileStoriesView.d(i39Var3, i39Var4, i39Var5);
                    imageReceiver = i39Var5.b;
                    i39Var2 = d2;
                    i39Var = i39Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                i39Var = null;
                i39Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        rkbVar.c = imageReceiver;
        rkbVar.b = null;
        rkbVar.a = gy8Var;
        rkbVar.h = 0.0f;
        rkbVar.i = am.q.y;
        rkbVar.g = (View) gy8Var.getParent();
        if (i39Var != null && i39Var2 != null) {
            rkbVar.f = new qh(this, new RectF(i39Var.m), i39Var, new RectF(i39Var2.m), i39Var2);
            return true;
        }
        rkbVar.f = null;
        return true;
    }

    @Override
    public final void onFirstFrameRendered() {
        ws6 ws6Var = (ws6) this.b;
        Surface surface = ws6Var.v1;
        if (surface != null) {
            ws6Var.c1.w(surface);
            ws6Var.y1 = true;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        gu8 gu8Var = (gu8) this.b;
        tnc tncVar = gu8Var.y;
        if (tncVar == null) {
            return;
        }
        boolean c0 = tncVar.c0();
        eu8 eu8Var = gu8Var.N;
        if (c0) {
            am.f3(eu8Var);
        } else {
            am.r(eu8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ex9 ex9Var = ((gu8) this.b).x;
        if (ex9Var != null) {
            float f2 = i / i2;
            if (Math.abs(ex9Var.A0 - f2) >= 1.0E-4f) {
                ex9Var.A0 = f2;
                ex9Var.requestLayout();
            }
        }
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        hf8 hf8Var = (hf8) this.b;
        hf8Var.removeSelfFromStack();
        if (!z) {
            hf8Var.b0(hf8Var.b, hf8Var.c, z2, i);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        ep6 ep6Var = (ep6) this.b;
        ep6.n(view, f, f2);
        ep6Var.m(false, true, f);
        am.g3(ep6Var.I, 450L);
        ep6Var.P = null;
        ep6Var.invalidate();
        ep6Var.R.a(false, true);
    }

    @Override
    public final boolean s(int i) {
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
        fu3.g(String.valueOf(i));
        return false;
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!s(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    ih6.i(ah4.n(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        fu3.g(String.valueOf(i));
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (s(i)) {
                        sb.append("ECI(");
                        sb.append(f(i));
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
    public final void u() {
        vb vbVar = ((fjb) this.b).p0;
        if (vbVar != null) {
            vbVar.invalidate();
        }
    }

    @Override
    public final void v() {
        fjb fjbVar = (fjb) this.b;
        if (fjbVar.C0) {
            fjbVar.C0 = false;
            return;
        }
        fjbVar.K0.b(1);
        fjbVar.s((e21) e21.a.get(0));
    }

    @Override
    public final void x(long j, int i, id8 id8Var) {
        int i2 = ProfileStoriesView.t0;
        ((gy8) this.b).f(true, false);
        id8Var.run();
    }

    @Override
    public final void z() {
        ws6 ws6Var = (ws6) this.b;
        if (ws6Var.v1 != null) {
            ws6Var.Y0(0, 1);
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void b(poc pocVar) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void H(float f, float f2) {
    }

    @Override
    public final void l(float f, float f2) {
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 3:
                sl4 sl4Var = (sl4) ((u9) this.b).a;
                sl4Var.getClass();
                nha nhaVar = nha.a;
                return nha.a(sl4Var);
            default:
                return this.b;
        }
    }

    public w64(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public w64(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                return;
            case 6:
                this.b = new SparseArray();
                return;
            case 9:
                return;
            default:
                this.b = new vn6();
                return;
        }
    }

    public w64(String str, int i, int i2) {
        this.a = (byte) 4;
        this.b = a.b.getSharedPreferences(j10.h(i, i2, str, "_"), 0);
    }
}
