package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class zh3 implements i07 {
    public static zh3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public zh3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new j1c(this);
    }

    public static zh3 c() {
        zh3 zh3Var = h;
        if (zh3Var == null) {
            zh3 zh3Var2 = new zh3();
            h = zh3Var2;
            return zh3Var2;
        }
        return zh3Var;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final lv8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            lv8 lv8Var = (lv8) arrayList.get(i);
            if (lv8Var.g()) {
                return lv8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(ow8 ow8Var) {
        i07 i07Var = (i07) this.f;
        if (i07Var != null) {
            i07Var.b(ow8Var);
            ow8Var = ((i07) this.f).j();
        }
        ((nj2) this.c).b(ow8Var);
    }

    public final void d() {
        ((j1c) this.e).j();
    }

    public final void f(qj0 qj0Var) {
        i07 i07Var;
        i07 h2 = qj0Var.h();
        if (h2 != null && h2 != (i07Var = (i07) this.f)) {
            if (i07Var == null) {
                this.f = h2;
                this.e = qj0Var;
                h2.b((ow8) ((nj2) this.c).e);
                return;
            }
            throw new jd4(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void g(lv8 lv8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(lv8Var);
        j1c j1cVar = (j1c) this.e;
        if (lv8Var == j1cVar.e) {
            j1cVar.e = null;
        }
        if (lv8Var == j1cVar.f) {
            mv8 mv8Var = j1cVar.g;
            View view = j1cVar.h;
            j1cVar.f = null;
            j1cVar.g = null;
            j1cVar.h = null;
            m1c m1cVar = j1cVar.c;
            if (m1cVar != null) {
                m1cVar.a(null, null);
            }
            if (mv8Var != null) {
                SurfaceTexture surfaceTexture = mv8Var.a;
                mv8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                lv8Var.a.I(view);
            }
            LaunchActivity launchActivity = j1cVar.b;
            if (launchActivity != null && j1cVar.i && cn.J1(launchActivity)) {
                j1cVar.b.moveTaskToBack(false);
            }
            j1cVar.i = false;
            jf6 jf6Var = j1cVar.d;
            if (jf6Var != null) {
                jf6Var.b(false);
            }
        }
        d();
    }

    public final lv8 h(iv8 iv8Var) {
        lv8 lv8Var = new lv8(this, iv8Var);
        ((ArrayList) this.c).add(lv8Var);
        e("register " + iv8Var);
        d();
        return lv8Var;
    }

    @Override
    public final ow8 j() {
        i07 i07Var = (i07) this.f;
        if (i07Var != null) {
            return i07Var.j();
        }
        return (ow8) ((nj2) this.c).e;
    }

    @Override
    public final long p() {
        if (this.a) {
            return ((nj2) this.c).p();
        }
        i07 i07Var = (i07) this.f;
        i07Var.getClass();
        return i07Var.p();
    }

    @Override
    public final boolean s() {
        if (this.a) {
            return false;
        }
        i07 i07Var = (i07) this.f;
        i07Var.getClass();
        return i07Var.s();
    }

    public zh3(ke4 ke4Var, f1c f1cVar) {
        this.d = ke4Var;
        ?? obj = new Object();
        obj.d = f1cVar;
        obj.e = ow8.d;
        this.c = obj;
        this.a = true;
    }
}
