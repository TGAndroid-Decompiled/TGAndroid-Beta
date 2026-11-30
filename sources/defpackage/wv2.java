package defpackage;

import org.telegram.messenger.voip.VoIPPendingCall;
public final class wv2 implements ap7 {
    public final byte a;
    public final Object b;

    public wv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        va vaVar;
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
                gpb gpbVar = (gpb) obj;
                if (i == 263) {
                    gpbVar.getTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ((fx0) obj).invalidate();
                return;
            case 3:
                n29 n29Var = (n29) obj;
                if (objArr.length > 1 && objArr[1] == n29Var.k2) {
                    n29Var.y0();
                    return;
                }
                return;
            case 4:
                smb smbVar = (smb) obj;
                if (i == 257) {
                    gl.d3(new ibb(smbVar, (byte) 14));
                    return;
                }
                return;
            case 5:
                VoIPPendingCall.b((VoIPPendingCall) obj, i, i2, objArr);
                return;
            default:
                hxc hxcVar = (hxc) obj;
                if (!hxcVar.r && (vaVar = hxcVar.a) != null) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
        }
    }
}
