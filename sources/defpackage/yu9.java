package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class yu9 implements ok, c97, kw0, pz7, f3a, ac1, z6a, d87, zj1, sd5, kc4, uc9, ar2, c43, x53, x50 {
    public static yu9 c;
    public static final zu9 d = new zu9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile yu9 f;
    public final byte a;
    public Object b;

    public yu9(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        ly5[] ly5VarArr = new ly5[(iArr.length / 2) + 1];
        this.b = ly5VarArr;
        ly5 ly5Var = new ly5(i, i2);
        int i3 = 0;
        ly5VarArr[0] = ly5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((ly5[]) this.b)[i4] = new ly5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public static synchronized yu9 I0() {
        yu9 yu9Var;
        synchronized (yu9.class) {
            yu9Var = c;
            if (yu9Var == null) {
                yu9Var = new yu9((byte) 0, false);
                c = yu9Var;
            }
        }
        return yu9Var;
    }

    public static yu9 J0(Context context) {
        yu9 yu9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                yu9 yu9Var2 = new yu9((byte) 1, false);
                dy3 dy3Var = new dy3((byte) 17, false);
                dy3Var.b = applicationContext;
                dy3Var.c = applicationContext.getContentResolver();
                yu9Var2.b = dy3Var;
                f = yu9Var2;
            }
            yu9Var = f;
        }
        return yu9Var;
    }

    public static yu9 M0(int i) {
        boolean z;
        Point point = nm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new yu9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new yu9(i2, i3, new int[]{i3, i2});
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
            return new yu9(i2, i3, new int[0]);
        }
        return new yu9(i3, i2, new int[0]);
    }

    @Override
    public final void A(long j) {
        ((fq2) this.b).presentFragment(yv1.ra(j));
    }

    @Override
    public final boolean A0(j87 j87Var) {
        switch (this.a) {
            case 3:
                c9 c9Var = (c9) this.b;
                if (j87Var != c9Var.c) {
                    n87 n87Var = ((fmb) j87Var).A;
                    c97 c97Var = c9Var.e;
                    if (c97Var != null) {
                        return c97Var.A0(j87Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((nq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, j87Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        rf2 rf2Var = (rf2) this.b;
        rf2Var.a.Hb(null, rf2Var.e, rf2Var.b, view, 0.0f, 0.0f, id9Var, false, z, z2, false);
        nm.h3(new va2(this, (byte) 4));
    }

    @Override
    public final String B0() {
        return ((hx0) this.b).m0;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        a1 a1Var = (a1) this.b;
        a1Var.i1(i, i2, z);
        a1Var.dismiss();
    }

    @Override
    public final void C0(long j, int i, long j2) {
        v37 v37Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new n50(v37Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void D(String str) {
        hx0 hx0Var = (hx0) this.b;
        try {
            hx0Var.T = System.currentTimeMillis();
            hx0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void D0(boolean z) {
        ((blf) this.b).setLanguagePillHidden(z);
    }

    @Override
    public final void E() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((ChatAttachAlertPhotoLayout) this.b).T0();
    }

    @Override
    public final void E0(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        q62 q62Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = gj7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = q62Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = q62Var.getChildAt(i3);
            if ((childAt instanceof lg8) && (childAt.getTag() instanceof Integer)) {
                g72Var.L((lg8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (g72Var.b() > 30 && v22Var.V0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.m0();
        v22Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        q62Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override
    public final void F() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final qt0 F0() {
        return null;
    }

    @Override
    public final void G(int i, float f2, float f3, lc4 lc4Var) {
        ((la2) this.b).r0(f2);
    }

    @Override
    public final void G0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zk0 zk0Var = (zk0) this.b;
        if (charSequence != null) {
            if (zk0Var.S()) {
                zk0Var.X(charSequence);
            }
            kl0 kl0Var = zk0Var.p0;
            hq7 hq7Var = kl0Var.q;
            if (hq7Var == null) {
                hq7Var = new hq7();
                kl0Var.q = hq7Var;
            }
            kl0.f(hq7Var, null);
        }
    }

    @Override
    public final void H() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        ay ayVar = lVar.O;
        if (ayVar != null) {
            if (!ayVar.h) {
                ayVar.h = true;
                ayVar.release();
                ayVar.O.p();
            }
        } else if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    @Override
    public final void I(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        g72Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = g72Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        g72Var.b();
        boolean z2 = g72Var.f;
        r22 r22Var = chatAttachAlertPhotoLayout.b1;
        r22Var.b(chatAttachAlertPhotoLayout.g1, nm.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.Z0 = r22Var.c;
        r32 r32Var = chatAttachAlertPhotoLayout.U;
        r32Var.x1(i);
        int i5 = r22Var.d;
        int i6 = r22Var.e;
        q62 q62Var = chatAttachAlertPhotoLayout.T;
        if (q62Var.getPaddingLeft() != i5 || q62Var.getPaddingRight() != i6) {
            q62Var.setPadding(i5, q62Var.getPaddingTop(), i6, q62Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    g72Var.j(i4, i);
                } else {
                    g72Var.s(i4);
                }
            } else if (z2) {
                g72Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            g72Var.g(g72Var.b() - 1);
        }
        boolean z3 = g72Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        r32Var.g1(i3, Math.round(f3) - q62Var.getPaddingTop());
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean K(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q62 q62Var = chatAttachAlertPhotoLayout.T;
        if (chatAttachAlertPhotoLayout.K0 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 != null && chatAttachAlertPhotoLayout.g1 > 0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !chatAttachAlertPhotoLayout.f0) {
            v22 v22Var = chatAttachAlertPhotoLayout.d;
            if (!v22Var.Q && v22Var.K1 == chatAttachAlertPhotoLayout && v22Var.L1 == null && q62Var.getTranslationY() == 0.0f && !q62Var.getFastScroll().n && !q62Var.getFastScroll().p0 && !PhotoViewer.s0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void K0(RectF rectF) {
        rectF.set(((blf) this.b).W);
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final boolean L0(w47 w47Var) {
        dy3 dy3Var = (dy3) this.b;
        z47 z47Var = w47Var.a;
        dy3Var.getClass();
        int i = z47Var.c;
        String str = z47Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) dy3Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !dy3Var.x(z47Var, "android.permission.STATUS_BAR_SERVICE") && !dy3Var.x(z47Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) dy3Var.c, "enabled_notification_listeners");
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
            cdg.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void M(g8h g8hVar) {
        v37 v37Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new o50(v37Var, g8hVar, (byte) 1));
        }
    }

    @Override
    public final void O() {
        boolean z;
        fq2 fq2Var = (fq2) this.b;
        fo0 fo0Var = fq2Var.a;
        br2 br2Var = fq2Var.w;
        if (br2Var.n && br2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        fq2Var.d.j3.O(true);
    }

    public final void O0(long j) {
        boolean z;
        rd3 rd3Var = (rd3) this.b;
        cb4 cb4Var = rd3Var.o;
        if (j < 0 && j != -9223372036854775807L) {
            z = false;
        } else {
            z = true;
        }
        evh.f(z);
        cb4Var.b = j;
        iye iyeVar = rd3Var.q;
        iyeVar.getClass();
        iyeVar.e();
        iyeVar.i.d(null, 4, 0, 0).b();
    }

    @Override
    public final void R() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final Paint.FontMetricsInt S() {
        return ((ed1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void T() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        q62 q62Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (!v22Var.m() && !v22Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.c1 = i;
        re9 fastScroll = q62Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.g0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new u5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.h0();
        int childCount = q62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = q62Var.getChildAt(i2);
            if (childAt instanceof lg8) {
                childAt.setClipToOutline(false);
            }
        }
        q62Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    public final void U0(wd1 wd1Var, Thread thread, Throwable th) {
        s03 s03Var = (s03) this.b;
        synchronized (s03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            jfh.a();
            try {
                try {
                    i8f.a(((d23) s03Var.e.b).b(new q03(s03Var, System.currentTimeMillis(), th, thread, wd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final void V(Exception exc) {
        cdg.e("DecoderAudioRenderer", "Audio sink error", exc);
        v37 v37Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new l50(v37Var, exc, (byte) 1));
        }
    }

    public final JSONObject V0() {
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
                        jSONObject = new JSONObject(ep2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        ep2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    ep2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            ep2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            ep2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final void W(int i, boolean z) {
        ((k) this.b).g(i, z);
    }

    @Override
    public final void X() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    @Override
    public final View X0() {
        return (blf) this.b;
    }

    @Override
    public final void a(float f2) {
        byte b = this.a;
    }

    @Override
    public final void a0(float f2, int i) {
        la2 la2Var = (la2) this.b;
        la2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !la2Var.S) {
            la2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                la2Var.I.setFocusableInTouchMode(false);
            }
        }
        yv7.e().k(yv7.m1, 512);
    }

    @Override
    public final void b(int i, boolean z) {
        switch (this.a) {
            case 11:
                hq0 hq0Var = ((cq0) this.b).d;
                hq0Var.h0 = i;
                hq0Var.R0(true);
                return;
            default:
                gi1 gi1Var = ((ei1) this.b).f;
                gi1Var.H = i;
                gi1Var.d(true);
                return;
        }
    }

    @Override
    public final void c(int i) {
        v37 v37Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new xe(v37Var, i, (byte) 5));
        }
    }

    @Override
    public final void c0() {
        ((FfmpegAudioRenderer) this.b).e0 = true;
    }

    @Override
    public final void close() {
        ((fq2) this.b).finishFragment();
    }

    @Override
    public final int d(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final int d0(Object obj) {
        if (obj instanceof oy4) {
            ly4 ly4Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (ly4Var != null) {
                oy4 oy4Var = (oy4) obj;
                oy4[] oy4VarArr = ly4Var.e;
                for (int i = 0; i < oy4VarArr.length; i++) {
                    oy4 oy4Var2 = oy4VarArr[i];
                    if (oy4Var2 == oy4Var || oy4Var2.d(oy4Var)) {
                        return ChatAttachAlertPhotoLayout.U1.size() + i;
                    }
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        }
        int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        switch (this.a) {
            case 3:
                if (j87Var instanceof fmb) {
                    ((fmb) j87Var).z.k().c(false);
                }
                c97 c97Var = ((c9) this.b).e;
                if (c97Var != null) {
                    c97Var.e(j87Var, z);
                    return;
                }
                return;
            default:
                ((nq) this.b).g(j87Var);
                return;
        }
    }

    @Override
    public final void e0(g8h g8hVar) {
        v37 v37Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new o50(v37Var, g8hVar, (byte) 0));
        }
    }

    @Override
    public final void f() {
        byte b = this.a;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final void h(boolean z) {
        v37 v37Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new a6f(v37Var, z, (byte) 3));
        }
    }

    @Override
    public final boolean i() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        kg9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j() {
        ay ayVar = ((k) this.b).P.O;
        if (ayVar != null) {
            ayVar.a(true);
        }
    }

    @Override
    public final void l0() {
        ((n53) this.b).e.invalidate();
    }

    @Override
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.l0 = true;
        v37 v37Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) v37Var.b;
        if (handler != null) {
            handler.post(new tu(v37Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void o(boolean z, float f2) {
        nje njeVar = (nje) ((t01) this.b);
        int i = (int) (aje.q * 100.0f);
        int i2 = (int) (f2 * 100.0f);
        aje.q = f2;
        if (i != i2) {
            ThemeActivity themeActivity = njeVar.f.e;
            ue9 ue9Var = (ue9) themeActivity.b.N(themeActivity.j0);
            if (ue9Var != null) {
                ((jge) ue9Var.a).setText(ki6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (aje.q * 100.0f))));
            }
            aje.B(true);
        }
    }

    @Override
    public final void onDismiss() {
        hx0 hx0Var = (hx0) this.b;
        hx0Var.v("scan_qr_popup_closed", null);
        hx0Var.l0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        z23 z23Var = (z23) obj;
        z23Var.getClass();
        lc1 lc1Var = (lc1) this.b;
        if (lc1Var.r() instanceof gv7) {
            lc1Var.resumeWith(z23Var);
        }
    }

    @Override
    public final Object q(int i) {
        if (i >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            int size = arrayList.size();
            if (i < size) {
                return arrayList.get(i);
            }
            int i2 = i - size;
            ly4 ly4Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (ly4Var != null) {
                oy4[] oy4VarArr = ly4Var.e;
                if (i2 < oy4VarArr.length) {
                    return oy4VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void q0(vd5 vd5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        r22 r22Var = chatAttachAlertPhotoLayout.f1;
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        g72Var.b();
        boolean z = g72Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.j1) {
            i = nm.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, g72Var.s - g72Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        vd5Var.j = z2;
        vd5Var.k = z3;
        vd5Var.l = max;
        vd5Var.m = i;
        vd5Var.n = paddingBottom;
        int i2 = vd5Var.a;
        while (i2 <= vd5Var.b) {
            r22Var.b(chatAttachAlertPhotoLayout.g1, nm.M(2.0f), i2, chatAttachAlertPhotoLayout.t0(i2));
            int i3 = r22Var.c;
            int i4 = r22Var.b;
            int i5 = r22Var.d;
            int i6 = r22Var.a;
            int i7 = i2;
            vd5Var.p(i7, i3, i3, i4, i5, mq1.i(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.y0(i2, i3, chatAttachAlertPhotoLayout.h1));
            i2 = i7 + 1;
        }
    }

    @Override
    public final void r(Object obj) {
        s23 s23Var = (s23) obj;
        s23Var.getClass();
        lc1 lc1Var = (lc1) this.b;
        if (lc1Var.r() instanceof gv7) {
            lc1Var.resumeWith(new im9(s23Var));
        }
    }

    @Override
    public final float s0() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return topScrollOffset + chatAttachAlertPhotoLayout.d1.c.m;
    }

    @Override
    public final void t() {
        ((FfmpegAudioRenderer) this.b).k0 = true;
    }

    @Override
    public final boolean t0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final String v(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override
    public final void w0(int i, int i2, CharSequence charSequence, boolean z) {
        zc1 zc1Var = ((ed1) this.b).f;
        if (zc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(zc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                nz3.l(spannableStringBuilder, zc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            zc1Var.setText(spannableStringBuilder);
            zc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void x0() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    @Override
    public final int y0() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    private final void S0() {
    }

    private final void T0() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void y() {
    }

    private final void P0(float f2) {
    }

    private final void R0(float f2) {
    }

    @Override
    public final void H0(String str) {
    }

    @Override
    public final void N(boolean z) {
    }

    @Override
    public final void N0(to7 to7Var) {
    }

    @Override
    public final void Q(int i) {
    }

    @Override
    public final void Q0(boolean z) {
    }

    @Override
    public final void Y(boolean z) {
    }

    @Override
    public final void i0(int i) {
    }

    @Override
    public final void k0(boolean z) {
    }

    @Override
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void p0(boolean z) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void u0(int i) {
    }

    @Override
    public final void v0(boolean z) {
    }

    @Override
    public final void z(boolean z) {
    }

    @Override
    public final void z0(boolean z) {
    }

    public yu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yu9(ai4 ai4Var) {
        this.a = (byte) 14;
        this.b = new File((File) ai4Var.c, "com.crashlytics.settings.json");
    }

    public yu9(byte b, boolean z) {
        this.a = b;
    }

    public yu9(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new AtomicInteger(0);
                return;
            default:
                this.b = new v37[vk.values().length];
                return;
        }
    }

    @Override
    public final void f0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void k(l4c l4cVar, String str, TLObject tLObject) {
    }

    @Override
    public final void m0(int i, int i2, boolean z) {
    }

    @Override
    public final void r0(frb frbVar, boolean z, int i) {
    }

    @Override
    public final void u(qzc qzcVar, String str, ArrayList arrayList) {
    }

    @Override
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    @Override
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
