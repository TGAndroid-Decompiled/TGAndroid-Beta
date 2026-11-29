package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x12 implements t32 {
    public final o22 a;

    public x12(o22 o22Var) {
        this.a = o22Var;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((zv1) this.a.Z1).Bb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        zv1 zv1Var = (zv1) this.a.Z1;
        if (zv1Var.r5()) {
            haa g = haa.g(tL_userContact_old2, zv1Var.l6, zv1Var.F5, zv1Var.m4, null, null, z, i, 0);
            g.K = zv1Var.X6();
            g.O = 0L;
            g.L = false;
            g.Q = j;
            g.R = zv1Var.k7();
            g.T = zv1Var.y5;
            zv1Var.getSendMessagesHelper().q0(g);
            zv1Var.E4();
        }
    }
}
