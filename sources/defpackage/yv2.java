package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class yv2 implements hq7 {
    public final byte a;
    public final Object b;

    public yv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c30 c30Var = (c30) obj;
                if (i == 25) {
                    c30Var.o(false);
                    return;
                }
                return;
            case 1:
                oqb oqbVar = (oqb) obj;
                if (i == 263) {
                    oqbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((fx0) obj).invalidate();
                return;
            case 3:
                v39 v39Var = (v39) obj;
                if (objArr.length > 1 && objArr[1] == v39Var.k2) {
                    v39Var.y0();
                    return;
                }
                return;
            case 4:
                aob aobVar = (aob) obj;
                if (i == 257) {
                    hl.d3(new qbb(aobVar, (byte) 15));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                syc sycVar = (syc) obj;
                if (!sycVar.r && (waVar = sycVar.a) != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
