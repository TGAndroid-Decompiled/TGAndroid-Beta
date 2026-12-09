package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class yx9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final cy9 a;

    public yx9(cy9 cy9Var) {
        this.a = cy9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        cy9 cy9Var = this.a;
        if (cy9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = cy9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = bh4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(cy9Var.e).sendRequest(getgroupparticipants, new pe7(cy9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
