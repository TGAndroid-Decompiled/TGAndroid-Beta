package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class xl5 extends vjc {
    public boolean e;

    @Override
    public final void a0(ArrayList arrayList, tjc tjcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        eva evaVar = (eva) usd.h.a();
        dva dvaVar = (dva) usd.i.a();
        arrayList.add(iic.v(ii6.M0(2131749061, null)));
        iic y = iic.y(11, ii6.M0(2131749060, null));
        boolean z4 = false;
        if (evaVar == eva.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        iic y2 = iic.y(10, ii6.M0(2131749059, null));
        if (evaVar == eva.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(iic.E(ii6.M0(2131749058, null)));
        arrayList.add(iic.v(ii6.M0(2131749054, null)));
        iic y3 = iic.y(20, ii6.M0(2131749053, null));
        if (dvaVar == dva.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        iic y4 = iic.y(21, ii6.M0(2131749052, null));
        if (dvaVar == dva.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(iic.E(null));
        arrayList.add(iic.v(ii6.M0(2131749057, null)));
        iic i = iic.i(30, ii6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(iic.E(ii6.M0(2131749055, null)));
    }

    @Override
    public final CharSequence b0() {
        return ii6.M0(2131749051, null);
    }

    @Override
    public final void c0(iic iicVar, View view) {
        eva evaVar;
        dva dvaVar;
        int i = iicVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    dvaVar = dva.b;
                } else {
                    dvaVar = dva.a;
                }
                usd.i.b(dvaVar);
                e0();
            }
        } else {
            if (i == 10) {
                evaVar = eva.a;
            } else {
                evaVar = eva.b;
            }
            usd.h.b(evaVar);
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
    public final boolean d0(iic iicVar, View view) {
        return false;
    }

    public final void e0() {
        cva cvaVar = this.simpleActionBar;
        fva fvaVar = cvaVar.n;
        if (fvaVar != null) {
            cvaVar.removeView(fvaVar);
            cvaVar.n = null;
            cvaVar.r();
            cvaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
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
