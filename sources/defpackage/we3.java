package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class we3 implements ct6 {
    public static we3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public we3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new epb(this);
    }

    public static we3 b() {
        we3 we3Var = h;
        if (we3Var == null) {
            we3 we3Var2 = new we3();
            h = we3Var2;
            return we3Var2;
        }
        return we3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final xm8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            xm8 xm8Var = (xm8) arrayList.get(i);
            if (xm8Var.g()) {
                return xm8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(zn8 zn8Var) {
        ct6 ct6Var = (ct6) this.f;
        if (ct6Var != null) {
            ct6Var.c(zn8Var);
            zn8Var = ((ct6) this.f).j();
        }
        ((rg2) this.c).c(zn8Var);
    }

    public final void d() {
        ((epb) this.e).j();
    }

    public final void f(ui0 ui0Var) {
        ct6 ct6Var;
        ct6 h2 = ui0Var.h();
        if (h2 != null && h2 != (ct6Var = (ct6) this.f)) {
            if (ct6Var == null) {
                this.f = h2;
                this.e = ui0Var;
                h2.c((zn8) ((rg2) this.c).e);
                return;
            }
            throw new n94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(xm8 xm8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(xm8Var);
        epb epbVar = (epb) this.e;
        if (xm8Var == epbVar.e) {
            epbVar.e = null;
        }
        if (xm8Var == epbVar.f) {
            ym8 ym8Var = epbVar.g;
            View view = epbVar.h;
            epbVar.f = null;
            epbVar.g = null;
            epbVar.h = null;
            hpb hpbVar = epbVar.c;
            if (hpbVar != null) {
                hpbVar.a(null, null);
            }
            if (ym8Var != null) {
                SurfaceTexture surfaceTexture = ym8Var.a;
                ym8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                xm8Var.a.D(view);
            }
            LaunchActivity launchActivity = epbVar.b;
            if (launchActivity != null && epbVar.i && nm.J1(launchActivity)) {
                epbVar.b.moveTaskToBack(false);
            }
            epbVar.i = false;
            z86 z86Var = epbVar.d;
            if (z86Var != null) {
                z86Var.b(false);
            }
        }
        d();
    }

    public final xm8 h(um8 um8Var) {
        xm8 xm8Var = new xm8(this, um8Var);
        ((ArrayList) this.c).add(xm8Var);
        e("register " + um8Var);
        d();
        return xm8Var;
    }

    @Override
    public final zn8 j() {
        ct6 ct6Var = (ct6) this.f;
        if (ct6Var != null) {
            return ct6Var.j();
        }
        return (zn8) ((rg2) this.c).e;
    }

    @Override
    public final long o() {
        if (this.a) {
            return ((rg2) this.c).o();
        }
        ct6 ct6Var = (ct6) this.f;
        ct6Var.getClass();
        return ct6Var.o();
    }

    @Override
    public final boolean s() {
        if (this.a) {
            return false;
        }
        ct6 ct6Var = (ct6) this.f;
        ct6Var.getClass();
        return ct6Var.s();
    }

    public we3(oa4 oa4Var, apb apbVar) {
        this.d = oa4Var;
        ?? obj = new Object();
        obj.d = apbVar;
        obj.e = zn8.d;
        this.c = obj;
        this.a = true;
    }
}
