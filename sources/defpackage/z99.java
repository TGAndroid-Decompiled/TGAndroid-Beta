package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class z99 extends sz0 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final iqb T1;
    public final a65 U1;
    public y99 V1;
    public w99 W1;

    public z99(e eVar, psd psdVar, iqb iqbVar) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = iqbVar;
        ArrayList<djc> arrayList = psdVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            djc djcVar = arrayList.get(i);
            i++;
            djc djcVar2 = djcVar;
            bnc bncVar = djcVar2.peer;
            if (bncVar != null && nth.n(bncVar) != (-iqbVar.id)) {
                this.S1.add(djcVar2);
            }
        }
        os0 os0Var = new os0(getContext(), this.K0, this.m1);
        os0Var.setClickable(true);
        os0Var.setOrientation(1);
        os0Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        bwe.h(ave.b5, this.K0, os0Var);
        a65 a65Var = new a65(getContext(), this.K0);
        this.U1 = a65Var;
        a65Var.k();
        a65Var.setCounterColor(-6785796);
        a65Var.setOnClickListener(new su8(this, iqbVar, (byte) 5));
        os0Var.addView(a65Var, g2i.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(os0Var, g2i.f(-2.0f, -1, 87, i2, 0, i2, 0));
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, iqbVar, (byte) 20));
        D();
        S0();
        U0(false);
        c41.a(this.c, new k00((byte) 12));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 17);
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        a65 a65Var = this.U1;
        boolean z2 = false;
        a65Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            a65Var.i(rf6.M0(2131753271, null), z, true);
        } else {
            a65Var.i(rf6.M0(2131753276, null), z, true);
        }
        a65Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        a65Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new w99(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
