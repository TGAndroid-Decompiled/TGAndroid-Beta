package defpackage;

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;
public final class xy9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final bz9 a;

    public xy9(bz9 bz9Var) {
        this.a = bz9Var;
    }

    @Override
    public final void run(long j, int[] iArr) {
        bz9 bz9Var = this.a;
        if (bz9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = bz9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = io4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(bz9Var.e).sendRequest(getgroupparticipants, new df7(bz9Var, iArr, j, (byte) 15));
    }

    @Override
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
