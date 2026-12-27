package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class wm9 extends e11 {
    public final ArrayList R1;
    public final ArrayList S1;
    public final TLRPC.Chat T1;
    public final xc5 U1;
    public vm9 V1;
    public rm9 W1;

    public wm9(e eVar, ppc ppcVar, TLRPC.Chat chat) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.t1 = 0.3f;
        this.T1 = chat;
        ArrayList<TL_stories.TL_myBoost> arrayList = ppcVar.my_boosts;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stories.TL_myBoost tL_myBoost = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost2 = tL_myBoost;
            TLRPC.Peer peer = tL_myBoost2.peer;
            if (peer != null && dm3.n(peer) != (-chat.id)) {
                this.S1.add(tL_myBoost2);
            }
        }
        vt0 vt0Var = new vt0(getContext(), this.K0, this.m1);
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        qsd.h(ord.b5, this.K0, vt0Var);
        xc5 xc5Var = new xc5(getContext(), this.K0);
        this.U1 = xc5Var;
        xc5Var.k();
        xc5Var.setCounterColor(-6785796);
        xc5Var.setOnClickListener(new n69(this, chat, (byte) 6));
        vt0Var.addView(xc5Var, tzg.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(vt0Var, tzg.f(-2.0f, -1, 87, i2, 0, i2, 0));
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(64.0f));
        this.m1.setOnItemClickListener(new k0(this, chat, (byte) 20));
        D();
        S0();
        U0(false);
        q51.a(this.c, new Object());
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        return new sm9(this);
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131753276, null);
    }

    public final void U0(boolean z) {
        xc5 xc5Var = this.U1;
        boolean z2 = false;
        xc5Var.setShowZero(false);
        ArrayList arrayList = this.R1;
        if (arrayList.size() > 1) {
            xc5Var.i(qo6.M0(2131753271, null), z, true);
        } else {
            xc5Var.i(qo6.M0(2131753276, null), z, true);
        }
        xc5Var.c(arrayList.size(), z);
        if (arrayList.size() > 0) {
            z2 = true;
        }
        xc5Var.setEnabled(z2);
    }

    @Override
    public final void j0() {
        this.W1.start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = new rm9(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.W1.cancel();
    }
}
