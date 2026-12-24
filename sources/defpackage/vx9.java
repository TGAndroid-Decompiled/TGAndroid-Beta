package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class vx9 implements bk, ia7, uw0, p9a, p08, yva, vm7, s97, v5a, ju1, di8, uj1, oc5, nr2, w43, q63, d50 {
    public static vx9 c;
    public static final wx9 d = new wx9(0, 0, 0, false, false);
    public static final vx9 e = new vx9(new int[]{1, 2}, (byte) 1);
    public static final Object f = new Object();
    public static volatile vx9 h;
    public final byte a;
    public Object b;

    public vx9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new CopyOnWriteArrayList();
                return;
            case 13:
                this.b = new LongSparseArray();
                return;
            default:
                this.b = new vj2[jk.values().length];
                return;
        }
    }

    public static synchronized vx9 a0() {
        vx9 vx9Var;
        synchronized (vx9.class) {
            vx9Var = c;
            if (vx9Var == null) {
                vx9Var = new vx9((byte) 0, false);
                c = vx9Var;
            }
        }
        return vx9Var;
    }

    public static vx9 b0(Context context) {
        vx9 vx9Var;
        synchronized (f) {
            if (h == null) {
                Context applicationContext = context.getApplicationContext();
                vx9 vx9Var2 = new vx9((byte) 2, false);
                fn4 fn4Var = new fn4((byte) 10, false);
                fn4Var.b = applicationContext;
                fn4Var.c = applicationContext.getContentResolver();
                vx9Var2.b = fn4Var;
                h = vx9Var2;
            }
            vx9Var = h;
        }
        return vx9Var;
    }

    @Override
    public final boolean B(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        if (chatAttachAlertPhotoLayout.H0 && !chatAttachAlertPhotoLayout.h1 && chatAttachAlertPhotoLayout.l1 != null && chatAttachAlertPhotoLayout.d1 > 0 && !chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0 && !chatAttachAlertPhotoLayout.c0) {
            u22 u22Var = chatAttachAlertPhotoLayout.d;
            if (!u22Var.N && u22Var.H1 == chatAttachAlertPhotoLayout && u22Var.I1 == null && s62Var.getTranslationY() == 0.0f && !s62Var.getFastScroll().n && !s62Var.getFastScroll().m0 && !PhotoViewer.s0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void C() {
        boolean z;
        rq2 rq2Var = (rq2) this.b;
        mn0 mn0Var = rq2Var.a;
        or2 or2Var = rq2Var.w;
        if (or2Var.n && or2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        mn0Var.a(z, true);
        rq2Var.d.g3.O(true);
    }

    @Override
    public final void E() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        switch (this.a) {
            case 3:
                b1 b1Var = (b1) this.b;
                b1Var.i1(i, i2, z);
                b1Var.dismiss();
                return;
            default:
                bm.h3(new be(this, i, (byte) 7), 50L);
                return;
        }
    }

    @Override
    public final void G(boolean z) {
        ((t1d) this.b).setEditPillHidden(z);
    }

    @Override
    public final void H(Exception exc) {
        rtd.d("DecoderAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final boolean H0(int i, View view) {
        return false;
    }

    @Override
    public final void I() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (!u22Var.m() && !u22Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.Z0 = i;
        ih9 fastScroll = s62Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.f0(0.0f);
            chatAttachAlertPhotoLayout.G1.addListener(new v5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.g0();
        int childCount = s62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = s62Var.getChildAt(i2);
            if (childAt instanceof li8) {
                childAt.setClipToOutline(false);
            }
        }
        s62Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void J() {
        ((ChatAttachAlertPhotoLayout) this.b).Q.P0(true);
    }

    @Override
    public final void K(p97 p97Var, t97 t97Var) {
        pe1 pe1Var = (pe1) this.b;
        Handler handler = pe1Var.f;
        oe1 oe1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = pe1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (p97Var == ((oe1) arrayList.get(i)).b) {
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
            oe1Var = (oe1) arrayList.get(i2);
        }
        handler.postAtTime(new ne1(this, oe1Var, t97Var, p97Var), p97Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final float L() {
        return o40.d(9.66f, oh0.h(((i81) this.b).Q), 0);
    }

    @Override
    public final void M(RectF rectF) {
        ((t1d) this.b).l(rectF);
    }

    @Override
    public final int N() {
        return ((i81) this.b).R;
    }

    @Override
    public final void O() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override
    public final int P(Object obj) {
        if (obj instanceof sx4) {
            px4 px4Var = ((ChatAttachAlertPhotoLayout) this.b).l1;
            if (px4Var != null) {
                sx4 sx4Var = (sx4) obj;
                sx4[] sx4VarArr = px4Var.e;
                for (int i = 0; i < sx4VarArr.length; i++) {
                    sx4 sx4Var2 = sx4VarArr[i];
                    if (sx4Var2 == sx4Var || sx4Var2.d(sx4Var)) {
                        return ChatAttachAlertPhotoLayout.R1.size() + i;
                    }
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        }
        int indexOf = ChatAttachAlertPhotoLayout.R1.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void P0(Object obj) {
        kk0 kk0Var = (kk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (kk0Var.S()) {
                kk0Var.X(kk0Var.q(2131689614));
            }
            vk0 vk0Var = kk0Var.m0;
            if (!vk0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = vk0Var.b;
                if (executor == null) {
                    executor = new ik0((byte) 1);
                }
                executor.execute(new bk0(kk0Var, (byte) 0));
            }
            vk0 vk0Var2 = kk0Var.m0;
            hr7 hr7Var = vk0Var2.s;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var2.s = hr7Var;
            }
            vk0.f(hr7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void Q(rc5 rc5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q22 q22Var = chatAttachAlertPhotoLayout.c1;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        i72Var.b();
        boolean z = i72Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.g1) {
            i = bm.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.B1;
        int max = Math.max(0, i72Var.s - i72Var.r);
        if (z && !chatAttachAlertPhotoLayout.g1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.Q.getPaddingBottom();
        rc5Var.j = z2;
        rc5Var.k = z3;
        rc5Var.l = max;
        rc5Var.m = i;
        rc5Var.n = paddingBottom;
        int i2 = rc5Var.a;
        while (i2 <= rc5Var.b) {
            q22Var.b(chatAttachAlertPhotoLayout.d1, bm.M(2.0f), i2, chatAttachAlertPhotoLayout.t0(i2));
            int i3 = q22Var.c;
            int i4 = q22Var.b;
            int i5 = q22Var.d;
            int i6 = q22Var.a;
            int i7 = i2;
            rc5Var.p(i7, i3, i3, i4, i5, xr1.l(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.y0(i2, i3, chatAttachAlertPhotoLayout.e1));
            i2 = i7 + 1;
        }
    }

    @Override
    public final void S() {
        ((g63) this.b).e.invalidate();
    }

    @Override
    public final float T() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return topScrollOffset + chatAttachAlertPhotoLayout.a1.c.m;
    }

    @Override
    public final View U() {
        return (t1d) this.b;
    }

    @Override
    public final int V() {
        return ((ChatAttachAlertPhotoLayout) this.b).X0;
    }

    @Override
    public final void W(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.Z0;
            SharedPreferences.Editor edit = pk7.e1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = s62Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = s62Var.getChildAt(i3);
            if ((childAt instanceof li8) && (childAt.getTag() instanceof Integer)) {
                i72Var.L((li8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (i72Var.b() > 30 && u22Var.S0) {
            chatAttachAlertPhotoLayout.f0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.l0();
        u22Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.h0();
        s62Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override
    public final void X(long j, int i, long j2) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40(vj2Var, i, j, j2, (byte) 0));
        }
    }

    public final void Y(rk0 rk0Var, qk0 qk0Var) {
        iu4 iu4Var = (iu4) this.b;
        if (iu4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (iu4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            iu4 iu4Var2 = (iu4) this.b;
            kk0 kk0Var = (kk0) iu4Var2.D("androidx.biometric.BiometricFragment");
            if (kk0Var == null) {
                kk0Var = new kk0();
                te0 te0Var = new te0(iu4Var2);
                te0Var.f(0, kk0Var, "androidx.biometric.BiometricFragment");
                te0Var.e(true, true);
                iu4Var2.A(true);
                iu4Var2.E();
            }
            ht4 k = kk0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            kk0Var.m0.d = rk0Var;
            int a = c6e.a(rk0Var, qk0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && qk0Var == null) {
                kk0Var.m0.e = jue.a();
            } else {
                kk0Var.m0.e = qk0Var;
            }
            boolean R = kk0Var.R();
            vk0 vk0Var = kk0Var.m0;
            if (R) {
                vk0Var.i = kk0Var.q(2131689577);
            } else {
                vk0Var.i = null;
            }
            if (kk0Var.R() && new ok0(new nk0(k)).a(255) != 0) {
                kk0Var.m0.l = true;
                kk0Var.T();
            } else if (kk0Var.m0.n) {
                kk0Var.l0.postDelayed(new jk0(kk0Var), 600L);
            } else {
                kk0Var.Y();
            }
        }
    }

    public final LongSparseArray Z(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final void b(Object obj) {
        l33 l33Var = (l33) obj;
        l33Var.getClass();
        gc1 gc1Var = (gc1) this.b;
        if (gc1Var.r() instanceof fw7) {
            gc1Var.resumeWith(new ap9(l33Var));
        }
    }

    @Override
    public final void c(int i, boolean z) {
        ci1 ci1Var = ((ai1) this.b).f;
        ci1Var.E = i;
        ci1Var.d(true);
    }

    public final boolean c0(a67 a67Var) {
        fn4 fn4Var = (fn4) this.b;
        d67 d67Var = a67Var.a;
        fn4Var.getClass();
        int i = d67Var.c;
        String str = d67Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) fn4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !fn4Var.v(d67Var, "android.permission.STATUS_BAR_SERVICE") && !fn4Var.v(d67Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) fn4Var.c, "enabled_notification_listeners");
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
            rtd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void close() {
        ((rq2) this.b).finishFragment();
    }

    @Override
    public final int d(View view) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    public final void d0(rd1 rd1Var, Thread thread, Throwable th) {
        l13 l13Var = (l13) this.b;
        synchronized (l13Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            cte.a();
            try {
                try {
                    hqc.a(((w23) l13Var.e.b).b(new j13(l13Var, System.currentTimeMillis(), th, thread, rd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    public final void e0(long j, long j2, long j3, Object obj) {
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

    @Override
    public final void f(int i) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be(vj2Var, i, (byte) 5));
        }
    }

    @Override
    public final void f0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((zv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void g(p97 p97Var, boolean z) {
        switch (this.a) {
            case 4:
                if (p97Var instanceof nqb) {
                    ((nqb) p97Var).z.k().c(false);
                }
                ia7 ia7Var = ((e9) this.b).e;
                if (ia7Var != null) {
                    ia7Var.g(p97Var, z);
                    return;
                }
                return;
            default:
                ((bq) this.b).g(p97Var);
                return;
        }
    }

    @Override
    public final boolean g0(p97 p97Var) {
        switch (this.a) {
            case 4:
                e9 e9Var = (e9) this.b;
                if (p97Var != e9Var.c) {
                    t97 t97Var = ((nqb) p97Var).A;
                    ia7 ia7Var = e9Var.e;
                    if (ia7Var != null) {
                        return ia7Var.g0(p97Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, p97Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        p30 p30Var = (p30) this.b;
        return wi6.a0("AccDescrPlayerDuration", null, 2131754801, wi6.G(p30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + wi6.G(p30Var.s2 % 60, "Seconds", new Object[0]), wi6.G(p30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + wi6.G(p30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(boolean z) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new ync((byte) 3, vj2Var, z));
        }
    }

    public final Object h0(long j, long j2, long j3) {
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
    public final boolean i() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        cj9 N = chatAttachAlertPhotoLayout.Q.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    public final void i0(CarIcon carIcon) {
        if (carIcon != null && carIcon.getType() == 1) {
            IconCompat icon = carIcon.getIcon();
            if (icon != null) {
                int i = icon.i();
                for (int i2 : (int[]) this.b) {
                    if (i == i2) {
                        if (i == 4 && !"content".equalsIgnoreCase(icon.j().getScheme())) {
                            vi6.h(icon, "Unsupported URI scheme for: ");
                            return;
                        }
                        return;
                    }
                }
                vi6.i(nu9.k(i, "Custom icon type is not allowed: "));
                return;
            }
            cub.b("Custom icon does not have a backing IconCompat");
        }
    }

    @Override
    public final void k(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        vj2 vj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu(vj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void l(boolean z, float f2) {
        if (z) {
            MediaController.y().f0(MediaController.y().v0, f2);
        }
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && fc7Var.S3()) {
            ((p30) this.b).S0(fc7Var, false);
        }
    }

    @Override
    public final void m(nm5 nm5Var) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, nm5Var, (byte) 0));
        }
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final Object n(int i) {
        if (i >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.R1;
            int size = arrayList.size();
            if (i < size) {
                return arrayList.get(i);
            }
            int i2 = i - size;
            px4 px4Var = ((ChatAttachAlertPhotoLayout) this.b).l1;
            if (px4Var != null) {
                sx4[] sx4VarArr = px4Var.e;
                if (i2 < sx4VarArr.length) {
                    return sx4VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void o(boolean z) {
        mn0 mn0Var = ((i81) this.b).U;
        if (mn0Var != null && mn0Var.f != z) {
            mn0Var.a(z, true);
        }
    }

    @Override
    public final void onResult(Object obj) {
        s33 s33Var = (s33) obj;
        s33Var.getClass();
        gc1 gc1Var = (gc1) this.b;
        if (gc1Var.r() instanceof fw7) {
            gc1Var.resumeWith(s33Var);
        }
    }

    @Override
    public final void p(boolean z) {
        v91 v91Var = (v91) this.b;
        v91Var.finishFragment();
        if (v91.h0(v91Var) != null && v91.i0(v91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) v91.k0(v91Var).getFragmentStack().get(v91.j0(v91Var).getFragmentStack().size() - 2);
            if (eVar instanceof zv1) {
                ((zv1) eVar).j6(v91Var.Q, v91Var.R + 86400, z);
                return;
            }
            return;
        }
        zv1 zv1Var = v91Var.O;
        if (zv1Var != null) {
            zv1Var.j6(v91Var.Q, v91Var.R + 86400, z);
        }
    }

    @Override
    public final void q() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final void r(p97 p97Var, t97 t97Var) {
        ((pe1) this.b).f.removeCallbacksAndMessages(p97Var);
    }

    @Override
    public final void u(long j) {
        ((rq2) this.b).presentFragment(zv1.fa(j));
    }

    @Override
    public final void v() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ((ChatAttachAlertPhotoLayout) this.b).T0();
    }

    @Override
    public final void w() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void x(String str) {
        ((zv1) ((io0) this.b).c).ra(str, false);
    }

    @Override
    public final void y(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        i72 i72Var = chatAttachAlertPhotoLayout.S;
        i72Var.b();
        int i4 = chatAttachAlertPhotoLayout.X0;
        boolean z = i72Var.f;
        chatAttachAlertPhotoLayout.X0 = i;
        i72Var.b();
        boolean z2 = i72Var.f;
        q22 q22Var = chatAttachAlertPhotoLayout.Y0;
        q22Var.b(chatAttachAlertPhotoLayout.d1, bm.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.W0 = q22Var.c;
        r32 r32Var = chatAttachAlertPhotoLayout.R;
        r32Var.x1(i);
        int i5 = q22Var.d;
        int i6 = q22Var.e;
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        if (s62Var.getPaddingLeft() != i5 || s62Var.getPaddingRight() != i6) {
            s62Var.setPadding(i5, s62Var.getPaddingTop(), i6, s62Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    i72Var.j(i4, i);
                } else {
                    i72Var.s(i4);
                }
            } else if (z2) {
                i72Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.W0, chatAttachAlertPhotoLayout.e1);
        if (y0 != chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.V = y0;
            i72Var.g(i72Var.b() - 1);
        }
        boolean z3 = i72Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.B1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.a1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        r32Var.g1(i3, Math.round(f3) - s62Var.getPaddingTop());
    }

    @Override
    public final void z(nm5 nm5Var) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, nm5Var, (byte) 1));
        }
    }

    @Override
    public final void A() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void C0(boolean z) {
    }

    @Override
    public final void D(int i) {
    }

    @Override
    public final void M0(boolean z) {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void j(ArrayList arrayList) {
    }

    @Override
    public final void t(boolean z, boolean z2) {
    }

    public vx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public vx9(byte b, boolean z) {
        this.a = b;
    }

    public vx9(LaunchActivity launchActivity, Executor executor, i7e i7eVar) {
        this.a = (byte) 12;
        if (launchActivity == null) {
            vi6.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            iu4 u = launchActivity.u();
            vk0 vk0Var = (vk0) new wh8(launchActivity).p0(vk0.class);
            this.b = u;
            vk0Var.b = executor;
            vk0Var.c = i7eVar;
        } else {
            vi6.i("Executor must not be null.");
            throw null;
        }
    }
}
