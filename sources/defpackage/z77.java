package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z77 extends ol8 {
    public final d87 a;

    public z77(d87 d87Var) {
        this.a = d87Var;
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            d87 d87Var = this.a;
            if (i < d87Var.R.size()) {
                d87Var.y.f((TLRPC.BotInlineResult) d87Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.vl8 M(defpackage.xa7 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.M(xa7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):vl8");
    }
}
