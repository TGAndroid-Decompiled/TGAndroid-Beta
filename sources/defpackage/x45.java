package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class x45 {
    public static o55 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public t45 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public x02 p;
    public ir q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final p45 b = new p45(this);
    public final ArrayList c = new ArrayList();
    public final j55 d = new j55(i55.c, new i55(true, 48.0f));
    public final RectF e = new RectF();
    public final oj9 n = new oj9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final h55 D = new h55();
    public final h55 E = new h55();
    public final h55 F = new h55();
    public final ArrayList G = new ArrayList();

    public static o55 f() {
        boolean e = nf6.e(256);
        boolean e2 = nf6.e(262144);
        o55 o55Var = H;
        if (o55Var != null && o55Var.a == e && o55Var.b == e2) {
            return o55Var;
        }
        o55 o55Var2 = new o55(e, e2);
        H = o55Var2;
        I++;
        return o55Var2;
    }

    public final void a(wt3 wt3Var) {
        this.o.add(wt3Var);
    }

    public final void b(bi9 bi9Var) {
        if (bi9Var == null) {
            return;
        }
        this.n.add(bi9Var);
        bi9Var.E2.b.add(new iw3(this, (byte) 1));
        bi9Var.j(new y62(this, (byte) 1));
        bi9Var.l(new zq2(this, (byte) 16));
    }

    public final void c(owc owcVar) {
        if (owcVar != null) {
            o45 o45Var = new o45(this);
            ArrayList arrayList = owcVar.S;
            if (!arrayList.contains(o45Var)) {
                arrayList.add(o45Var);
            }
        }
    }

    public final u55 d(u45 u45Var) {
        u55 u55Var = new u55();
        this.G.add(new v45(u55Var, u45Var));
        u55Var.a(u45Var.i());
        return u55Var;
    }

    public final h55 e() {
        h55 h55Var = this.F;
        h55 h55Var2 = this.E;
        if (h55Var == h55Var2) {
            h55Var.getClass();
            return h55Var;
        }
        h55Var.b = 0;
        int i = h55Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) h55Var2.a.get(i2);
            h55Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return h55Var;
    }

    public final void g() {
        this.i++;
    }

    public final void h(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.g++;
        this.k += i;
        this.l += i2;
    }

    public final void i(View view) {
        nvc a;
        pvc pvcVar;
        View view2 = this.m;
        if (view2 != view) {
            p45 p45Var = this.b;
            if (view2 != null && (pvcVar = (pvc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = pvcVar.a;
                if (arrayList.remove(p45Var)) {
                    nvc nvcVar = pvcVar.b;
                    if (nvcVar != null) {
                        ((oj9) nvcVar.a.b).remove(p45Var);
                    }
                    if (arrayList.isEmpty()) {
                        pvcVar.b = null;
                        view2.removeOnAttachStateChangeListener(pvcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    vi6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                pvc pvcVar2 = (pvc) view.getTag(2131296699);
                if (pvcVar2 == null) {
                    pvcVar2 = new pvc();
                    view.setTag(2131296699, pvcVar2);
                    view.addOnAttachStateChangeListener(pvcVar2.c);
                }
                ArrayList arrayList2 = pvcVar2.a;
                if (!arrayList2.contains(p45Var)) {
                    arrayList2.add(p45Var);
                    if (view.isAttachedToWindow() && (a = hhf.a(view, pvcVar2)) != null) {
                        ((oj9) a.a.b).add(p45Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
