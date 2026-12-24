package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class yr5 extends uuc {
    public boolean e;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        k0();
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        boolean z;
        boolean z2;
        boolean z3;
        x4b x4bVar = (x4b) s5e.h.a();
        w4b w4bVar = (w4b) s5e.i.a();
        arrayList.add(htc.v(xo6.M0(2131748979, null)));
        htc y = htc.y(11, xo6.M0(2131748978, null));
        boolean z4 = false;
        if (x4bVar == x4b.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        htc y2 = htc.y(10, xo6.M0(2131748977, null));
        if (x4bVar == x4b.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(htc.E(xo6.M0(2131748976, null)));
        arrayList.add(htc.v(xo6.M0(2131748972, null)));
        htc y3 = htc.y(20, xo6.M0(2131748971, null));
        if (w4bVar == w4b.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        htc y4 = htc.y(21, xo6.M0(2131748970, null));
        if (w4bVar == w4b.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(htc.E(null));
        arrayList.add(htc.v(xo6.M0(2131748975, null)));
        htc i = htc.i(30, xo6.M0(2131748974, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(htc.E(xo6.M0(2131748973, null)));
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131748969, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        x4b x4bVar;
        w4b w4bVar;
        int i = htcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    w4bVar = w4b.b;
                } else {
                    w4bVar = w4b.a;
                }
                s5e.i.b(w4bVar);
                k0();
            }
        } else {
            if (i == 10) {
                x4bVar = x4b.a;
            } else {
                x4bVar = x4b.b;
            }
            s5e.h.b(x4bVar);
            k0();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final void k0() {
        v4b v4bVar = this.simpleActionBar;
        y4b y4bVar = v4bVar.n;
        if (y4bVar != null) {
            v4bVar.removeView(y4bVar);
            v4bVar.n = null;
            v4bVar.s();
            v4bVar.requestLayout();
        }
        this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
