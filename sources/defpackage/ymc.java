package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class ymc implements View.OnClickListener {
    public final byte a;
    public final pnc b;
    public final VoIPService c;

    public ymc(pnc pncVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = pncVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        pnc pncVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new anc(pncVar, (byte) 8));
                int i = pncVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                hm.c3(new anc(pncVar, (byte) 10));
                int i2 = pncVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
