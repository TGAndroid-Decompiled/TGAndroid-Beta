package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class xhd implements vb1, nd6, yx2, rl8, iy7, p2a, v22, qkb, ud1, nd2, ak, uw3, ymc, jk4, SuccessContinuation, up4, mp3 {
    public static xhd b;
    public static final gy4 c = new gy4((byte) 1);
    public static final gsf d = new gsf((byte) 1);
    public Object a;

    public xhd(byte b2) {
        qtf qtfVar;
        o97 o97Var;
        switch (b2) {
            case 2:
                try {
                    qtfVar = (qtf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    qtfVar = d;
                }
                ntf ntfVar = new ntf(gsf.b, qtfVar);
                Charset charset = rsf.a;
                this.a = ntfVar;
                return;
            case 7:
                this.a = new AtomicInteger(0);
                return;
            case 21:
                this.a = new LinkedHashMap();
                return;
            default:
                o49 o49Var = o49.c;
                try {
                    o97Var = (o97) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    o97Var = c;
                }
                o97[] o97VarArr = {gy4.b, o97Var};
                ?? obj = new Object();
                obj.a = o97VarArr;
                Charset charset2 = ax5.a;
                this.a = obj;
                return;
        }
    }

    public static xhd M0(int i) {
        boolean z;
        Point point = am.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new xhd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new xhd(i2, i3, i3, i2);
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new xhd(i2, i3, new int[0]);
        }
        return new xhd(i3, i2, new int[0]);
    }

    public static synchronized xhd Z0(Context context) {
        xhd c1;
        synchronized (xhd.class) {
            c1 = c1(context.getApplicationContext());
        }
        return c1;
    }

    public static synchronized xhd c1(Context context) {
        xhd xhdVar;
        String e;
        synchronized (xhd.class) {
            xhd xhdVar2 = b;
            xhdVar = xhdVar2;
            if (xhdVar2 == null) {
                ?? obj = new Object();
                idb a = idb.a(context);
                obj.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(idb.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = obj;
                xhdVar = obj;
            }
        }
        return xhdVar;
    }

    @Override
    public final void A(String str) {
        w8 w8Var = (w8) this.a;
        w8Var.finishFragment(false);
        e64 e64Var = w8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) e64Var.b;
        String str2 = LaunchActivity.D1;
        ce ceVar = new ce(3, null, launchActivity);
        ceVar.j0 = false;
        ceVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new xy3(ceVar, (w8) e64Var.c, (byte) 13));
    }

    public final ek B0(float f, float f2, int i, int i2) {
        int i3;
        ek b2;
        ek b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        bl0 bl0Var = (bl0) this.a;
        int min = Math.min(bl0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(bl0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                bl0 bl0Var2 = (bl0) this.a;
                fk fkVar = new fk(bl0Var2, max, max2, min, min2, f);
                int i5 = fkVar.e;
                int i6 = fkVar.c;
                int i7 = i5 + i6;
                int i8 = fkVar.f;
                int i9 = (i8 / 2) + fkVar.d;
                int[] iArr = new int[3];
                for (int i10 = 0; i10 < i8; i10++) {
                    if ((i10 & 1) == 0) {
                        i3 = (i10 + 1) / 2;
                    } else {
                        i3 = -((i10 + 1) / 2);
                    }
                    int i11 = i3 + i9;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i12 = i6;
                    while (i12 < i7 && !bl0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (bl0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (fkVar.a(iArr) && (b3 = fkVar.b(i11, i12, iArr)) != null) {
                                    return b3;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i13 = 1;
                            } else {
                                i13++;
                                iArr[i13] = iArr[i13] + 1;
                            }
                        } else {
                            if (i13 == 1) {
                                i13++;
                            }
                            iArr[i13] = iArr[i13] + 1;
                        }
                        i12++;
                    }
                    if (fkVar.a(iArr) && (b2 = fkVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = fkVar.b;
                if (!arrayList.isEmpty()) {
                    return (ek) arrayList.get(0);
                }
                throw bu7.a();
            }
            throw bu7.a();
        }
        throw bu7.a();
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    public final int F0(boolean z) {
        int i;
        int i2;
        String str;
        b32 b32Var = (b32) this.a;
        if (b32Var.o()) {
            i = b32Var.C3;
        } else {
            i = b32Var.B3;
        }
        if (i <= 0) {
            SharedPreferences d1 = li7.d1();
            if (b32Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, am.M(200.0f));
        }
        int i3 = i + b32Var.T.e;
        if (z) {
            i3 += am.M(200.0f);
        }
        int i4 = b32Var.h0;
        if (i4 > 0) {
            vw3 j0 = b32Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(am.M(100.0f), Math.min(i3, ((i4 - b32Var.T.c) - b32Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H(ca7 ca7Var) {
        wq2 wq2Var = (wq2) this.a;
        wq2Var.p1.presentFragment(c5a.L(wq2Var.a, ca7Var));
        wq2Var.dismiss();
    }

    public final qj2 H0() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (qj2 qj2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(qj2Var.b);
            arrayList2.add(qj2Var.c);
            arrayList3.add(qj2Var.d);
            arrayList4.add(qj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        if (j == i) {
            z = true;
        } else {
            z = false;
        }
        g5f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new qj2(iArr3, z1f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), z1f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), z1f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final void I(int i, int i2) {
        ((df9) this.a).p(i, i2);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void J0(int i, int i2) {
        ((df9) this.a).n(i, i2, null);
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final boolean K(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final boolean L0(int i, View view) {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    public final void Q0() {
        ((vy0) this.a).n0 = false;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    public final void R0(sm1 sm1Var) {
        ((vy0) this.a).G0 = sm1Var;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    public final void U0() {
        ((vy0) this.a).show();
    }

    public final float V0(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        xhd xhdVar;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    xhdVar = this;
                } else {
                    z2 = false;
                    xhdVar = this;
                    i13 = abs;
                }
                if (z2 == ((bl0) xhdVar.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return e2f.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return e2f.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void W(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lk0 lk0Var = (lk0) this.a;
        if (charSequence != null) {
            if (lk0Var.S()) {
                lk0Var.X(charSequence);
            }
            wk0 wk0Var = lk0Var.m0;
            dp7 dp7Var = wk0Var.q;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.q = dp7Var;
            }
            wk0.f(dp7Var, null);
        }
    }

    public final float W0(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        bl0 bl0Var = (bl0) this.a;
        float V0 = V0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bl0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = bl0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (V0(i, i2, (int) (((i5 - i) * f2) + i), i6) + V0) - 1.0f;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    public final synchronized void a1() {
        idb idbVar = (idb) this.a;
        ReentrantLock reentrantLock = idbVar.a;
        reentrantLock.lock();
        idbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        up0 up0Var = ((np0) this.a).d;
        up0Var.e0 = i;
        up0Var.K0(true);
    }

    @Override
    public final String d0() {
        return null;
    }

    @Override
    public final boolean e(ck4 ck4Var) {
        return false;
    }

    @Override
    public final void e0(int i, int i2) {
        ((df9) this.a).q(i, i2);
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void g() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(((ch1) this.a).n.getParentActivity(), o21.g);
    }

    @Override
    public final Object i(vp4 vp4Var, dz2 dz2Var) {
        Object i = ((bq4) this.a).i(new ga3(vp4Var, (byte) 0), dz2Var);
        if (i == zz2.a) {
            return i;
        }
        return mhc.a;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void invalidate() {
        ((td2) ((kd2) this.a).b).invalidate();
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final void l(ca7 ca7Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.N0(true);
        }
    }

    public final void l0(qj2 qj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = qj2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(qj2Var.e[0]), qj2Var);
        }
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final void m(p1 p1Var) {
        ru7.f(p51.g0((p51) this.a)).d(p1Var);
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean o(long j, int i, int i2, int i3, rkb rkbVar) {
        v91 v91Var = (v91) this.a;
        if (v91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= v91Var.b.getChildCount()) {
                    break;
                }
                View childAt = v91Var.b.getChildAt(i4);
                if (childAt instanceof s91) {
                    s91 s91Var = (s91) childAt;
                    if (s91Var.n != null) {
                        for (int i5 = 0; i5 < s91Var.n.size(); i5++) {
                            ArrayList arrayList = ((t91) s91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = s91Var.n.keyAt(i5);
                                v91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) s91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    rkbVar.c = imageReceiver;
                                    mh0 mh0Var = v91Var.j0;
                                    if (mh0Var == null) {
                                        mh0Var = new mh0(this, (byte) 25);
                                        v91Var.j0 = mh0Var;
                                    }
                                    rkbVar.e = mh0Var;
                                    rkbVar.a = s91Var;
                                    rkbVar.g = v91Var.fragmentView;
                                    rkbVar.h = am.M(36.0f);
                                    rkbVar.i = v91Var.fragmentView.getBottom();
                                    rkbVar.b = null;
                                    return true;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        ((df9) this.a).j(i, i2);
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        ((ix1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final String t(long j) {
        return null;
    }

    public final float t0(fl4 fl4Var, fl4 fl4Var2) {
        int i = (int) fl4Var.b;
        int i2 = (int) fl4Var2.b;
        float W0 = W0((int) fl4Var.a, i, (int) fl4Var2.a, i2);
        float W02 = W0((int) fl4Var2.a, i2, (int) fl4Var.a, i);
        if (Float.isNaN(W0)) {
            return W02 / 7.0f;
        }
        if (Float.isNaN(W02)) {
            return W0 / 7.0f;
        }
        return (W0 + W02) / 14.0f;
    }

    @Override
    public final Task then(Object obj) {
        aja ajaVar = (aja) obj;
        b13 b13Var = ((z03) this.a).e;
        if (ajaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        w03 w03Var = b13.r;
        return Tasks.whenAll(b13Var.h(), b13Var.m.h((m23) b13Var.e.b, null));
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final TextureView v() {
        return null;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x(long j, int i, id8 id8Var) {
        v91 v91Var = (v91) this.a;
        if (v91Var.b == null) {
            id8Var.run();
        }
        v91Var.b.post(id8Var);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void B(ca7 ca7Var) {
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void w0(rn7 rn7Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void u1(td2 td2Var, int i) {
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void a2(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void r(ca7 ca7Var, View view, int i) {
    }

    @Override
    public final void u(td2 td2Var, float f, float f2) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    public xhd(int i, int i2, int... iArr) {
        ww5[] ww5VarArr = new ww5[(iArr.length / 2) + 1];
        this.a = ww5VarArr;
        ww5 ww5Var = new ww5(i, i2);
        int i3 = 0;
        ww5VarArr[0] = ww5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((ww5[]) this.a)[i4] = new ww5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public xhd(Object obj) {
        this.a = obj;
    }

    public xhd(Context context, ewb ewbVar) {
        vy0 vy0Var = new vy0(1, ewbVar, context, false);
        this.a = vy0Var;
        vy0Var.F();
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(td2 td2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(td2 td2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
