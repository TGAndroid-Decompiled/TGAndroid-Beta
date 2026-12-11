package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class xd5 implements nu7 {
    public final long a;
    public final LaunchActivity b;
    public final k5 c;

    public xd5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        te2 te2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            ru7.e().n(this, ru7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (te2Var = sharedInstance.groupCall) != null && (groupCall = te2Var.b) != null && groupCall.id == this.a && !this.b.isFinishing()) {
                xe5.N0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
