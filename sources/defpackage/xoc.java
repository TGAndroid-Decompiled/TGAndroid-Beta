package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class xoc implements View.OnClickListener {
    public final byte a;
    public final ppc b;
    public final VoIPService c;

    public xoc(ppc ppcVar, VoIPService voIPService, byte b) {
        this.a = b;
        this.b = ppcVar;
        this.c = voIPService;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        VoIPService voIPService = this.c;
        ppc ppcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new zoc(ppcVar, (byte) 8));
                int i = ppcVar.M;
                if (i > 0) {
                    voIPService.sendCallRating(i);
                    return;
                }
                return;
            default:
                gl.d3(new zoc(ppcVar, (byte) 10));
                int i2 = ppcVar.M;
                if (i2 > 0) {
                    voIPService.sendCallRating(i2);
                    return;
                }
                return;
        }
    }
}
