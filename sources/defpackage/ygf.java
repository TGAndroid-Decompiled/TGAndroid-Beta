package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class ygf implements View.OnClickListener {
    public final byte a;
    public final lhf b;

    public ygf(lhf lhfVar, byte b) {
        this.a = b;
        this.b = lhfVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        lhf lhfVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (lhfVar.q0 && lhfVar.p0 && System.currentTimeMillis() - lhfVar.N0 > 500) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    lhfVar.N0 = System.currentTimeMillis();
                    lhfVar.d0.setRelativePosition(lhfVar.c0);
                    lhfVar.e0 = true;
                    lhfVar.K0 = true;
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    return;
                }
                return;
            case 2:
                if (lhfVar.K0 && System.currentTimeMillis() - lhfVar.N0 > 500) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    lhfVar.N0 = System.currentTimeMillis();
                    lhfVar.c0.setRelativePosition(lhfVar.d0);
                    lhfVar.e0 = false;
                    lhfVar.K0 = false;
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - lhfVar.N0 >= 500) {
                    lhfVar.N0 = System.currentTimeMillis();
                    boolean z = lhfVar.F0;
                    if (!z && lhfVar.E0) {
                        lhfVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - lhfVar.N0 >= 500) {
                    lhfVar.N0 = System.currentTimeMillis();
                    if (lhfVar.E0) {
                        lhfVar.c(!lhfVar.F0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (lhfVar.O.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    lhfVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(lhfVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                lhfVar.g();
                return;
        }
    }
}
