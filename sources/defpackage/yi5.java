package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class yi5 extends mgf {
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
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        boolean z2;
        boolean z3;
        roa roaVar = (roa) vqg.h.a();
        qoa qoaVar = (qoa) vqg.i.a();
        arrayList.add(aff.v(rf6.M0(2131748982, null)));
        aff y = aff.y(11, rf6.M0(2131748981, null));
        boolean z4 = false;
        if (roaVar == roa.b) {
            z = true;
        } else {
            z = false;
        }
        y.N(z);
        arrayList.add(y);
        aff y2 = aff.y(10, rf6.M0(2131748980, null));
        if (roaVar == roa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.N(z2);
        arrayList.add(y2);
        arrayList.add(aff.E(rf6.M0(2131748979, null)));
        arrayList.add(aff.v(rf6.M0(2131748975, null)));
        aff y3 = aff.y(20, rf6.M0(2131748974, null));
        if (qoaVar == qoa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.N(z3);
        arrayList.add(y3);
        aff y4 = aff.y(21, rf6.M0(2131748973, null));
        if (qoaVar == qoa.b) {
            z4 = true;
        }
        y4.N(z4);
        arrayList.add(y4);
        arrayList.add(aff.E(null));
        arrayList.add(aff.v(rf6.M0(2131748978, null)));
        aff i = aff.i(30, rf6.M0(2131748977, null));
        i.N(this.e);
        arrayList.add(i);
        arrayList.add(aff.E(rf6.M0(2131748976, null)));
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131748972, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        roa roaVar;
        qoa qoaVar;
        int i = affVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    qoaVar = qoa.b;
                } else {
                    qoaVar = qoa.a;
                }
                vqg.i.b(qoaVar);
                k0();
            }
        } else {
            if (i == 10) {
                roaVar = roa.a;
            } else {
                roaVar = roa.b;
            }
            vqg.h.b(roaVar);
            k0();
        }
        this.a.j3.O(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0() {
        poa poaVar = this.simpleActionBar;
        soa soaVar = poaVar.n;
        if (soaVar != null) {
            poaVar.removeView(soaVar);
            poaVar.n = null;
            poaVar.t();
            poaVar.requestLayout();
        }
        this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null).a(this.e, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
