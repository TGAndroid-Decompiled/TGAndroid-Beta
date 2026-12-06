package defpackage;

import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class ym0 implements View.OnAttachStateChangeListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ym0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                wm0 wm0Var = (wm0) obj;
                if (wm0Var != null) {
                    wm0Var.d.add((an0) obj2);
                    return;
                }
                return;
            case 1:
                hsb hsbVar = (hsb) obj2;
                hsbVar.k = um.update(hsbVar.l, (View) obj, hsbVar.k, hsbVar.b);
                return;
            default:
                axc axcVar = (axc) obj2;
                zwc zwcVar = axcVar.m;
                if (zwcVar != null) {
                    zwcVar.setPaused(!axcVar.n);
                }
                axcVar.a.isAttachedToWindow();
                int i = axcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        yt7.f(i).n(axcVar.x0, 70);
                    }
                    axcVar.v0 = -1;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                an0 an0Var = (an0) obj2;
                wm0 wm0Var = (wm0) obj;
                if (wm0Var != null) {
                    ArrayList arrayList = wm0Var.d;
                    arrayList.remove(an0Var);
                    if (wm0Var.e.isEmpty() && arrayList.isEmpty()) {
                        wm0Var.n.a();
                    }
                }
                an0Var.n = null;
                Paint paint = an0Var.h;
                an0Var.o = null;
                paint.setShader(null);
                return;
            case 1:
                um.release((View) obj, ((hsb) obj2).k);
                return;
            default:
                axc axcVar = (axc) obj2;
                km1 km1Var = axcVar.a;
                axcVar.f();
                axcVar.M = false;
                axcVar.N = 0L;
                axcVar.k();
                jxa jxaVar = axcVar.Z;
                if (jxaVar != null) {
                    jxaVar.d();
                    axcVar.Z = null;
                }
                axcVar.a0 = 1.0f;
                km1Var.invalidate();
                if (km1Var.getParent() instanceof View) {
                    ((View) km1Var.getParent()).invalidate();
                }
                axcVar.l();
                lzc lzcVar = axcVar.k;
                WeakHashMap weakHashMap = lzcVar.e;
                weakHashMap.remove((km1) obj);
                if (weakHashMap.isEmpty()) {
                    lzcVar.a();
                }
                km1Var.isAttachedToWindow();
                int i = axcVar.v0;
                if (-1 != i) {
                    if (i >= 0) {
                        yt7.f(i).n(axcVar.x0, 70);
                    }
                    axcVar.v0 = -1;
                }
                zwc zwcVar = axcVar.m;
                if (zwcVar != null) {
                    zwcVar.setPaused(true);
                }
                axcVar.l.stop();
                axcVar.H = false;
                return;
        }
    }
}
