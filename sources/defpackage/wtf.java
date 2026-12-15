package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wtf implements et2, tha, gdc, y61, x68, uob, pu3, ppc, ned, jm0, e0b, sd2, jf8 {
    public static wtf b;
    public static final wtf c = new wtf((byte) 1);
    public static final wtf d = new wtf((byte) 2);
    public static final wtf e = new wtf((byte) 4);
    public static final wtf f = new wtf((byte) 5);
    public static final wtf h = new wtf((byte) 6);
    public static final wtf n = new wtf((byte) 7);
    public static final wtf r = new wtf((byte) 8);
    public static final wtf s = new wtf((byte) 9);
    public static final wtf w = new wtf((byte) 10);
    public static final wtf x = new wtf((byte) 11);
    public static final wtf y = new wtf((byte) 12);
    public final byte a;

    public wtf(byte b2) {
        this.a = b2;
    }

    public static byte[][] R3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void U3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new vnb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new vnb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void X3(k3e k3eVar, pe6 pe6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        yb4[] yb4VarArr;
        IInterface wedVar;
        IInterface wedVar2;
        synchronized (k3eVar.G) {
            y1e y1eVar = (y1e) k3eVar.G.remove(pe6Var);
            if (y1eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            yb4 yb4Var = null;
            y1eVar.b.j().b = null;
            if (z) {
                p2f p2fVar = k3eVar.B;
                if (p2fVar == null) {
                    yb4VarArr = null;
                } else {
                    yb4VarArr = p2fVar.b;
                }
                if (yb4VarArr != null) {
                    int length = yb4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        yb4 yb4Var2 = yb4VarArr[i];
                        if ("location_updates_with_callback".equals(yb4Var2.a)) {
                            yb4Var = yb4Var2;
                            break;
                        }
                        i++;
                    }
                    if (yb4Var != null && yb4Var.b() >= 1) {
                        rif rifVar = (rif) k3eVar.k();
                        vzd vzdVar = new vzd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = rifVar.R();
                        int i2 = kwd.a;
                        R.writeInt(1);
                        int r2 = o9f.r(R, 20293);
                        o9f.q(R, 1, 4);
                        R.writeInt(2);
                        o9f.f(R, 3, y1eVar);
                        o9f.s(R, r2);
                        kwd.c(R, vzdVar);
                        rifVar.V(R, 89);
                    }
                }
                rif rifVar2 = (rif) k3eVar.k();
                h0e h0eVar = new h0e(taskCompletionSource);
                int i3 = y1e.c;
                IInterface queryLocalInterface = y1eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof tqf) {
                    wedVar = (tqf) queryLocalInterface;
                } else {
                    wedVar = new wed(y1eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = h0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof y7f) {
                    wedVar2 = (y7f) queryLocalInterface2;
                } else {
                    wedVar2 = new wed(h0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = rifVar2.R();
                int i4 = kwd.a;
                R2.writeInt(1);
                int r3 = o9f.r(R2, 20293);
                o9f.q(R2, 1, 4);
                R2.writeInt(2);
                o9f.f(R2, 5, wedVar.asBinder());
                o9f.f(R2, 6, wedVar2.asBinder());
                o9f.s(R2, r3);
                rifVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static bl0 z(byte[][] bArr, int i) {
        int i2 = i << 1;
        bl0 bl0Var = new bl0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = bl0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (bl0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    bl0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return bl0Var;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean A1(bb7 bb7Var) {
        byte b2 = this.a;
        return ds1.a(bb7Var);
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final iwb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void D0() {
        byte b2 = this.a;
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(ya7 ya7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new n99(tic.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            case 4:
                return new ep7(mo2Var.H(dp7.class));
            default:
                return new dp7(mo2Var.e(d3e.class));
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final ym8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b0(bb7 bb7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final ju3 c(mu3 mu3Var, is4 is4Var) {
        if (is4Var.x == null) {
            return null;
        }
        return new t74(new iu3(6001, new Exception()));
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object d() {
        return new eq7(true);
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ou3 e(mu3 mu3Var, is4 is4Var) {
        return ou3.t;
    }

    @Override
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final byte[] f(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f2(bb7 bb7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean g(is4 is4Var) {
        String str = is4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final void h(Object obj, vic vicVar) {
        az4 a;
        Map a2 = ((eq7) obj).a();
        xs8 n2 = zs8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((us8) entry.getKey()).a;
            if (value instanceof Boolean) {
                ct8 v = et8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((et8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                ct8 v2 = et8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((et8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                ct8 v3 = et8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((et8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                ct8 v4 = et8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((et8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                ct8 v5 = et8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((et8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                ct8 v6 = et8.v();
                v6.c();
                ((et8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                ct8 v7 = et8.v();
                at8 o = bt8.o();
                o.c();
                ((bt8) o.b).l((Set) value);
                v7.c();
                ((et8) v7.b).D((bt8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                ct8 v8 = et8.v();
                byte[] bArr = (byte[]) value;
                z61 j = z61.j(0, bArr.length, bArr);
                v8.c();
                ((et8) v8.b).x(j);
                a = v8.a();
            } else {
                trb.b("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((zs8) n2.b).m().put(str, (et8) a);
        }
        zs8 zs8Var = (zs8) n2.a();
        int a3 = zs8Var.a(null);
        Logger logger = jn2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        jn2 jn2Var = new jn2(vicVar, a3);
        zs8Var.b(jn2Var);
        if (jn2Var.d > 0) {
            jn2Var.j();
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.bl0 i(java.lang.String r27, defpackage.kg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wtf.i(java.lang.String, kg0, java.util.EnumMap):bl0");
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j() {
        x50 x50Var = eyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            eyb.X4 = x50Var;
        }
        if (x50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        if (i3 < stackTraceElementArr.length) {
            return stackTraceElementArr3;
        }
        return stackTraceElementArr;
    }

    @Override
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            zs8 o = zs8.o(fileInputStream);
            eq7 eq7Var = new eq7(false);
            vs8[] vs8VarArr = (vs8[]) Arrays.copyOf(new vs8[0], 0);
            eq7Var.b();
            if (vs8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    et8 et8Var = (et8) entry.getValue();
                    str.getClass();
                    et8Var.getClass();
                    int u = et8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = ws8.a[dt8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            eq7Var.d(new us8(str), Boolean.valueOf(et8Var.l()));
                            break;
                        case 2:
                            eq7Var.d(new us8(str), Float.valueOf(et8Var.p()));
                            break;
                        case 3:
                            eq7Var.d(new us8(str), Double.valueOf(et8Var.o()));
                            break;
                        case 4:
                            eq7Var.d(new us8(str), Integer.valueOf(et8Var.q()));
                            break;
                        case 5:
                            eq7Var.d(new us8(str), Long.valueOf(et8Var.r()));
                            break;
                        case 6:
                            us8 us8Var = new us8(str);
                            String s2 = et8Var.s();
                            s2.getClass();
                            eq7Var.d(us8Var, s2);
                            break;
                        case 7:
                            us8 us8Var2 = new us8(str);
                            yx5 n2 = et8Var.t().n();
                            n2.getClass();
                            eq7Var.d(us8Var2, eo2.m(n2));
                            break;
                        case 8:
                            us8 us8Var3 = new us8(str);
                            z61 m = et8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = zx5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            eq7Var.d(us8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new eq7(new LinkedHashMap(eq7Var.a()), true);
            }
            vs8 vs8Var = vs8VarArr[0];
            throw null;
        } catch (my5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final void l0(bb7 bb7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int o(is4 is4Var) {
        if (is4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final wob p(is4 is4Var) {
        char c2;
        String str = is4Var.t;
        List list = is4Var.w;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    ?? obj = new Object();
                    t68 t68Var = new t68((byte[]) list.get(0));
                    int H = t68Var.H();
                    int H2 = t68Var.H();
                    Paint paint = new Paint();
                    obj.a = paint;
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    paint.setPathEffect(null);
                    Paint paint2 = new Paint();
                    obj.b = paint2;
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                    paint2.setPathEffect(null);
                    obj.c = new Canvas();
                    obj.d = new iv3(719, 575, 0, 719, 0, 575);
                    obj.e = new hv3(0, new int[]{0, -1, -16777216, -8421505}, it2.g(), it2.h());
                    obj.f = new nv3(H, H2);
                    return obj;
                case 1:
                    return new q9d((byte) 12);
                case 2:
                    return new xl4((byte) 21);
                case 3:
                    return new sgc((byte) 5);
                case 4:
                    return new whc(list);
                case 5:
                    return new qza(list);
                case 6:
                    return new txc(list);
                case 7:
                    return new job();
                case '\b':
                    return new zgc();
            }
        }
        hi6.j(o40.j("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        return Long.valueOf(pmc.W(new BufferedReader(new InputStreamReader(ga3Var)).readLine()));
    }

    @Override
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void s2() {
        byte b2 = this.a;
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u() {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        x50 x50Var = eyb.X4;
        if (x50Var == null) {
            x50Var = new x50();
            eyb.X4 = x50Var;
        }
        x50Var.d(z, fArr);
    }

    @Override
    public final Object w(en9 en9Var) {
        return null;
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final int y(is4 is4Var) {
        String str = is4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 2;
                case 5:
                    return 1;
                case 6:
                    return 2;
                case 7:
                case '\b':
                    return 1;
            }
        }
        hi6.j(o40.j("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z2() {
        byte b2 = this.a;
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M3() {
    }

    private final void P3() {
    }

    private final void Q3() {
    }

    private final void S() {
    }

    private final void V3() {
    }

    private final void W3() {
    }

    private final void Z2() {
    }

    private final void a3() {
    }

    private final void p0() {
    }

    private final void q0() {
    }

    private final void r2() {
    }

    private final void v2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void A3(yd2 yd2Var) {
    }

    private final void C1(yd2 yd2Var) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void J2(yd2 yd2Var) {
    }

    private final void K2(yd2 yd2Var) {
    }

    private final void L0(yd2 yd2Var) {
    }

    private final void N3(int i) {
    }

    private final void O3(int i) {
    }

    private final void P2(yd2 yd2Var) {
    }

    private final void Q2(yd2 yd2Var) {
    }

    private final void R2(yd2 yd2Var) {
    }

    private final void S2(yd2 yd2Var) {
    }

    private final void S3(bb7 bb7Var) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void T2(yd2 yd2Var) {
    }

    private final void T3(bb7 bb7Var) {
    }

    private final void U(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void U2(yd2 yd2Var) {
    }

    private final void V(yd2 yd2Var) {
    }

    private final void V0(ya7 ya7Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y0(ya7 ya7Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void Z1(yd2 yd2Var) {
    }

    private final void d1(yd2 yd2Var) {
    }

    private final void e2(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void h3(String str) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void i3(String str) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m0(yd2 yd2Var) {
    }

    private final void n3(yd2 yd2Var) {
    }

    private final void o3(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r1(yd2 yd2Var) {
    }

    private final void r3(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void s3(yd2 yd2Var) {
    }

    private final void t3(bb7 bb7Var) {
    }

    private final void u3(bb7 bb7Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v3(yd2 yd2Var) {
    }

    private final void w3(yd2 yd2Var) {
    }

    private final void x1(yd2 yd2Var) {
    }

    private final void z3(yd2 yd2Var) {
    }

    private final void B0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void B3(yd2 yd2Var, boolean z) {
    }

    private final void D3(yd2 yd2Var, boolean z) {
    }

    private final void F(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void F3(yd2 yd2Var, boolean z) {
    }

    private final void H3(yd2 yd2Var, boolean z) {
    }

    private final void I(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void L2(String str, String str2) {
    }

    private final void M2(String str, String str2) {
    }

    private final void P1(yd2 yd2Var, int i) {
    }

    private final void R1(yd2 yd2Var, int i) {
    }

    private final void T1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void U1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void j3(yd2 yd2Var, long j) {
    }

    private final void k3(yd2 yd2Var, long j) {
    }

    private final void l1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void m1(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void o2(yd2 yd2Var, int i) {
    }

    private final void p2(yd2 yd2Var, int i) {
    }

    private final void u1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void v1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void x3(yd2 yd2Var, ic8 ic8Var) {
    }

    private final void y3(yd2 yd2Var, ic8 ic8Var) {
    }

    @Override
    public final void n(Looper looper, dp8 dp8Var) {
    }

    private final void A(yd2 yd2Var, float f2, float f3) {
    }

    private final void A2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C(yd2 yd2Var, float f2, float f3) {
    }

    private final void C3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void E3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void F1(yd2 yd2Var, int i, int i2) {
    }

    private final void G3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void I3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void O1(yd2 yd2Var, int i, int i2) {
    }

    private final void O2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void P0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void S0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void V2(yd2 yd2Var, float f2, float f3) {
    }

    private final void W2(yd2 yd2Var, float f2, float f3) {
    }

    private final void b3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c3(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void p3(yd2 yd2Var, float f2, float f3) {
    }

    private final void q3(yd2 yd2Var, float f2, float f3) {
    }

    private final void x2(yd2 yd2Var, float f2, float f3) {
    }

    private final void C2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void f3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void g3(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void m2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void n2(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void F2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void H2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void I2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void l3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void m3(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void M0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void O0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void J3(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void K3(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
