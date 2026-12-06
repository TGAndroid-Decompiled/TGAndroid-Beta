package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.RectF;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z00 implements d77 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public Object n;
    public Object r;
    public Object s;
    public Object w;

    public z00(Context context, m0 m0Var, t00 t00Var, AudioDeviceInfo audioDeviceInfo) {
        Uri uriFor;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = m0Var;
        this.w = t00Var;
        this.s = audioDeviceInfo;
        Handler handler = new Handler(dkc.z(), null);
        this.d = handler;
        this.e = new x00(this);
        this.f = new ok(this, (byte) 2);
        ig9 ig9Var = w00.e;
        String str = Build.MANUFACTURER;
        if (!str.equals("Amazon") && !str.equals("Xiaomi")) {
            uriFor = null;
        } else {
            uriFor = Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        this.h = uriFor != null ? new y00(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(jta jtaVar, t7 t7Var) {
        boolean z;
        if (jtaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        ((xs1) this.b).setCenterMenuVisible(z);
        ((dt1) this.c).u(this.a);
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        ((dt1) this.c).A(rectF);
        return true;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final boolean e(t7 t7Var) {
        return false;
    }

    public final void f(int i, String str, boolean z, Runnable runnable) {
        int i2;
        int i3;
        int i4;
        c8 c8Var = new c8(0, (nvb) this.r, ((xs1) this.b).getContext(), false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        c8Var.setMinimumWidth(ul.M(232.0f));
        c8Var.k(str, i, null);
        if (z) {
            i3 = svb.p7;
            i2 = i3;
        } else {
            i2 = svb.E8;
            i3 = svb.F8;
        }
        c8Var.c(i2, i3);
        if (z) {
            i4 = svb.p7;
        } else {
            i4 = svb.E8;
        }
        c8Var.i(0.12f, i4);
        c8Var.setOnClickListener(new xc1(this, runnable, (byte) 2));
        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.s).a(c8Var, n0f.o(-1, 48));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        return ((rr1) this.n).a2();
    }

    @Override
    public final dm0 getButtonsGlassColorProvider() {
        return (rr1) this.n;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final dm0 getMenuGlassColorProvider() {
        return (dm0) this.h;
    }

    @Override
    public final View getMenuHostView() {
        return ((dt1) this.c).a.U;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final nvb getMenuResourcesProvider() {
        return (nvb) this.r;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return ((xs1) this.b).getContainer();
    }

    @Override
    public final jta getOpenMenuOverlay() {
        if (this.a) {
            return (jta) this.d;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final lm0 k(jta jtaVar) {
        lm0 c = ((nm0) this.e).c(jtaVar, null, false);
        c.q((dm0) this.h);
        er8.r(c, ul.M(22.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final List m() {
        awa awaVar;
        if (Build.VERSION.SDK_INT >= 32 && (awaVar = (awa) this.n) != null) {
            return awaVar.b();
        }
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    public final void n(w00 w00Var) {
        if (this.a && !w00Var.equals((w00) this.r)) {
            this.r = w00Var;
            p50 p50Var = (p50) ((m0) this.c).b;
            p50Var.f();
            w00 w00Var2 = p50Var.g;
            if (w00Var2 != null && !w00Var.equals(w00Var2)) {
                p50Var.g = w00Var;
                sc6 sc6Var = p50Var.e;
                if (sc6Var != null) {
                    sc6Var.e(-1, new b10((byte) 6));
                }
            }
        }
    }

    public final void o() {
        List m = m();
        Context context = (Context) this.b;
        ig9 ig9Var = w00.e;
        n(w00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), (t00) this.w, (AudioDeviceInfo) this.s, m));
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        o35 o35Var = (o35) this.f;
        if (o35Var != null) {
            o35Var.j(f);
        }
    }

    public z00(xs1 xs1Var, dt1 dt1Var, jta jtaVar, nm0 nm0Var, o35 o35Var, dm0 dm0Var, rr1 rr1Var, nvb nvbVar) {
        this.b = xs1Var;
        this.c = dt1Var;
        this.d = jtaVar;
        this.e = nm0Var;
        this.f = o35Var;
        this.h = dm0Var;
        this.n = rr1Var;
        this.r = nvbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(xs1Var.getContext(), nvbVar);
    }
}
