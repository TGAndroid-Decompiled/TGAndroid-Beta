package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class x99 extends zy0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final x35 R1;
    public w99 S1;
    public s99 T1;

    public x99(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
        super(eVar, false);
        this.O1 = new ArrayList();
        this.P1 = new ArrayList();
        this.q1 = 0.3f;
        this.Q1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = tL_premium_myBoosts.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && bh3.n(peer) != (-chat.id)) {
                this.P1.add(tL_myBoost2);
            }
        }
        or0 or0Var = new or0(getContext(), this.H0, this.j1);
        or0Var.setClickable(true);
        or0Var.setOrientation(1);
        or0Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        xtb.h(zsb.h5, this.H0, or0Var);
        x35 x35Var = new x35(getContext(), this.H0);
        this.R1 = x35Var;
        x35Var.k();
        x35Var.setCounterColor(-6785796);
        x35Var.setOnClickListener(new b29(this, chat, (byte) 3));
        or0Var.addView(x35Var, rxe.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(or0Var, rxe.f(-2.0f, -1, 87, i2, 0, i2, 0));
        qb9 qb9Var = this.j1;
        int i3 = this.s0;
        qb9Var.setPadding(i3, 0, i3, gl.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        G();
        R0();
        T0(false);
        h31.a(this.c, new Object());
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        return new t99(this);
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131753306, null);
    }

    public final void T0(boolean z) {
        x35 x35Var = this.R1;
        boolean z2 = false;
        x35Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            x35Var.i(ue6.M0(2131753301, null), z, true);
        } else {
            x35Var.i(ue6.M0(2131753306, null), z, true);
        }
        x35Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        x35Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new s99(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
