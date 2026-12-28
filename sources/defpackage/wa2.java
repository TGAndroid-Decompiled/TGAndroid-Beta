package defpackage;

import org.telegram.tgnet.TLMethod;
public final class wa2 extends hl8 {
    public final ab2 a;

    public wa2(ab2 ab2Var) {
        this.a = ab2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    @Override
    public final defpackage.ol8 M(defpackage.xa7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.M(xa7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):ol8");
    }

    @Override
    public final boolean N() {
        ab2 ab2Var = this.a;
        long j = ab2Var.G0;
        if (j == 0) {
            return true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = ab2Var.getMessagesController().s1(j);
        tLMethod.id = new f6c((byte) 1);
        ab2Var.getConnectionsManager().sendRequest(tLMethod, new fg(this, (byte) 12));
        return false;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override
    public final int x() {
        return 1;
    }
}
