package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class wnc implements View.OnClickListener {
    public final byte a;
    public final noc b;
    public final VoIPService c;

    public wnc(noc nocVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = nocVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        noc nocVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new ync(nocVar, (byte) 8));
                int i = nocVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                hl.d3(new ync(nocVar, (byte) 10));
                int i2 = nocVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
