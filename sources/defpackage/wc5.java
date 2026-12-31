package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class wc5 implements ss7 {
    public final long a;
    public final LaunchActivity b;
    public final l5 c;

    public wc5(long j, LaunchActivity launchActivity, l5 l5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = l5Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ed2 ed2Var;
        tyb tybVar;
        if (VoIPService.getSharedInstance() != null) {
            ws7.e().n(this, ws7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null && (ed2Var = sharedInstance.groupCall) != null && (tybVar = ed2Var.b) != null && tybVar.id == this.a && !this.b.isFinishing()) {
                rd5.O0(this.b, this.c, null, null, false, null);
            }
        }
    }
}
