package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yv9 implements bk, d97, yw0, r7a, iz7, eua, ql7, n87, y3a, qu1, lg8, xj1, zoc, xk4, SuccessContinuation, jq4 {
    public static yv9 c;
    public static final zv9 d = new zv9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile yv9 f;
    public final byte a;
    public Object b;

    public yv9(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 12:
                this.b = new LongSparseArray();
                return;
            case 24:
                this.b = new LinkedHashMap();
                return;
            default:
                this.b = new vj2[jk.values().length];
                return;
        }
    }

    public static yv9 C(Context context) {
        yv9 yv9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                yv9 yv9Var2 = new yv9((byte) 1, false);
                qq4 qq4Var = new qq4((byte) 9);
                qq4Var.b = applicationContext;
                qq4Var.c = applicationContext.getContentResolver();
                yv9Var2.b = qq4Var;
                f = yv9Var2;
            }
            yv9Var = f;
        }
        return yv9Var;
    }

    public static synchronized yv9 z() {
        yv9 yv9Var;
        synchronized (yv9.class) {
            yv9Var = c;
            if (yv9Var == null) {
                yv9Var = new yv9((byte) 0, false);
                c = yv9Var;
            }
        }
        return yv9Var;
    }

    @Override
    public final void A2(Object obj) {
        lk0 lk0Var = (lk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (lk0Var.S()) {
                lk0Var.X(lk0Var.q(2131689614));
            }
            wk0 wk0Var = lk0Var.m0;
            if (!wk0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = wk0Var.b;
                if (executor == null) {
                    executor = new jk0((byte) 1);
                }
                executor.execute(new ck0(lk0Var, (byte) 0));
            }
            wk0 wk0Var2 = lk0Var.m0;
            cq7 cq7Var = wk0Var2.s;
            if (cq7Var == null) {
                cq7Var = new cq7();
                wk0Var2.s = cq7Var;
            }
            wk0.f(cq7Var, Boolean.FALSE);
        }
    }

    @Override
    public final float B() {
        return o40.d(9.66f, oh0.h(((l81) this.b).Q), 0);
    }

    @Override
    public final int D() {
        return ((l81) this.b).R;
    }

    @Override
    public final View E() {
        return (iyc) this.b;
    }

    public final boolean F(v47 v47Var) {
        qq4 qq4Var = (qq4) this.b;
        y47 y47Var = v47Var.a;
        qq4Var.getClass();
        int i = y47Var.c;
        String str = y47Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) qq4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !qq4Var.x(y47Var, "android.permission.STATUS_BAR_SERVICE") && !qq4Var.x(y47Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) qq4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            jqd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final ck2 G() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ck2 ck2Var : ((LinkedHashMap) this.b).values()) {
            arrayList.add(ck2Var.b);
            arrayList2.add(ck2Var.c);
            arrayList3.add(ck2Var.d);
            arrayList4.add(ck2Var.e);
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
        k7f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ck2(iArr3, d4f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), d4f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), d4f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                return;
            default:
                bm.g3(new be(this, i, (byte) 7), 50L);
                return;
        }
    }

    @Override
    public final boolean I(k87 k87Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (k87Var != e9Var.c) {
                    o87 o87Var = ((bob) k87Var).A;
                    d97 d97Var = e9Var.e;
                    if (d97Var != null) {
                        return d97Var.I(k87Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, k87Var);
                    return true;
                }
                return true;
        }
    }

    public final void J(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object K(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((gw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    @Override
    public final boolean b(qk4 qk4Var) {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        fi1 fi1Var = ((di1) this.b).f;
        fi1Var.E = i;
        fi1Var.d(true);
    }

    @Override
    public final void e(k87 k87Var, boolean z) {
        switch (this.a) {
            case 3:
                if (k87Var instanceof bob) {
                    ((bob) k87Var).z.k().c(false);
                }
                d97 d97Var = ((e9) this.b).e;
                if (d97Var != null) {
                    d97Var.e(k87Var, z);
                    return;
                }
                return;
            default:
                ((bq) this.b).g(k87Var);
                return;
        }
    }

    @Override
    public final Object g(kq4 kq4Var, qz2 qz2Var) {
        Object g = ((qq4) this.b).g(new ua3(kq4Var, (byte) 0), qz2Var);
        if (g == m03.a) {
            return g;
        }
        return mjc.a;
    }

    @Override
    public final CharSequence getContentDescription() {
        p30 p30Var = (p30) this.b;
        return hi6.a0("AccDescrPlayerDuration", null, 2131754801, hi6.G(p30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + hi6.G(p30Var.s2 % 60, "Seconds", new Object[0]), hi6.G(p30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + hi6.G(p30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void invalidate() {
        ((yd2) ((pd2) this.b).b).invalidate();
    }

    @Override
    public final void j(k87 k87Var, o87 o87Var) {
        ((te1) this.b).f.removeCallbacksAndMessages(k87Var);
    }

    @Override
    public final void k(boolean z, float f2) {
        if (z) {
            MediaController.y().f0(MediaController.y().v0, f2);
        }
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null && ab7Var.K3()) {
            ((p30) this.b).R0(ab7Var, false);
        }
    }

    @Override
    public final void n(boolean z) {
        y91 y91Var = (y91) this.b;
        y91Var.finishFragment();
        if (y91.i0(y91Var) != null && y91.j0(y91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) y91.l0(y91Var).getFragmentStack().get(y91.k0(y91Var).getFragmentStack().size() - 2);
            if (eVar instanceof gw1) {
                ((gw1) eVar).j6(y91Var.Q, y91Var.R + 86400, z);
                return;
            }
            return;
        }
        gw1 gw1Var = y91Var.O;
        if (gw1Var != null) {
            gw1Var.j6(y91Var.Q, y91Var.R + 86400, z);
        }
    }

    @Override
    public final void o(String str) {
        ((gw1) ((ko0) this.b).c).pa(str, false);
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void p(ab7 ab7Var) {
        ir2 ir2Var = (ir2) this.b;
        ir2Var.p1.presentFragment(j6a.M(ir2Var.a, ab7Var));
        ir2Var.dismiss();
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final void q(boolean z) {
        on0 on0Var = ((l81) this.b).U;
        if (on0Var != null && on0Var.f != z) {
            on0Var.a(z, true);
        }
    }

    @Override
    public final void s(boolean z) {
        ((iyc) this.b).setEditPillHidden(z);
    }

    @Override
    public final void t(k87 k87Var, o87 o87Var) {
        te1 te1Var = (te1) this.b;
        Handler handler = te1Var.f;
        se1 se1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = te1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (k87Var == ((se1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            se1Var = (se1) arrayList.get(i2);
        }
        handler.postAtTime(new re1(this, se1Var, o87Var, k87Var), k87Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final Task then(Object obj) {
        nka nkaVar = (nka) obj;
        o13 o13Var = ((m13) this.b).e;
        if (nkaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        j13 j13Var = o13.r;
        return Tasks.whenAll(o13Var.h(), o13Var.m.h((y23) o13Var.e.b, null));
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void v(RectF rectF) {
        ((iyc) this.b).l(rectF);
    }

    public final void w(ck2 ck2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        long[] jArr = ck2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(ck2Var.e[0]), ck2Var);
        }
    }

    public final void x(sk0 sk0Var, rk0 rk0Var) {
        iu4 iu4Var = (iu4) this.b;
        if (iu4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (iu4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            iu4 iu4Var2 = (iu4) this.b;
            lk0 lk0Var = (lk0) iu4Var2.D("androidx.biometric.BiometricFragment");
            if (lk0Var == null) {
                lk0Var = new lk0();
                te0 te0Var = new te0(iu4Var2);
                te0Var.f(0, lk0Var, "androidx.biometric.BiometricFragment");
                te0Var.e(true, true);
                iu4Var2.A(true);
                iu4Var2.E();
            }
            gt4 k = lk0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            lk0Var.m0.d = sk0Var;
            int a = l3e.a(sk0Var, rk0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && rk0Var == null) {
                lk0Var.m0.e = lre.a();
            } else {
                lk0Var.m0.e = rk0Var;
            }
            boolean R = lk0Var.R();
            wk0 wk0Var = lk0Var.m0;
            if (R) {
                wk0Var.i = lk0Var.q(2131689577);
            } else {
                wk0Var.i = null;
            }
            if (lk0Var.R() && new pk0(new ok0(k, (byte) 0)).a(255) != 0) {
                lk0Var.m0.l = true;
                lk0Var.T();
            } else if (lk0Var.m0.n) {
                lk0Var.l0.postDelayed(new kk0(lk0Var), 600L);
            } else {
                lk0Var.Y();
            }
        }
    }

    public final LongSparseArray y(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void f(ArrayList arrayList) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void l(boolean z, boolean z2) {
    }

    public yv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yv9(m13 m13Var, String str) {
        this.a = (byte) 26;
        this.b = m13Var;
    }

    public yv9(byte b, boolean z) {
        this.a = b;
    }

    public yv9(LaunchActivity launchActivity, Executor executor, e4e e4eVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            gi6.j("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            iu4 t = launchActivity.t();
            wk0 wk0Var = (wk0) new kx8(launchActivity).g(wk0.class);
            this.b = t;
            wk0Var.b = executor;
            wk0Var.c = e4eVar;
        } else {
            gi6.j("Executor must not be null.");
            throw null;
        }
    }

    @Override
    public final void i(ab7 ab7Var, View view, int i) {
    }
}
