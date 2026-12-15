package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class zl5 extends xjc {
    public boolean e;

    @Override
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        gva gvaVar = (gva) wsd.h.a();
        fva fvaVar = (fva) wsd.i.a();
        arrayList.add(kic.v(ki6.M0(2131749061, null)));
        kic y = kic.y(11, ki6.M0(2131749060, null));
        boolean z4 = false;
        if (gvaVar == gva.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        kic y2 = kic.y(10, ki6.M0(2131749059, null));
        if (gvaVar == gva.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(kic.E(ki6.M0(2131749058, null)));
        arrayList.add(kic.v(ki6.M0(2131749054, null)));
        kic y3 = kic.y(20, ki6.M0(2131749053, null));
        if (fvaVar == fva.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        kic y4 = kic.y(21, ki6.M0(2131749052, null));
        if (fvaVar == fva.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(kic.E(null));
        arrayList.add(kic.v(ki6.M0(2131749057, null)));
        kic i = kic.i(30, ki6.M0(2131749056, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(kic.E(ki6.M0(2131749055, null)));
    }

    @Override
    public final CharSequence b0() {
        return ki6.M0(2131749051, null);
    }

    @Override
    public final void c0(kic kicVar, View view) {
        gva gvaVar;
        fva fvaVar;
        int i = kicVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    fvaVar = fva.b;
                } else {
                    fvaVar = fva.a;
                }
                wsd.i.b(fvaVar);
                e0();
            }
        } else {
            if (i == 10) {
                gvaVar = gva.a;
            } else {
                gvaVar = gva.b;
            }
            wsd.h.b(gvaVar);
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
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    public final void e0() {
        eva evaVar = this.simpleActionBar;
        hva hvaVar = evaVar.n;
        if (hvaVar != null) {
            evaVar.removeView(hvaVar);
            evaVar.n = null;
            evaVar.r();
            evaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null).a(this.e, false);
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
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
