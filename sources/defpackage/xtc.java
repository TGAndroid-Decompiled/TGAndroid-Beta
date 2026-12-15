package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class xtc implements View.OnClickListener {
    public final byte a;
    public final ouc b;
    public final VoIPService c;

    public xtc(ouc oucVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = oucVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        ouc oucVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new ztc(oucVar, (byte) 8));
                int i = oucVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                bm.f3(new ztc(oucVar, (byte) 10));
                int i2 = oucVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
