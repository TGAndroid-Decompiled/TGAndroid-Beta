package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class zk5 extends thc {
    public boolean e;

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        boolean z2;
        boolean z3;
        sta staVar = (sta) qqd.h.a();
        rta rtaVar = (rta) qqd.i.a();
        arrayList.add(ggc.v(jh6.M0(2131749070, null)));
        ggc y = ggc.y(11, jh6.M0(2131749069, null));
        boolean z4 = false;
        if (staVar == sta.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        ggc y2 = ggc.y(10, jh6.M0(2131749068, null));
        if (staVar == sta.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(ggc.D(jh6.M0(2131749067, null)));
        arrayList.add(ggc.v(jh6.M0(2131749063, null)));
        ggc y3 = ggc.y(20, jh6.M0(2131749062, null));
        if (rtaVar == rta.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        ggc y4 = ggc.y(21, jh6.M0(2131749061, null));
        if (rtaVar == rta.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(ggc.D(null));
        arrayList.add(ggc.v(jh6.M0(2131749066, null)));
        ggc i = ggc.i(30, jh6.M0(2131749065, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(ggc.D(jh6.M0(2131749064, null)));
    }

    @Override
    public final CharSequence b0() {
        return jh6.M0(2131749060, null);
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        sta staVar;
        rta rtaVar;
        int i = ggcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    rtaVar = rta.b;
                } else {
                    rtaVar = rta.a;
                }
                qqd.i.b(rtaVar);
                e0();
            }
        } else {
            if (i == 10) {
                staVar = sta.a;
            } else {
                staVar = sta.b;
            }
            qqd.h.b(staVar);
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
    public final boolean d0(ggc ggcVar, View view) {
        return false;
    }

    public final void e0() {
        qta qtaVar = this.simpleActionBar;
        tta ttaVar = qtaVar.n;
        if (ttaVar != null) {
            qtaVar.removeView(ttaVar);
            qtaVar.n = null;
            qtaVar.s();
            qtaVar.requestLayout();
        }
        this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null).a(this.e, false);
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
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
