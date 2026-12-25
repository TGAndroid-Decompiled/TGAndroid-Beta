package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class xh3 implements tz6 {
    public static xh3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public xh3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new c0c(this);
    }

    public static xh3 c() {
        xh3 xh3Var = h;
        if (xh3Var == null) {
            xh3 xh3Var2 = new xh3();
            h = xh3Var2;
            return xh3Var2;
        }
        return xh3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final lu8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            lu8 lu8Var = (lu8) arrayList.get(i);
            if (lu8Var.g()) {
                return lu8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(ov8 ov8Var) {
        tz6 tz6Var = (tz6) this.f;
        if (tz6Var != null) {
            tz6Var.b(ov8Var);
            ov8Var = ((tz6) this.f).j();
        }
        ((lj2) this.c).b(ov8Var);
    }

    public final void d() {
        ((c0c) this.e).j();
    }

    public final void f(qj0 qj0Var) {
        tz6 tz6Var;
        tz6 h2 = qj0Var.h();
        if (h2 != null && h2 != (tz6Var = (tz6) this.f)) {
            if (tz6Var == null) {
                this.f = h2;
                this.e = qj0Var;
                h2.b((ov8) ((lj2) this.c).e);
                return;
            }
            throw new hd4(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(lu8 lu8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(lu8Var);
        c0c c0cVar = (c0c) this.e;
        if (lu8Var == c0cVar.e) {
            c0cVar.e = null;
        }
        if (lu8Var == c0cVar.f) {
            mu8 mu8Var = c0cVar.g;
            View view = c0cVar.h;
            c0cVar.f = null;
            c0cVar.g = null;
            c0cVar.h = null;
            f0c f0cVar = c0cVar.c;
            if (f0cVar != null) {
                f0cVar.a(null, null);
            }
            if (mu8Var != null) {
                SurfaceTexture surfaceTexture = mu8Var.a;
                mu8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                lu8Var.a.I(view);
            }
            LaunchActivity launchActivity = c0cVar.b;
            if (launchActivity != null && c0cVar.i && cn.J1(launchActivity)) {
                c0cVar.b.moveTaskToBack(false);
            }
            c0cVar.i = false;
            gf6 gf6Var = c0cVar.d;
            if (gf6Var != null) {
                gf6Var.b(false);
            }
        }
        d();
    }

    public final lu8 h(iu8 iu8Var) {
        lu8 lu8Var = new lu8(this, iu8Var);
        ((ArrayList) this.c).add(lu8Var);
        e("register " + iu8Var);
        d();
        return lu8Var;
    }

    @Override
    public final ov8 j() {
        tz6 tz6Var = (tz6) this.f;
        if (tz6Var != null) {
            return tz6Var.j();
        }
        return (ov8) ((lj2) this.c).e;
    }

    @Override
    public final long p() {
        if (this.a) {
            return ((lj2) this.c).p();
        }
        tz6 tz6Var = (tz6) this.f;
        tz6Var.getClass();
        return tz6Var.p();
    }

    @Override
    public final boolean s() {
        if (this.a) {
            return false;
        }
        tz6 tz6Var = (tz6) this.f;
        tz6Var.getClass();
        return tz6Var.s();
    }

    public xh3(ie4 ie4Var, yzb yzbVar) {
        this.d = ie4Var;
        ?? obj = new Object();
        obj.d = yzbVar;
        obj.e = ov8.d;
        this.c = obj;
        this.a = true;
    }
}
