package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wt0 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wt0(fu0 fu0Var, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = fu0Var;
        this.e = twoStepVerificationActivity;
        this.f = activity;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                bm.g3(new xt0((fu0) obj3, tL_error, (TwoStepVerificationActivity) obj2, (Activity) obj, this.c, this.b, tLObject));
                return;
            case 1:
                bm.g3(new yg2((hh2) obj3, tLObject, this.b, this.c, (String) obj2, (vc) obj));
                return;
            case 2:
                f87 f87Var = (f87) obj3;
                f87Var.getClass();
                bm.g3(new xt0(f87Var, tL_error, tLObject, (TLRPC.TL_chatInviteImporter) obj2, this.c, this.b, (h87) obj));
                return;
            case 3:
                pk7 pk7Var = (pk7) obj3;
                kp6 kp6Var = (kp6) obj2;
                lk7 lk7Var = (lk7) obj;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = null;
                if (tLObject != null) {
                    TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers2 = (TLRPC.TL_channels_sendAsPeers) tLObject;
                    if (!tL_channels_sendAsPeers2.peers.isEmpty()) {
                        bm.g3(new uf7(pk7Var, tL_channels_sendAsPeers2, (byte) 10));
                        tL_channels_sendAsPeers = tL_channels_sendAsPeers2;
                    }
                }
                bm.g3(new zt0(pk7Var, tL_channels_sendAsPeers, kp6Var, this.b, lk7Var, this.c, (byte) 4));
                return;
            case 4:
                bm.g3(new zt0((yhb) obj3, tL_error, this.c, this.b, (cqc) obj2, (k0c) obj));
                return;
            case 5:
                bm.g3(new zt0((sbc) obj3, tLObject, this.c, this.b, (HashSet) obj2, (w40) obj));
                return;
            default:
                bm.g3(new xt0((aic) obj3, (whc) obj2, tLObject, this.c, tL_error, this.b, (HashSet) obj));
                return;
        }
    }

    public wt0(zg0 zg0Var, Object obj, boolean z, long j, Object obj2, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
        this.f = obj2;
    }

    public wt0(hh2 hh2Var, long j, boolean z, String str, vc vcVar) {
        this.a = (byte) 1;
        this.d = hh2Var;
        this.b = j;
        this.c = z;
        this.e = str;
        this.f = vcVar;
    }

    public wt0(pk7 pk7Var, kp6 kp6Var, long j, lk7 lk7Var, boolean z) {
        this.a = (byte) 3;
        this.d = pk7Var;
        this.e = kp6Var;
        this.b = j;
        this.f = lk7Var;
        this.c = z;
    }

    public wt0(Object obj, boolean z, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }
}
