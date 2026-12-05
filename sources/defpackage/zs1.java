package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zs1 extends g3a {
    public final bw1 J;

    public zs1(bw1 bw1Var, Context context, bw1 bw1Var2, int i, long j, hvb hvbVar) {
        super(context, bw1Var2, i, j, hvbVar);
        this.J = bw1Var;
    }

    @Override
    public final void b(boolean z) {
        bw1 bw1Var = this.J;
        bw1Var.F5();
        bw1Var.D5();
        ht1 ht1Var = bw1Var.Vb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            bw1Var.ca = true;
            bw1Var.Rc();
        }
    }

    @Override
    public final boolean f(nb9 nb9Var) {
        boolean z;
        int i;
        boolean z2;
        bw1 bw1Var = this.J;
        bw1Var.F3 = nb9Var;
        if (nb9Var != null) {
            z = true;
        } else {
            z = false;
        }
        bw1Var.G3 = z;
        if (nb9Var == null) {
            sw6 mediaDataController = bw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            bw1Var.Kb(false);
            bw1Var.od(0, 0, -1);
        }
        bw1Var.rd();
        bw1Var.ed();
        bw1Var.I3 = bw1Var.k0.getSearchField().getText().toString();
        sw6 mediaDataController2 = bw1Var.getMediaDataController();
        String str = bw1Var.I3;
        long j = bw1Var.l6;
        long j2 = bw1Var.d7;
        i = ((e) bw1Var).classGuid;
        long j3 = bw1Var.s4;
        TLRPC.User user = bw1Var.D3;
        TLRPC.Chat chat = bw1Var.E3;
        if (TextUtils.isEmpty(bw1Var.I3) && bw1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, bw1Var.F3);
        pl.v1(bw1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        bw1 bw1Var = this.J;
        s7 s7Var = bw1Var.k0;
        if (s7Var != null && s7Var.w() && a() && bw1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
