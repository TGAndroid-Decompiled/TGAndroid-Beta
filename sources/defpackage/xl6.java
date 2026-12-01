package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
public class xl6 implements vv7, pq, kv7, o3a, ya1, c57, jb9, upa, au5, cd9, hq2, l33, g53, e40, l0a, yi8 {
    public static xl6 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final aye e = new aye((byte) 1);

    public xl6(byte b) {
        n4f n4fVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new w4(this);
                    return;
                } else {
                    this.b = new w4(this);
                    return;
                }
            case 26:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                try {
                    n4fVar = (n4f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    n4fVar = e;
                }
                n4f[] n4fVarArr = {aye.b, n4fVar};
                ?? obj = new Object();
                obj.a = n4fVarArr;
                Charset charset = qye.a;
                this.b = obj;
                return;
        }
    }

    public static xl6 I0() {
        xl6 xl6Var;
        synchronized (c) {
            xl6Var = d;
            if (xl6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                xl6 xl6Var2 = new xl6(handlerThread.getLooper());
                d = xl6Var2;
                xl6Var = xl6Var2;
            }
        }
        return xl6Var;
    }

    public static xl6 J0(int i) {
        boolean z;
        Point point = gl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new xl6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new xl6(i2, i3, new int[]{i3, i2});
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
            return new xl6(i2, i3, new int[0]);
        }
        return new xl6(i3, i2, new int[0]);
    }

    public static Task O0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        psb.c(1, new ewd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void A0(long j, int i, long j2) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new v30(ni2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean B() {
        rw3 rw3Var = (rw3) this.b;
        if (rw3Var.J1 == rw3Var.h1 && rw3Var.t1 && "inapp".equals(fg7.s1(rw3Var.a).l4.R0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, x3a x3aVar) {
        return false;
    }

    @Override
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        mj0 mj0Var = (mj0) this.b;
        if (charSequence != null) {
            if (mj0Var.S()) {
                mj0Var.X(charSequence);
            }
            xj0 xj0Var = mj0Var.m0;
            cn7 cn7Var = xj0Var.q;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.q = cn7Var;
            }
            xj0.f(cn7Var, null);
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    public v4 F0(int i) {
        return null;
    }

    @Override
    public final boolean F1(int i) {
        if (i == ((c2a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    public v4 H0(int i) {
        return null;
    }

    @Override
    public final boolean I(String str, ra1 ra1Var) {
        return false;
    }

    @Override
    public final void J(pi5 pi5Var) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, pi5Var, (byte) 1));
        }
    }

    @Override
    public final View L() {
        return ((rw3) this.b).J1;
    }

    public final void L0(uc1 uc1Var, Thread thread, Throwable th) {
        b03 b03Var = (b03) this.b;
        synchronized (b03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            oke.a();
            try {
                try {
                    aic.a(((l13) b03Var.e.b).b(new zz2(b03Var, System.currentTimeMillis(), th, thread, uc1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final boolean M() {
        return false;
    }

    public boolean M0(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject N0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(lo2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        lo2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    lo2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            lo2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            lo2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final void P() {
        ((w43) this.b).e.invalidate();
    }

    @Override
    public final int R() {
        return ((rw3) this.b).K1;
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final String V() {
        return ((cw0) this.b).j0;
    }

    @Override
    public final void W() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return ((dc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final tk8 Y() {
        return null;
    }

    @Override
    public final void a(Object obj) {
        z13 z13Var = (z13) obj;
        z13Var.getClass();
        jb1 jb1Var = (jb1) this.b;
        if (jb1Var.r() instanceof xq7) {
            jb1Var.resumeWith(new bj9(z13Var));
        }
    }

    @Override
    public final void a2(ArrayList arrayList) {
        boolean z;
        c2a c2aVar = (c2a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            c2aVar.K.add(((k0a) arrayList.get(i)).a);
        }
        hk3 hk3Var = c2aVar.V;
        if (hk3Var != null) {
            if (c2aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            hk3Var.d(z, false);
        }
        c2aVar.f();
    }

    @Override
    public final void b() {
        a4d a4dVar = ((rw3) this.b).i1;
        if (a4dVar != null && a4dVar.x) {
            a4dVar.a.f0();
            a4dVar.n();
            a4dVar.g0.d(true, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c(long j) {
        ((lp2) this.b).presentFragment(ov1.ga(j));
    }

    @Override
    public final float c0() {
        return m00.d(9.66f, pg0.h(((wj1) this.b).U0), 0);
    }

    @Override
    public final void close() {
        ((lp2) this.b).finishFragment();
    }

    @Override
    public final void d0() {
        rw3 rw3Var = (rw3) this.b;
        rw3Var.I1 = null;
        rw3Var.z0();
    }

    @Override
    public final void e() {
        boolean z;
        lp2 lp2Var = (lp2) this.b;
        qm0 qm0Var = lp2Var.a;
        iq2 iq2Var = lp2Var.w;
        if (iq2Var.n && iq2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        qm0Var.a(z, true);
        lp2Var.d.g3.O(true);
    }

    @Override
    public final void e0(Exception exc) {
        bld.d("DecoderAudioRenderer", "Audio sink error", exc);
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 1));
        }
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void f(int i) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new yd(ni2Var, i, (byte) 4));
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 10:
                return null;
            default:
                return " ";
        }
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        z77 messageObject;
        kg1 kg1Var = (kg1) this.b;
        HashSet hashSet = kg1Var.r0;
        if ((view instanceof rl1) && (messageObject = ((rl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                kg1Var.a1(true);
                kg1Var.O0();
                kg1Var.F.f();
                return;
            }
        }
        kg1Var.M0(view, f, f2);
    }

    @Override
    public final int h0() {
        wj1 wj1Var = (wj1) this.b;
        return wj1Var.V0 + wj1Var.W0;
    }

    @Override
    public final void i(boolean z) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new cgc((byte) 3, ni2Var, z));
        }
    }

    @Override
    public final void i0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override
    public final int j0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof nc8)) {
            nc8 nc8Var = (nc8) view;
            nc8Var.y.d(nc8Var);
        }
    }

    @Override
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        ni2 ni2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new ht(ni2Var, j, (byte) 2));
        }
    }

    @Override
    public final void m0() {
        ((rw3) this.b).A0();
    }

    @Override
    public final void n(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                jl0.j1 = f;
                wra wraVar = ((jl0) obj).h1;
                wraVar.K();
                wraVar.L();
                return;
            default:
                rtb rtbVar = (rtb) ((oz0) obj);
                int i = (int) (etb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                etb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = rtbVar.f.e;
                    eb9 eb9Var = (eb9) themeActivity.b.L(themeActivity.g0);
                    if (eb9Var != null) {
                        ((nqb) eb9Var.a).setText(ue6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (etb.q * 100.0f))));
                    }
                    etb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final int n0() {
        return ((rw3) this.b).L1;
    }

    @Override
    public final void o(int i) {
        boolean z;
        c2a c2aVar = (c2a) this.b;
        c2aVar.E0--;
        c2aVar.f0 = i;
        if (c2aVar.g0 != i) {
            c2aVar.s.clear();
        }
        if (c2aVar.h0 != i) {
            c2aVar.J.clear();
        }
        c2aVar.O = true;
        hk3 hk3Var = c2aVar.V;
        if (hk3Var != null) {
            if (c2aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            hk3Var.d(z, true);
        }
        c2aVar.f();
        hk3 hk3Var2 = c2aVar.V;
        if (hk3Var2 != null) {
            hk3Var2.c();
        }
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final void onDismiss() {
        cw0 cw0Var = (cw0) this.b;
        cw0Var.v("scan_qr_popup_closed", null);
        cw0Var.i0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        h23 h23Var = (h23) obj;
        h23Var.getClass();
        jb1 jb1Var = (jb1) this.b;
        if (jb1Var.r() instanceof xq7) {
            jb1Var.resumeWith(h23Var);
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void q(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        boolean z;
        f8d f8dVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = f8dVar.d();
        ap apVar = (ap) this.b;
        Context context = apVar.e;
        int d3 = f8dVar.d();
        ActionBarContextView actionBarContextView = apVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) apVar.E.getLayoutParams();
            boolean z3 = true;
            if (apVar.E.isShown()) {
                if (apVar.m0 == null) {
                    apVar.m0 = new Rect();
                    apVar.n0 = new Rect();
                }
                Rect rect = apVar.m0;
                Rect rect2 = apVar.n0;
                rect.set(f8dVar.b(), f8dVar.d(), f8dVar.c(), f8dVar.a());
                ViewGroup viewGroup = apVar.K;
                Method method = moc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = apVar.K;
                WeakHashMap weakHashMap = pmc.a;
                f8d a = imc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && apVar.M == null) {
                    View view2 = new View(context);
                    apVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    apVar.K.addView(apVar.M, -1, layoutParams);
                } else {
                    View view3 = apVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            apVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = apVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = apVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!apVar.R && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                apVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = apVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            f8dVar2 = f8dVar.f(f8dVar.b(), d3, f8dVar.c(), f8dVar.a());
        } else {
            f8dVar2 = f8dVar;
        }
        return pmc.i(view, f8dVar2);
    }

    @Override
    public final void s(boolean z) {
        Runnable runnable = ((wj1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean s0(int i) {
        rr6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(pi5 pi5Var) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, pi5Var, (byte) 0));
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void v(String str) {
        cw0 cw0Var = (cw0) this.b;
        try {
            cw0Var.Q = System.currentTimeMillis();
            cw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final boolean w(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 10:
                ((jl0) this.b).h1.L();
                return;
            default:
                return;
        }
    }

    @Override
    public final void y() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        xb1 xb1Var = ((dc1) this.b).f;
        if (xb1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xb1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yw3.l(spannableStringBuilder, xb1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            xb1Var.setText(spannableStringBuilder);
            xb1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    private final void K0() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void E0(String str) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void N(dj8 dj8Var) {
    }

    @Override
    public final void S(float f) {
    }

    public void Z(int i) {
    }

    @Override
    public final void a0(boolean z) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void g0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    public void p0(int i) {
    }

    @Override
    public final void r0(boolean z) {
    }

    @Override
    public final void u0(rl7 rl7Var) {
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public xl6(Looper looper) {
        this.a = (byte) 0;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public xl6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xl6(df4 df4Var) {
        this.a = (byte) 13;
        this.b = new File((File) df4Var.c, "com.crashlytics.settings.json");
    }

    public xl6(boolean z) {
        this.a = (byte) 6;
        this.b = new AtomicBoolean(z);
    }

    public xl6(int i, int i2, int[] iArr) {
        this.a = (byte) 8;
        lu5[] lu5VarArr = new lu5[(iArr.length / 2) + 1];
        this.b = lu5VarArr;
        lu5 lu5Var = new lu5(i, i2);
        int i3 = 0;
        lu5VarArr[0] = lu5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((lu5[]) this.b)[i4] = new lu5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }
}
