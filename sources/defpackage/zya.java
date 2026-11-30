package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zya implements RequestDelegate {
    public final byte a;
    public final wza b;

    public zya(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new cya(wzaVar, tLObject, (byte) 1));
                return;
            case 1:
                gl.d3(new cya(wzaVar, tLObject, (byte) 2));
                return;
            case 2:
                gl.d3(new cya(wzaVar, tLObject, (byte) 3));
                return;
            case 3:
                gl.d3(new cya(wzaVar, tLObject, (byte) 4));
                return;
            default:
                gl.d3(new cya(wzaVar, tLObject, (byte) 0));
                return;
        }
    }
}
