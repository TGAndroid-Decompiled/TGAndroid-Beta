package defpackage;

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class vy0 implements RequestDelegate {
    public final byte a;
    public final int b;

    public vy0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                an.h3(new wy0(i, (byte) 0));
                return;
            case 1:
                String str = LaunchActivity.I1;
                an.h3(new wd6(tLObject, i, (byte) 0));
                return;
            case 2:
                String str2 = LaunchActivity.I1;
                an.h3(new wd6(tLObject, i, (byte) 1));
                return;
            case 3:
                if (tLObject instanceof i3c) {
                    p18.a(i, (i3c) tLObject);
                    return;
                }
                return;
            case 4:
                if (tLObject instanceof i3c) {
                    p18.a(i, (i3c) tLObject);
                    return;
                }
                return;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, tL_error);
                return;
            case 6:
                an.h3(new wd6(i, tLObject));
                return;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, tL_error);
                return;
            case 8:
                if (tLObject instanceof TLRPC.TL_updates) {
                    kq7.w1(i).f4((TLRPC.TL_updates) tLObject, false);
                    return;
                }
                return;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, tL_error);
                return;
        }
    }
}
