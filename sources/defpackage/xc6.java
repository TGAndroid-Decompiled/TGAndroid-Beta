package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;
public final class xc6 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;

    public xc6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                if (tLObject != null) {
                    cm.f3(new xb6(launchActivity, (TL_account.Password) tLObject, (byte) 2));
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.G1;
                cm.f3(new xb6(launchActivity, tLObject, (byte) 0));
                return;
        }
    }
}
