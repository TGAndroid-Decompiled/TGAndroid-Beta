package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ys9 extends FrameLayout implements hrd {
    public int a;
    public tic b;
    public p7c c;
    public o7c d;
    public final FrameLayout e;
    public final cee f;
    public final dr0 h;
    public hh1 n;
    public FrameLayout r;
    public z71 s;
    public final zs9 w;

    public ys9(zs9 zs9Var, Context context) {
        super(context);
        this.w = zs9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, an.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, tzg.e(-1, -1, 119));
        int i = zs9.u1;
        dr0 dr0Var = new dr0(context, zs9Var.K0);
        TextView textView = (TextView) dr0Var.b;
        this.h = dr0Var;
        dr0Var.e = new xs9(this, (byte) 0);
        if (zs9Var.n1) {
            textView.setText(qo6.M0(2131745796, null));
        } else if (zs9Var.o1) {
            textView.setText(qo6.M0(2131745757, null));
        } else {
            textView.setText(qo6.M0(2131745805, null));
        }
        ((yf0) dr0Var.d).a(ord.u0(ord.A6, zs9Var.K0));
        qsd.h(ord.b5, zs9Var.K0, dr0Var);
        addView(dr0Var, tzg.e(-1, -2, 55));
        cee ceeVar = new cee(context, zs9Var.a, 0, true, new hz8(this, (byte) 9), new ui9(this, (byte) 5), null, zs9Var.K0);
        this.f = ceeVar;
        ceeVar.setClipToPadding(false);
        ceeVar.i3.j1(true);
        ceeVar.setOnScrollListener(new bk7(this, (byte) 14));
        frameLayout.addView(ceeVar, tzg.c(-1.0f, -1));
    }

    public final void a(int i) {
        boolean z;
        this.a = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h.a(z);
        cee ceeVar = this.f;
        if (ceeVar != null) {
            ceeVar.j3.O(true);
        }
    }

    public final void b(o7c o7cVar) {
        this.b = null;
        this.c = null;
        this.d = o7cVar;
        this.f.j3.O(false);
        if (this.n != null) {
            an.i3(new xs9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        yf0 yf0Var;
        try {
            dr0 dr0Var = this.h;
            if (dr0Var != null && (yf0Var = (yf0) dr0Var.d) != null) {
                int i = ord.A6;
                zs9 zs9Var = this.w;
                int i2 = zs9.u1;
                yf0Var.a(ord.u0(i, zs9Var.K0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
