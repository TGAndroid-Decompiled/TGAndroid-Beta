package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class yy9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final cz9 a;

    public yy9(cz9 cz9Var) {
        this.a = cz9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        cz9 cz9Var = this.a;
        if (cz9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = cz9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = jo4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(cz9Var.e).sendRequest(getgroupparticipants, new ef7(cz9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
