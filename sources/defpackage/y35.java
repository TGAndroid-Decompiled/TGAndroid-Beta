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
    public e12 p;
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
    public final lg9 n = new lg9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final i45 D = new i45();
    public final i45 E = new i45();
    public final i45 F = new i45();
    public final ArrayList G = new ArrayList();

    public static p45 f() {
        boolean e = ae6.e(256);
        boolean e2 = ae6.e(262144);
        p45 p45Var = H;
        if (p45Var != null && p45Var.a == e && p45Var.b == e2) {
            return p45Var;
        }
        p45 p45Var2 = new p45(e, e2);
        H = p45Var2;
        I++;
        return p45Var2;
    }

    public final void a(ct3 ct3Var) {
        this.o.add(ct3Var);
    }

    public final void b(ye9 ye9Var) {
        if (ye9Var == null) {
            return;
        }
        this.n.add(ye9Var);
        ye9Var.E2.b.add(new qv3(this, (byte) 1));
        r35 r35Var = new r35(this);
        ArrayList arrayList = ye9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ye9Var.Q = arrayList;
        }
        arrayList.add(r35Var);
        ye9Var.j(new pq2(this, (byte) 16));
    }

    public final void c(crc crcVar) {
        if (crcVar != null) {
            o35 o35Var = new o35(this);
            ArrayList arrayList = crcVar.S;
            if (!arrayList.contains(o35Var)) {
                arrayList.add(o35Var);
            }
        }
    }

    public final s45 d(v35 v35Var) {
        s45 s45Var = new s45();
        this.G.add(new w35(s45Var, v35Var));
        s45Var.a(v35Var.f());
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
        bqc a;
        dqc dqcVar;
        View view2 = this.m;
        if (view2 != view) {
            p35 p35Var = this.b;
            if (view2 != null && (dqcVar = (dqc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = dqcVar.a;
                if (arrayList.remove(p35Var)) {
                    bqc bqcVar = dqcVar.b;
                    if (bqcVar != null) {
                        ((lg9) bqcVar.a.b).remove(p35Var);
                    }
                    if (arrayList.isEmpty()) {
                        dqcVar.b = null;
                        view2.removeOnAttachStateChangeListener(dqcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ih6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                dqc dqcVar2 = (dqc) view.getTag(2131296699);
                if (dqcVar2 == null) {
                    dqcVar2 = new dqc();
                    view.setTag(2131296699, dqcVar2);
                    view.addOnAttachStateChangeListener(dqcVar2.c);
                }
                ArrayList arrayList2 = dqcVar2.a;
                if (!arrayList2.contains(p35Var)) {
                    arrayList2.add(p35Var);
                    if (view.isAttachedToWindow() && (a = ubf.a(view, dqcVar2)) != null) {
                        ((lg9) a.a.b).add(p35Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
