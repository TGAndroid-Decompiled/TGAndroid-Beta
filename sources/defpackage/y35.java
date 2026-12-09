package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class y35 {
    public static p45 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public u35 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public h12 p;
    public hr q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final p35 b = new p35(this);
    public final ArrayList c = new ArrayList();
    public final k45 d = new k45(j45.c, new j45(true, 48.0f));
    public final RectF e = new RectF();
    public final ug9 n = new ug9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final i45 D = new i45();
    public final i45 E = new i45();
    public final i45 F = new i45();
    public final ArrayList G = new ArrayList();

    public static p45 f() {
        boolean e = be6.e(256);
        boolean e2 = be6.e(262144);
        p45 p45Var = H;
        if (p45Var != null && p45Var.a == e && p45Var.b == e2) {
            return p45Var;
        }
        p45 p45Var2 = new p45(e, e2);
        H = p45Var2;
        I++;
        return p45Var2;
    }

    public final void a(et3 et3Var) {
        this.o.add(et3Var);
    }

    public final void b(hf9 hf9Var) {
        if (hf9Var == null) {
            return;
        }
        this.n.add(hf9Var);
        hf9Var.E2.b.add(new sv3(this, (byte) 1));
        r35 r35Var = new r35(this);
        ArrayList arrayList = hf9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            hf9Var.Q = arrayList;
        }
        arrayList.add(r35Var);
        hf9Var.j(new qq2(this, (byte) 16));
    }

    public final void c(mrc mrcVar) {
        if (mrcVar != null) {
            o35 o35Var = new o35(this);
            ArrayList arrayList = mrcVar.S;
            if (!arrayList.contains(o35Var)) {
                arrayList.add(o35Var);
            }
        }
    }

    public final s45 d(v35 v35Var) {
        s45 s45Var = new s45();
        this.G.add(new w35(s45Var, v35Var));
        s45Var.a(v35Var.g());
        return s45Var;
    }

    public final i45 e() {
        i45 i45Var = this.F;
        i45 i45Var2 = this.E;
        if (i45Var == i45Var2) {
            i45Var.getClass();
            return i45Var;
        }
        i45Var.b = 0;
        int i = i45Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) i45Var2.a.get(i2);
            i45Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return i45Var;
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
        lqc a;
        nqc nqcVar;
        View view2 = this.m;
        if (view2 != view) {
            p35 p35Var = this.b;
            if (view2 != null && (nqcVar = (nqc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = nqcVar.a;
                if (arrayList.remove(p35Var)) {
                    lqc lqcVar = nqcVar.b;
                    if (lqcVar != null) {
                        ((ug9) lqcVar.a.b).remove(p35Var);
                    }
                    if (arrayList.isEmpty()) {
                        nqcVar.b = null;
                        view2.removeOnAttachStateChangeListener(nqcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    jh6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                nqc nqcVar2 = (nqc) view.getTag(2131296699);
                if (nqcVar2 == null) {
                    nqcVar2 = new nqc();
                    view.setTag(2131296699, nqcVar2);
                    view.addOnAttachStateChangeListener(nqcVar2.c);
                }
                ArrayList arrayList2 = nqcVar2.a;
                if (!arrayList2.contains(p35Var)) {
                    arrayList2.add(p35Var);
                    if (view.isAttachedToWindow() && (a = ccf.a(view, nqcVar2)) != null) {
                        ((ug9) a.a.b).add(p35Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
