package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wu1 extends uea {
    public final yx1 M;

    public wu1(yx1 yx1Var, Context context, yx1 yx1Var2, int i, long j, h8c h8cVar) {
        super(context, yx1Var2, i, j, h8cVar);
        this.M = yx1Var;
    }

    @Override
    public final void b(boolean z) {
        yx1 yx1Var = this.M;
        yx1Var.L5();
        yx1Var.J5();
        dv1 dv1Var = yx1Var.ec;
        if (dv1Var != null) {
            dv1Var.setTranslationY(yx1Var.ba + getCurrentHeight());
        }
        if (z) {
            yx1Var.la = true;
            yx1Var.dd();
        }
    }

    @Override
    public final boolean f(pm9 pm9Var) {
        boolean z;
        int i;
        boolean z2;
        yx1 yx1Var = this.M;
        yx1Var.J3 = pm9Var;
        if (pm9Var != null) {
            z = true;
        } else {
            z = false;
        }
        yx1Var.K3 = z;
        if (pm9Var == null) {
            x57 mediaDataController = yx1Var.getMediaDataController();
            mediaDataController.c1.clear();
            mediaDataController.d1.clear();
            mediaDataController.e1.clear();
            yx1Var.Sb(false);
            yx1Var.Bd(0, 0, -1);
        }
        yx1Var.Ed();
        yx1Var.rd();
        yx1Var.M3 = yx1Var.o0.getSearchField().getText().toString();
        x57 mediaDataController2 = yx1Var.getMediaDataController();
        String str = yx1Var.M3;
        long j = yx1Var.p6;
        long j2 = yx1Var.h7;
        i = ((e) yx1Var).classGuid;
        long j3 = yx1Var.w4;
        TLRPC.User user = yx1Var.H3;
        TLRPC.Chat chat = yx1Var.I3;
        if (TextUtils.isEmpty(yx1Var.M3) && yx1Var.J3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.b2(str, j, j2, i, 0, j3, false, user, chat, z2, yx1Var.J3);
        cn.x1(yx1Var.o0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        yx1 yx1Var = this.M;
        t7 t7Var = yx1Var.o0;
        if (t7Var != null && t7Var.w() && a() && yx1Var.N3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
