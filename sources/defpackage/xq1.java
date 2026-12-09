package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xq1 extends xk8 {
    public final kw1 a;

    public xq1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            kw1 kw1Var = this.a;
            if (i < kw1Var.hb.size()) {
                kw1Var.zb((TLRPC.BotInlineResult) kw1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.el8 M(defpackage.pa7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq1.M(pa7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):el8");
    }
}
