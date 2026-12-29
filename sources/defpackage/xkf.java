package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class xkf implements View.OnClickListener {
    public final byte a;
    public final jlf b;

    public xkf(jlf jlfVar, byte b) {
        this.a = b;
        this.b = jlfVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        jlf jlfVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    nm.r(jlfVar.V0);
                    jlfVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (jlfVar.q0 && jlfVar.p0 && System.currentTimeMillis() - jlfVar.N0 > 500) {
                    nm.r(jlfVar.V0);
                    jlfVar.U0 = false;
                    jlfVar.N0 = System.currentTimeMillis();
                    jlfVar.d0.setRelativePosition(jlfVar.c0);
                    jlfVar.e0 = true;
                    jlfVar.K0 = true;
                    jlfVar.t0 = jlfVar.s0;
                    jlfVar.y();
                    return;
                }
                return;
            case 2:
                if (jlfVar.K0 && System.currentTimeMillis() - jlfVar.N0 > 500) {
                    nm.r(jlfVar.V0);
                    jlfVar.U0 = false;
                    jlfVar.N0 = System.currentTimeMillis();
                    jlfVar.c0.setRelativePosition(jlfVar.d0);
                    jlfVar.e0 = false;
                    jlfVar.K0 = false;
                    jlfVar.t0 = jlfVar.s0;
                    jlfVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - jlfVar.N0 >= 500) {
                    jlfVar.N0 = System.currentTimeMillis();
                    boolean z = jlfVar.F0;
                    if (!z && jlfVar.E0) {
                        jlfVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - jlfVar.N0 >= 500) {
                    jlfVar.N0 = System.currentTimeMillis();
                    if (jlfVar.E0) {
                        jlfVar.c(!jlfVar.F0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (jlfVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    jlfVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(jlfVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                jlfVar.g();
                return;
        }
    }
}
