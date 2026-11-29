package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class y79 extends nz0 {
    public final ArrayList S1;
    public final ArrayList T1;
    public final TLRPC.Chat U1;
    public final a35 V1;
    public x79 W1;
    public t79 X1;

    public y79(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
        super(eVar, false);
        this.S1 = new ArrayList();
        this.T1 = new ArrayList();
        this.u1 = 0.3f;
        this.U1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = tL_premium_myBoosts.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && fh3.n(peer) != (-chat.id)) {
                this.T1.add(tL_myBoost2);
            }
        }
        ds0 ds0Var = new ds0(getContext(), this.J0, this.n1);
        ds0Var.setClickable(true);
        ds0Var.setOrientation(1);
        ds0Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        asb.h(brb.h5, this.J0, ds0Var);
        a35 a35Var = new a35(getContext(), this.J0);
        this.V1 = a35Var;
        a35Var.k();
        a35Var.setCounterColor(-6785796);
        a35Var.setOnClickListener(new y09(this, chat, (byte) 2));
        ds0Var.addView(a35Var, dve.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.addView(ds0Var, dve.f(-2.0f, -1, 87, i2, 0, i2, 0));
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(64.0f));
        this.n1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        J();
        X0();
        Z0(false);
        v31.a(this.c, new Object());
    }

    @Override
    public final t99 H0(u99 u99Var) {
        return new u79(this);
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131753282, null);
    }

    public final void Z0(boolean z) {
        a35 a35Var = this.V1;
        boolean z2 = false;
        a35Var.setShowZero(false);
        ArrayList arrayList = this.S1;
        if (arrayList.size() > 1) {
            a35Var.i(nd6.M0(2131753277, null), z, true);
        } else {
            a35Var.i(nd6.M0(2131753282, null), z, true);
        }
        a35Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        a35Var.setEnabled(z2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = new t79(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.X1.cancel();
    }

    @Override
    public final void w() {
        this.X1.start();
    }
}
