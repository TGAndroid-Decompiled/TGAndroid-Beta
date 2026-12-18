package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zt1 extends fda {
    public final zw1 M;

    public zt1(zw1 zw1Var, Context context, zw1 zw1Var2, int i, long j, f6c f6cVar) {
        super(context, zw1Var2, i, j, f6cVar);
        this.M = zw1Var;
    }

    @Override
    public final void b(boolean z) {
        zw1 zw1Var = this.M;
        zw1Var.L5();
        zw1Var.J5();
        fu1 fu1Var = zw1Var.cc;
        if (fu1Var != null) {
            fu1Var.setTranslationY(zw1Var.Z9 + getCurrentHeight());
        }
        if (z) {
            zw1Var.ja = true;
            zw1Var.Xc();
        }
    }

    @Override
    public final boolean f(vk9 vk9Var) {
        boolean z;
        int i;
        boolean z2;
        zw1 zw1Var = this.M;
        zw1Var.I3 = vk9Var;
        if (vk9Var != null) {
            z = true;
        } else {
            z = false;
        }
        zw1Var.J3 = z;
        if (vk9Var == null) {
            l47 mediaDataController = zw1Var.getMediaDataController();
            mediaDataController.c1.clear();
            mediaDataController.d1.clear();
            mediaDataController.e1.clear();
            zw1Var.Pb(false);
            zw1Var.vd(0, 0, -1);
        }
        zw1Var.yd();
        zw1Var.ld();
        zw1Var.L3 = zw1Var.n0.getSearchField().getText().toString();
        l47 mediaDataController2 = zw1Var.getMediaDataController();
        String str = zw1Var.L3;
        long j = zw1Var.o6;
        long j2 = zw1Var.g7;
        i = ((e) zw1Var).classGuid;
        long j3 = zw1Var.v4;
        TLRPC.User user = zw1Var.G3;
        TLRPC.Chat chat = zw1Var.H3;
        if (TextUtils.isEmpty(zw1Var.L3) && zw1Var.I3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, zw1Var.I3);
        cm.w1(zw1Var.n0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        zw1 zw1Var = this.M;
        t7 t7Var = zw1Var.n0;
        if (t7Var != null && t7Var.w() && a() && zw1Var.M3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
