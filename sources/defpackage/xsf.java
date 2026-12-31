package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class xsf implements View.OnClickListener {
    public final byte a;
    public final mtf b;
    public final VoIPService c;

    public xsf(mtf mtfVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = mtfVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        mtf mtfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new zsf(mtfVar, (byte) 8));
                int i = mtfVar.P;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                pm.h3(new zsf(mtfVar, (byte) 10));
                int i2 = mtfVar.P;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
