package defpackage;

import org.telegram.tgnet.TLMethod;
public final class xa2 extends zm8 {
    public final bb2 a;

    public xa2(bb2 bb2Var) {
        this.a = bb2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    @Override
    public final defpackage.gn8 M(defpackage.dc7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa2.M(dc7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):gn8");
    }

    @Override
    public final boolean N() {
        bb2 bb2Var = this.a;
        long j = bb2Var.G0;
        if (j == 0) {
            return true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = bb2Var.getMessagesController().s1(j);
        tLMethod.id = new w8c((byte) 1);
        bb2Var.getConnectionsManager().sendRequest(tLMethod, new fg(this, (byte) 12));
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
