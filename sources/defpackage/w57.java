package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w57 extends bi8 {
    public final a67 a;

    public w57(a67 a67Var) {
        this.a = a67Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            a67 a67Var = this.a;
            if (i < a67Var.R.size()) {
                a67Var.y.y((TLRPC.BotInlineResult) a67Var.R.get(i), z, i2);
            }
        }
    }

    @Override
    public final defpackage.ii8 M(defpackage.u87 r4, org.telegram.tgnet.TLRPC.FileLocation r5, int r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w57.M(u87, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ii8");
    }
}
