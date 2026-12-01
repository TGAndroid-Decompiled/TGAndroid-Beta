package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class z99 extends zy0 {
    public final ArrayList O1;
    public final ArrayList P1;
    public final TLRPC.Chat Q1;
    public final y35 R1;
    public y99 S1;
    public u99 T1;

    public z99(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
        aub.h(ctb.h5, this.H0, or0Var);
        y35 y35Var = new y35(getContext(), this.H0);
        this.R1 = y35Var;
        y35Var.k();
        y35Var.setCounterColor(-6785796);
        y35Var.setOnClickListener(new e29(this, chat, (byte) 3));
        or0Var.addView(y35Var, uxe.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(or0Var, uxe.f(-2.0f, -1, 87, i2, 0, i2, 0));
        tb9 tb9Var = this.j1;
        int i3 = this.s0;
        tb9Var.setPadding(i3, 0, i3, gl.M(64.0f));
        this.j1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        G();
        R0();
        T0(false);
        h31.a(this.c, new Object());
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        return new v99(this);
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131753306, null);
    }

    public final void T0(boolean z) {
        y35 y35Var = this.R1;
        boolean z2 = false;
        y35Var.setShowZero(false);
        ArrayList arrayList = this.O1;
        if (arrayList.size() > 1) {
            y35Var.i(ve6.M0(2131753301, null), z, true);
        } else {
            y35Var.i(ve6.M0(2131753306, null), z, true);
        }
        y35Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        y35Var.setEnabled(z2);
    }

    @Override
    public final void i0() {
        this.T1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = new u99(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.cancel();
    }
}
