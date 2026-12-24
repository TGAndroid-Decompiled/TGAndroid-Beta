package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class xe3 implements eu6 {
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
        this.e = new ltb(this);
    }

    public static xe3 c() {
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

    public final zo8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            zo8 zo8Var = (zo8) arrayList.get(i);
            if (zo8Var.g()) {
                return zo8Var;
            }
        }
        return null;
    }

    @Override
    public final void b(bq8 bq8Var) {
        eu6 eu6Var = (eu6) this.f;
        if (eu6Var != null) {
            eu6Var.b(bq8Var);
            bq8Var = ((eu6) this.f).f();
        }
        ((gh2) this.c).b(bq8Var);
    }

    public final void d() {
        ((ltb) this.e).j();
    }

    @Override
    public final bq8 f() {
        eu6 eu6Var = (eu6) this.f;
        if (eu6Var != null) {
            return eu6Var.f();
        }
        return (bq8) ((gh2) this.c).e;
    }

    @Override
    public final long g() {
        if (this.a) {
            return ((gh2) this.c).g();
        }
        eu6 eu6Var = (eu6) this.f;
        eu6Var.getClass();
        return eu6Var.g();
    }

    @Override
    public final boolean h() {
        if (this.a) {
            return false;
        }
        eu6 eu6Var = (eu6) this.f;
        eu6Var.getClass();
        return eu6Var.h();
    }

    public final void i(ei0 ei0Var) {
        eu6 eu6Var;
        eu6 k = ei0Var.k();
        if (k != null && k != (eu6Var = (eu6) this.f)) {
            if (eu6Var == null) {
                this.f = k;
                this.e = ei0Var;
                k.b((bq8) ((gh2) this.c).e);
                return;
            }
            throw new a94(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final void j(zo8 zo8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(zo8Var);
        ltb ltbVar = (ltb) this.e;
        if (zo8Var == ltbVar.e) {
            ltbVar.e = null;
        }
        if (zo8Var == ltbVar.f) {
            ap8 ap8Var = ltbVar.g;
            View view = ltbVar.h;
            ltbVar.f = null;
            ltbVar.g = null;
            ltbVar.h = null;
            otb otbVar = ltbVar.c;
            if (otbVar != null) {
                otbVar.a(null, null);
            }
            if (ap8Var != null) {
                SurfaceTexture surfaceTexture = ap8Var.a;
                ap8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                zo8Var.a.L(view);
            }
            LaunchActivity launchActivity = ltbVar.b;
            if (launchActivity != null && ltbVar.i && bm.J1(launchActivity)) {
                ltbVar.b.moveTaskToBack(false);
            }
            ltbVar.i = false;
            i96 i96Var = ltbVar.d;
            if (i96Var != null) {
                i96Var.b(false);
            }
        }
        d();
    }

    public final zo8 k(wo8 wo8Var) {
        zo8 zo8Var = new zo8(this, wo8Var);
        ((ArrayList) this.c).add(zo8Var);
        e("register " + wo8Var);
        d();
        return zo8Var;
    }

    public xe3(y94 y94Var, itb itbVar) {
        this.d = y94Var;
        ?? obj = new Object();
        obj.d = itbVar;
        obj.e = bq8.d;
        this.c = obj;
        this.a = true;
    }
}
