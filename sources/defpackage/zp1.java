package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zp1 extends lh8 {
    public final ov1 a;

    public zp1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            ov1 ov1Var = this.a;
            if (i < ov1Var.hb.size()) {
                ov1Var.zb((TLRPC.BotInlineResult) ov1Var.hb.get(i), z, i2, 0L);
            }
        }
    }

    @Override
    public final defpackage.sh8 M(defpackage.z77 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp1.M(z77, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):sh8");
    }
}
