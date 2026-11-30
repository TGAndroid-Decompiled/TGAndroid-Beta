package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class x89 extends oy0 {
    public final ArrayList S1;
    public final ArrayList T1;
    public final TLRPC.Chat U1;
    public final a35 V1;
    public w89 W1;
    public s89 X1;

    public x89(e eVar, TL_stories.TL_premium_myBoosts tL_premium_myBoosts, TLRPC.Chat chat) {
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
            if (peer != null && ig3.n(peer) != (-chat.id)) {
                this.T1.add(tL_myBoost2);
            }
        }
        dr0 dr0Var = new dr0(getContext(), this.J0, this.n1);
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        vsb.h(xrb.h5, this.J0, dr0Var);
        a35 a35Var = new a35(getContext(), this.J0);
        this.V1 = a35Var;
        a35Var.k();
        a35Var.setCounterColor(-6785796);
        a35Var.setOnClickListener(new b19(this, chat, (byte) 3));
        dr0Var.addView(a35Var, rwe.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.addView(dr0Var, rwe.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, hl.M(64.0f));
        this.n1.setOnItemClickListener(new l0(this, chat, (byte) 20));
        J();
        X0();
        Z0(false);
        w21.a(this.c, new Object());
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        return new t89(this);
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131753306, null);
    }

    public final void Z0(boolean z) {
        a35 a35Var = this.V1;
        boolean z2 = false;
        a35Var.setShowZero(false);
        ArrayList arrayList = this.S1;
        if (arrayList.size() > 1) {
            a35Var.i(xd6.M0(2131753301, null), z, true);
        } else {
            a35Var.i(xd6.M0(2131753306, null), z, true);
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
        this.X1 = new s89(this);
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
