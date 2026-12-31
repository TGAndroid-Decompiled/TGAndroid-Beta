package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class wv2 implements ss7 {
    public final byte a;
    public final Object b;

    public wv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y40 y40Var = (y40) obj;
                if (i == 25) {
                    y40Var.o(false);
                    return;
                }
                return;
            case 1:
                pte pteVar = (pte) obj;
                if (i == 269) {
                    pteVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                h85 h85Var = (h85) obj;
                if (h85Var.p >= 0 && h85Var.i()) {
                    h85Var.r();
                    return;
                }
                return;
            case 3:
                ((ky0) obj).invalidate();
                return;
            case 4:
                h59 h59Var = (h59) obj;
                if (objArr.length > 1 && objArr[1] == h59Var.n2) {
                    h59Var.y0();
                    return;
                }
                return;
            case 5:
                bre breVar = (bre) obj;
                if (i == 263) {
                    pm.h3(new ocb(breVar, (byte) 11));
                    return;
                }
                return;
            case 6:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                m3g m3gVar = (m3g) obj;
                if (!m3gVar.r && (zaVar = m3gVar.a) != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
        }
    }
}
