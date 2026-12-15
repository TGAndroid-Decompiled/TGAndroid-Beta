package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class wl5 extends tjc {
    public boolean e;

    @Override
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        dva dvaVar = (dva) ssd.h.a();
        cva cvaVar = (cva) ssd.i.a();
        arrayList.add(gic.v(hi6.M0(2131749061, null)));
        gic y = gic.y(11, hi6.M0(2131749060, null));
        boolean z4 = false;
        if (dvaVar == dva.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        gic y2 = gic.y(10, hi6.M0(2131749059, null));
        if (dvaVar == dva.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(gic.E(hi6.M0(2131749058, null)));
        arrayList.add(gic.v(hi6.M0(2131749054, null)));
        gic y3 = gic.y(20, hi6.M0(2131749053, null));
        if (cvaVar == cva.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        gic y4 = gic.y(21, hi6.M0(2131749052, null));
        if (cvaVar == cva.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(gic.E(null));
        arrayList.add(gic.v(hi6.M0(2131749057, null)));
        gic i = gic.i(30, hi6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(gic.E(hi6.M0(2131749055, null)));
    }

    @Override
    public final CharSequence b0() {
        return hi6.M0(2131749051, null);
    }

    @Override
    public final void c0(gic gicVar, View view) {
        dva dvaVar;
        cva cvaVar;
        int i = gicVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    cvaVar = cva.b;
                } else {
                    cvaVar = cva.a;
                }
                ssd.i.b(cvaVar);
                e0();
            }
        } else {
            if (i == 10) {
                dvaVar = dva.a;
            } else {
                dvaVar = dva.b;
            }
            ssd.h.b(dvaVar);
            e0();
        }
        this.a.h3.O(true);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        e0();
        return this.fragmentView;
    }

    @Override
    public final boolean d0(gic gicVar, View view) {
        return false;
    }

    public final void e0() {
        bva bvaVar = this.simpleActionBar;
        eva evaVar = bvaVar.n;
        if (evaVar != null) {
            bvaVar.removeView(evaVar);
            bvaVar.n = null;
            bvaVar.r();
            bvaVar.requestLayout();
        }
        this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
