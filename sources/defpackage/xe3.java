package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class xe3 implements ju6 {
    public static xe3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public xe3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new lrb(this);
    }

    public static xe3 b() {
        xe3 xe3Var = h;
        if (xe3Var == null) {
            xe3 xe3Var2 = new xe3();
            h = xe3Var2;
            return xe3Var2;
        }
        return xe3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final po8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            po8 po8Var = (po8) arrayList.get(i);
            if (po8Var.g()) {
                return po8Var;
            }
        }
        return null;
    }

    @Override
    public final void c(rp8 rp8Var) {
        ju6 ju6Var = (ju6) this.f;
        if (ju6Var != null) {
            ju6Var.c(rp8Var);
            rp8Var = ((ju6) this.f).j();
        }
        ((sg2) this.c).c(rp8Var);
    }

    public final void d() {
        ((lrb) this.e).j();
    }

    public final void f(ui0 ui0Var) {
        ju6 ju6Var;
        ju6 h2 = ui0Var.h();
        if (h2 != null && h2 != (ju6Var = (ju6) this.f)) {
            if (ju6Var == null) {
                this.f = h2;
                this.e = ui0Var;
                h2.c((rp8) ((sg2) this.c).e);
                return;
            }
            throw new o94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(po8 po8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(po8Var);
        lrb lrbVar = (lrb) this.e;
        if (po8Var == lrbVar.e) {
            lrbVar.e = null;
        }
        if (po8Var == lrbVar.f) {
            qo8 qo8Var = lrbVar.g;
            View view = lrbVar.h;
            lrbVar.f = null;
            lrbVar.g = null;
            lrbVar.h = null;
            orb orbVar = lrbVar.c;
            if (orbVar != null) {
                orbVar.a(null, null);
            }
            if (qo8Var != null) {
                SurfaceTexture surfaceTexture = qo8Var.a;
                qo8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                po8Var.a.D(view);
            }
            LaunchActivity launchActivity = lrbVar.b;
            if (launchActivity != null && lrbVar.i && nm.J1(launchActivity)) {
                lrbVar.b.moveTaskToBack(false);
            }
            lrbVar.i = false;
            d96 d96Var = lrbVar.d;
            if (d96Var != null) {
                d96Var.b(false);
            }
        }
        d();
    }

    public final po8 h(mo8 mo8Var) {
        po8 po8Var = new po8(this, mo8Var);
        ((ArrayList) this.c).add(po8Var);
        e("register " + mo8Var);
        d();
        return po8Var;
    }

    @Override
    public final rp8 j() {
        ju6 ju6Var = (ju6) this.f;
        if (ju6Var != null) {
            return ju6Var.j();
        }
        return (rp8) ((sg2) this.c).e;
    }

    @Override
    public final long o() {
        if (this.a) {
            return ((sg2) this.c).o();
        }
        ju6 ju6Var = (ju6) this.f;
        ju6Var.getClass();
        return ju6Var.o();
    }

    @Override
    public final boolean s() {
        if (this.a) {
            return false;
        }
        ju6 ju6Var = (ju6) this.f;
        ju6Var.getClass();
        return ju6Var.s();
    }

    public xe3(pa4 pa4Var, irb irbVar) {
        this.d = pa4Var;
        ?? obj = new Object();
        obj.d = irbVar;
        obj.e = rp8.d;
        this.c = obj;
        this.a = true;
    }
}
