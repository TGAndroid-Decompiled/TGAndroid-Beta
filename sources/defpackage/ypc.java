package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class ypc implements View.OnClickListener {
    public final byte a;
    public final qqc b;
    public final VoIPService c;

    public ypc(qqc qqcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = qqcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        qqc qqcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new aqc(qqcVar, (byte) 8));
                int i = qqcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                pl.e3(new aqc(qqcVar, (byte) 10));
                int i2 = qqcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
