package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zs1 extends iz9 {
    public final zv1 J;

    public zs1(zv1 zv1Var, Context context, zv1 zv1Var2, int i, long j, wqb wqbVar) {
        super(context, zv1Var2, i, j, wqbVar);
        this.J = zv1Var;
    }

    @Override
    public final void b(boolean z) {
        zv1 zv1Var = this.J;
        zv1Var.F5();
        zv1Var.D5();
        gt1 gt1Var = zv1Var.Nb;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.U9 + getCurrentHeight());
        }
        if (z) {
            zv1Var.ba = true;
            zv1Var.Sc();
        }
    }

    @Override
    public final boolean f(l79 l79Var) {
        boolean z;
        int i;
        boolean z2;
        zv1 zv1Var = this.J;
        zv1Var.F3 = l79Var;
        if (l79Var != null) {
            z = true;
        } else {
            z = false;
        }
        zv1Var.G3 = z;
        if (l79Var == null) {
            iu6 mediaDataController = zv1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            zv1Var.Jb(false);
            zv1Var.od(0, 0, -1);
        }
        zv1Var.rd();
        zv1Var.ed();
        zv1Var.I3 = zv1Var.k0.getSearchField().getText().toString();
        iu6 mediaDataController2 = zv1Var.getMediaDataController();
        String str = zv1Var.I3;
        long j = zv1Var.l6;
        long j2 = zv1Var.d7;
        i = ((e) zv1Var).classGuid;
        long j3 = zv1Var.s4;
        TLRPC.User user = zv1Var.D3;
        TLRPC.Chat chat = zv1Var.E3;
        if (TextUtils.isEmpty(zv1Var.I3) && zv1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, zv1Var.F3);
        hm.t1(zv1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        zv1 zv1Var = this.J;
        r7 r7Var = zv1Var.k0;
        if (r7Var != null && r7Var.w() && a() && zv1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
