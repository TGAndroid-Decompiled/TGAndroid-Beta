package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class yc2 extends st8 {
    public final cd2 a;

    public yc2(cd2 cd2Var) {
        this.a = cd2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().u0(true, true);
    }

    @Override
    public final defpackage.zt8 M(defpackage.vh7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.M(vh7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):zt8");
    }

    @Override
    public final boolean N() {
        cd2 cd2Var = this.a;
        long j = cd2Var.G0;
        if (j == 0) {
            return true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.bot = cd2Var.getMessagesController().s1(j);
        tLMethod.id = new TLRPC.TL_inputPhotoEmpty();
        cd2Var.getConnectionsManager().sendRequest(tLMethod, new sg(this, (byte) 12));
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
