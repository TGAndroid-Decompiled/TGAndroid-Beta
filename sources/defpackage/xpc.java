package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class xpc implements View.OnClickListener {
    public final byte a;
    public final pqc b;
    public final VoIPService c;

    public xpc(pqc pqcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = pqcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        pqc pqcVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new zpc(pqcVar, (byte) 8));
                int i = pqcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                ol.d3(new zpc(pqcVar, (byte) 10));
                int i2 = pqcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
