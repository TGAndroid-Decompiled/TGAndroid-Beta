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
public final class zrf implements ts2, sga, kbc, v61, d68, dnb, au3, xnc, rcd, im0, wya, pd2, me8 {
    public static zrf b;
    public static final zrf c = new zrf((byte) 1);
    public static final zrf d = new zrf((byte) 2);
    public static final zrf e = new zrf((byte) 4);
    public static final zrf f = new zrf((byte) 5);
    public static final zrf h = new zrf((byte) 6);
    public static final zrf n = new zrf((byte) 7);
    public static final zrf r = new zrf((byte) 8);
    public static final zrf s = new zrf((byte) 9);
    public static final zrf w = new zrf((byte) 10);
    public static final zrf x = new zrf((byte) 11);
    public static final zrf y = new zrf((byte) 12);
    public final byte a;

    public zrf(byte b2) {
        this.a = b2;
    }

    public static al0 C(byte[][] bArr, int i) {
        int i2 = i << 1;
        al0 al0Var = new al0(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = al0Var.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (al0Var.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    al0Var.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return al0Var;
    }

    public static byte[][] Q3(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static void T3(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new emb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new emb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    public static void W3(n1e n1eVar, rd6 rd6Var, boolean z, TaskCompletionSource taskCompletionSource) {
        ib4[] ib4VarArr;
        IInterface addVar;
        IInterface addVar2;
        synchronized (n1eVar.G) {
            a0e a0eVar = (a0e) n1eVar.G.remove(rd6Var);
            if (a0eVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            ib4 ib4Var = null;
            a0eVar.b.j().b = null;
            if (z) {
                t0f t0fVar = n1eVar.B;
                if (t0fVar == null) {
                    ib4VarArr = null;
                } else {
                    ib4VarArr = t0fVar.b;
                }
                if (ib4VarArr != null) {
                    int length = ib4VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ib4 ib4Var2 = ib4VarArr[i];
                        if ("location_updates_with_callback".equals(ib4Var2.a)) {
                            ib4Var = ib4Var2;
                            break;
                        }
                        i++;
                    }
                    if (ib4Var != null && ib4Var.b() >= 1) {
                        vgf vgfVar = (vgf) n1eVar.k();
                        yxd yxdVar = new yxd(Boolean.TRUE, taskCompletionSource);
                        Parcel R = vgfVar.R();
                        int i2 = nud.a;
                        R.writeInt(1);
                        int r2 = r7f.r(R, 20293);
                        r7f.q(R, 1, 4);
                        R.writeInt(2);
                        r7f.f(R, 3, a0eVar);
                        r7f.s(R, r2);
                        nud.c(R, yxdVar);
                        vgfVar.V(R, 89);
                    }
                }
                vgf vgfVar2 = (vgf) n1eVar.k();
                kyd kydVar = new kyd(taskCompletionSource);
                int i3 = a0e.c;
                IInterface queryLocalInterface = a0eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                if (queryLocalInterface instanceof wof) {
                    addVar = (wof) queryLocalInterface;
                } else {
                    addVar = new add(a0eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                }
                IInterface queryLocalInterface2 = kydVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                if (queryLocalInterface2 instanceof c6f) {
                    addVar2 = (c6f) queryLocalInterface2;
                } else {
                    addVar2 = new add(kydVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                }
                Parcel R2 = vgfVar2.R();
                int i4 = nud.a;
                R2.writeInt(1);
                int r3 = r7f.r(R2, 20293);
                r7f.q(R2, 1, 4);
                R2.writeInt(2);
                r7f.f(R2, 5, addVar.asBinder());
                r7f.f(R2, 6, addVar2.asBinder());
                r7f.s(R2, r3);
                vgfVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    @Override
    public final int A(ur4 ur4Var) {
        String str = ur4Var.t;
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
        jh6.j(k10.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object B(em9 em9Var) {
        return null;
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void B1() {
        byte b2 = this.a;
    }

    @Override
    public final int C0() {
        return 0;
    }

    @Override
    public final boolean C1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void D0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final int E1() {
        return 0;
    }

    @Override
    public final void F(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final em8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void M0(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(vd2 vd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void Q(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final tw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S(pa7 pa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void W0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int Z1() {
        return 0;
    }

    @Override
    public final void a1(vd2 vd2Var) {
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
    public final void b2(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final ut3 c(xt3 xt3Var, ur4 ur4Var) {
        if (ur4Var.x == null) {
            return null;
        }
        return new d74(new tt3(6001, new Exception()));
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object d() {
        return new rp7(true);
    }

    @Override
    public final void d0(pa7 pa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final zt3 e(xt3 xt3Var, ur4 ur4Var) {
        return zt3.t;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new r89(dhc.class, Executor.class));
                f2.getClass();
                return new y74((Executor) f2);
            case 4:
                return new ro7(ao2Var.H(qo7.class));
            default:
                return new qo7(ao2Var.c(g1e.class));
        }
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void e2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void f2(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void g() {
        byte b2 = this.a;
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] i(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void i1(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j(ur4 ur4Var) {
        String str = ur4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final void j0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean l() {
        w50 w50Var = nwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            nwb.d5 = w50Var;
        }
        if (w50Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l2() {
        byte b2 = this.a;
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        byte b2 = this.a;
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void n(Object obj, fhc fhcVar) {
        ly4 a;
        Map a2 = ((rp7) obj).a();
        ds8 n2 = fs8.n();
        for (Map.Entry entry : a2.entrySet()) {
            Object value = entry.getValue();
            String str = ((as8) entry.getKey()).a;
            if (value instanceof Boolean) {
                is8 v = ks8.v();
                boolean booleanValue = ((Boolean) value).booleanValue();
                v.c();
                ((ks8) v.b).w(booleanValue);
                a = v.a();
            } else if (value instanceof Float) {
                is8 v2 = ks8.v();
                float floatValue = ((Number) value).floatValue();
                v2.c();
                ((ks8) v2.b).z(floatValue);
                a = v2.a();
            } else if (value instanceof Double) {
                is8 v3 = ks8.v();
                double doubleValue = ((Number) value).doubleValue();
                v3.c();
                ((ks8) v3.b).y(doubleValue);
                a = v3.a();
            } else if (value instanceof Integer) {
                is8 v4 = ks8.v();
                int intValue = ((Number) value).intValue();
                v4.c();
                ((ks8) v4.b).A(intValue);
                a = v4.a();
            } else if (value instanceof Long) {
                is8 v5 = ks8.v();
                long longValue = ((Number) value).longValue();
                v5.c();
                ((ks8) v5.b).B(longValue);
                a = v5.a();
            } else if (value instanceof String) {
                is8 v6 = ks8.v();
                v6.c();
                ((ks8) v6.b).C((String) value);
                a = v6.a();
            } else if (value instanceof Set) {
                is8 v7 = ks8.v();
                gs8 o = hs8.o();
                o.c();
                ((hs8) o.b).l((Set) value);
                v7.c();
                ((ks8) v7.b).D((hs8) o.a());
                a = v7.a();
            } else if (value instanceof byte[]) {
                is8 v8 = ks8.v();
                byte[] bArr = (byte[]) value;
                w61 j = w61.j(0, bArr.length, bArr);
                v8.c();
                ((ks8) v8.b).x(j);
                a = v8.a();
            } else {
                bqb.d("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                return;
            }
            n2.getClass();
            str.getClass();
            n2.c();
            ((fs8) n2.b).m().put(str, (ks8) a);
        }
        fs8 fs8Var = (fs8) n2.a();
        int a3 = fs8Var.a(null);
        Logger logger = xm2.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        xm2 xm2Var = new xm2(fhcVar, a3);
        fs8Var.b(xm2Var);
        if (xm2Var.d > 0) {
            xm2Var.j();
        }
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void n2(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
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
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        int i;
        byte[] bArr;
        try {
            fs8 o = fs8.o(fileInputStream);
            rp7 rp7Var = new rp7(false);
            bs8[] bs8VarArr = (bs8[]) Arrays.copyOf(new bs8[0], 0);
            rp7Var.b();
            if (bs8VarArr.length <= 0) {
                Map l = o.l();
                l.getClass();
                for (Map.Entry entry : l.entrySet()) {
                    String str = (String) entry.getKey();
                    ks8 ks8Var = (ks8) entry.getValue();
                    str.getClass();
                    ks8Var.getClass();
                    int u = ks8Var.u();
                    if (u == 0) {
                        i = -1;
                    } else {
                        i = cs8.a[js8.F(u)];
                    }
                    switch (i) {
                        case -1:
                            throw new IOException("Value case is null.", null);
                        case 0:
                        default:
                            throw new RuntimeException();
                        case 1:
                            rp7Var.d(new as8(str), Boolean.valueOf(ks8Var.l()));
                            break;
                        case 2:
                            rp7Var.d(new as8(str), Float.valueOf(ks8Var.p()));
                            break;
                        case 3:
                            rp7Var.d(new as8(str), Double.valueOf(ks8Var.o()));
                            break;
                        case 4:
                            rp7Var.d(new as8(str), Integer.valueOf(ks8Var.q()));
                            break;
                        case 5:
                            rp7Var.d(new as8(str), Long.valueOf(ks8Var.r()));
                            break;
                        case 6:
                            as8 as8Var = new as8(str);
                            String s2 = ks8Var.s();
                            s2.getClass();
                            rp7Var.d(as8Var, s2);
                            break;
                        case 7:
                            as8 as8Var2 = new as8(str);
                            bx5 n2 = ks8Var.t().n();
                            n2.getClass();
                            rp7Var.d(as8Var2, sn2.m(n2));
                            break;
                        case 8:
                            as8 as8Var3 = new as8(str);
                            w61 m = ks8Var.m();
                            int size = m.size();
                            if (size == 0) {
                                bArr = cx5.b;
                            } else {
                                byte[] bArr2 = new byte[size];
                                m.k(size, bArr2);
                                bArr = bArr2;
                            }
                            bArr.getClass();
                            rp7Var.d(as8Var3, bArr);
                            break;
                        case 9:
                            throw new IOException("Value not set.", null);
                    }
                }
                return new rp7(new LinkedHashMap(rp7Var.a()), true);
            }
            bs8 bs8Var = bs8VarArr[0];
            throw null;
        } catch (px5 e2) {
            throw new IOException("Unable to parse preferences proto.", e2);
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final void p1(ma7 ma7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final void r(boolean z, float[] fArr) {
        w50 w50Var = nwb.d5;
        if (w50Var == null) {
            w50Var = new w50();
            nwb.d5 = w50Var;
        }
        w50Var.d(z, fArr);
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final defpackage.al0 s(java.lang.String r27, defpackage.jg0 r28, java.util.EnumMap r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zrf.s(java.lang.String, jg0, java.util.EnumMap):al0");
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void u(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final fnb v(ur4 ur4Var) {
        char c2;
        String str = ur4Var.t;
        List list = ur4Var.w;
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
                    z58 z58Var = new z58((byte[]) list.get(0));
                    int H = z58Var.H();
                    int H2 = z58Var.H();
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
                    obj.d = new tu3(719, 575, 0, 719, 0, 575);
                    obj.e = new su3(0, new int[]{0, -1, -16777216, -8421505}, xs2.j(), xs2.k());
                    obj.f = new yu3(H, H2);
                    return obj;
                case 1:
                    return new t7d((byte) 12);
                case 2:
                    return new wr3();
                case 3:
                    return new vec((byte) 5);
                case 4:
                    return new ggc(list);
                case 5:
                    return new iya(list);
                case 6:
                    return new yvc(list);
                case 7:
                    return new smb();
                case '\b':
                    return new cfc();
            }
        }
        jh6.j(k10.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final Object w(Uri uri, u93 u93Var) {
        return Long.valueOf(wkc.W(new BufferedReader(new InputStreamReader(u93Var)).readLine()));
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final int x(ur4 ur4Var) {
        if (ur4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void x1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z(vd2 vd2Var) {
        byte b2 = this.a;
    }

    private final void E0() {
    }

    private final void F0() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void O3() {
    }

    private final void P3() {
    }

    private final void U3() {
    }

    private final void V3() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void i0() {
    }

    private final void m0() {
    }

    private final void y2() {
    }

    private final void z2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    private final void A0(vd2 vd2Var) {
    }

    private final void D1(vd2 vd2Var) {
    }

    private final void I2(vd2 vd2Var) {
    }

    private final void J2(vd2 vd2Var) {
    }

    private final void L0(vd2 vd2Var) {
    }

    private final void M3(int i) {
    }

    private final void N3(int i) {
    }

    private final void O2(vd2 vd2Var) {
    }

    private final void P0(vd2 vd2Var) {
    }

    private final void P1(vd2 vd2Var) {
    }

    private final void P2(vd2 vd2Var) {
    }

    private final void Q1(vd2 vd2Var) {
    }

    private final void Q2(vd2 vd2Var) {
    }

    private final void R2(vd2 vd2Var) {
    }

    private final void R3(pa7 pa7Var) {
    }

    private final void S2(vd2 vd2Var) {
    }

    private final void S3(pa7 pa7Var) {
    }

    private final void T2(vd2 vd2Var) {
    }

    private final void U0(vd2 vd2Var) {
    }

    private final void V0(vd2 vd2Var) {
    }

    private final void W2(vd2 vd2Var) {
    }

    private final void X2(vd2 vd2Var) {
    }

    private final void Y1(vd2 vd2Var) {
    }

    private final void a2(vd2 vd2Var) {
    }

    private final void f1(vd2 vd2Var) {
    }

    private final void g1(vd2 vd2Var) {
    }

    private final void g3(String str) {
    }

    private final void h3(String str) {
    }

    private final void k1(ma7 ma7Var) {
    }

    private final void m3(vd2 vd2Var) {
    }

    private final void n3(vd2 vd2Var) {
    }

    private final void q2(vd2 vd2Var) {
    }

    private final void q3(vd2 vd2Var) {
    }

    private final void r2(vd2 vd2Var) {
    }

    private final void r3(vd2 vd2Var) {
    }

    private final void s1(ma7 ma7Var) {
    }

    private final void s2(vd2 vd2Var) {
    }

    private final void s3(pa7 pa7Var) {
    }

    private final void t2(vd2 vd2Var) {
    }

    private final void t3(pa7 pa7Var) {
    }

    private final void u3(vd2 vd2Var) {
    }

    private final void v0(vd2 vd2Var) {
    }

    private final void v3(vd2 vd2Var) {
    }

    private final void x0(vd2 vd2Var) {
    }

    private final void y3(vd2 vd2Var) {
    }

    private final void z0(vd2 vd2Var) {
    }

    private final void z1(vd2 vd2Var) {
    }

    private final void z3(vd2 vd2Var) {
    }

    private final void A3(vd2 vd2Var, boolean z) {
    }

    private final void C3(vd2 vd2Var, boolean z) {
    }

    private final void E3(vd2 vd2Var, boolean z) {
    }

    private final void F1(vd2 vd2Var, qr0 qr0Var) {
    }

    private final void G3(vd2 vd2Var, boolean z) {
    }

    private final void I1(vd2 vd2Var, qr0 qr0Var) {
    }

    private final void K(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void K2(String str, String str2) {
    }

    private final void L2(String str, String str2) {
    }

    private final void Q0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void R1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void T0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void a0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g2(vd2 vd2Var, int i) {
    }

    private final void h2(vd2 vd2Var, int i) {
    }

    private final void i3(vd2 vd2Var, long j) {
    }

    private final void j3(vd2 vd2Var, long j) {
    }

    private final void o2(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void p2(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w2(vd2 vd2Var, int i) {
    }

    private final void w3(vd2 vd2Var, lb8 lb8Var) {
    }

    private final void x2(vd2 vd2Var, int i) {
    }

    private final void x3(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override
    public final void h(Looper looper, jo8 jo8Var) {
    }

    private final void A2(vd2 vd2Var, float f2, float f3) {
    }

    private final void B2(vd2 vd2Var, float f2, float f3) {
    }

    private final void B3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void D3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void F3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void H(vd2 vd2Var, float f2, float f3) {
    }

    private final void H3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void I(vd2 vd2Var, float f2, float f3) {
    }

    private final void M2(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void U2(vd2 vd2Var, float f2, float f3) {
    }

    private final void V2(vd2 vd2Var, float f2, float f3) {
    }

    private final void a3(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void b1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    private final void b3(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void c2(vd2 vd2Var, int i, int i2) {
    }

    private final void d1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    private final void d2(vd2 vd2Var, int i, int i2) {
    }

    private final void o3(vd2 vd2Var, float f2, float f3) {
    }

    private final void p3(vd2 vd2Var, float f2, float f3) {
    }

    private final void C2(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void D2(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void c3(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void d3(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void e3(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void f3(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void u2(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    private final void v2(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    private final void E2(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void F2(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void G2(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void H2(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void k3(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void l3(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Y0(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void Z0(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void I3(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void J3(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
