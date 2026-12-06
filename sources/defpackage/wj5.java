package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class wj5 extends jhc {
    public boolean e;

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        cta ctaVar = (cta) eqd.i.a();
        bta btaVar = (bta) eqd.j.a();
        arrayList.add(yfc.v(fg6.M0(2131749087, null)));
        yfc y = yfc.y(11, fg6.M0(2131749086, null));
        boolean z4 = false;
        if (ctaVar == cta.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        yfc y2 = yfc.y(10, fg6.M0(2131749085, null));
        if (ctaVar == cta.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(yfc.D(fg6.M0(2131749084, null)));
        arrayList.add(yfc.v(fg6.M0(2131749080, null)));
        yfc y3 = yfc.y(20, fg6.M0(2131749079, null));
        if (btaVar == bta.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        yfc y4 = yfc.y(21, fg6.M0(2131749078, null));
        if (btaVar == bta.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(yfc.D(null));
        arrayList.add(yfc.v(fg6.M0(2131749083, null)));
        yfc i = yfc.i(30, fg6.M0(2131749082, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(yfc.D(fg6.M0(2131749081, null)));
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131749077, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        cta ctaVar;
        bta btaVar;
        int i = yfcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    btaVar = bta.b;
                } else {
                    btaVar = bta.a;
                }
                eqd.j.b(btaVar);
                d0();
            }
        } else {
            if (i == 10) {
                ctaVar = cta.a;
            } else {
                ctaVar = cta.b;
            }
            eqd.i.b(ctaVar);
            d0();
        }
        this.a.h3.O(true);
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        d0();
        return this.fragmentView;
    }

    public final void d0() {
        ata ataVar = this.simpleActionBar;
        dta dtaVar = ataVar.n;
        if (dtaVar != null) {
            ataVar.removeView(dtaVar);
            ataVar.n = null;
            ataVar.s();
            ataVar.requestLayout();
        }
        this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null).a(this.e, false);
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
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
