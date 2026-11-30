package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class znc implements View.OnClickListener {
    public final byte a;
    public final noc b;

    public znc(noc nocVar, byte b) {
        this.a = b;
        this.b = nocVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        noc nocVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    hl.r(nocVar.S0);
                    nocVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (nocVar.n0 && nocVar.m0 && System.currentTimeMillis() - nocVar.K0 > 500) {
                    hl.r(nocVar.S0);
                    nocVar.R0 = false;
                    nocVar.K0 = System.currentTimeMillis();
                    nocVar.a0.setRelativePosition(nocVar.Z);
                    nocVar.b0 = true;
                    nocVar.H0 = true;
                    nocVar.q0 = nocVar.p0;
                    nocVar.y();
                    return;
                }
                return;
            case 2:
                if (nocVar.H0 && System.currentTimeMillis() - nocVar.K0 > 500) {
                    hl.r(nocVar.S0);
                    nocVar.R0 = false;
                    nocVar.K0 = System.currentTimeMillis();
                    nocVar.Z.setRelativePosition(nocVar.a0);
                    nocVar.b0 = false;
                    nocVar.H0 = false;
                    nocVar.q0 = nocVar.p0;
                    nocVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - nocVar.K0 >= 500) {
                    nocVar.K0 = System.currentTimeMillis();
                    boolean z = nocVar.C0;
                    if (!z && nocVar.B0) {
                        nocVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - nocVar.K0 >= 500) {
                    nocVar.K0 = System.currentTimeMillis();
                    if (nocVar.B0) {
                        nocVar.c(!nocVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (nocVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    nocVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(nocVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                nocVar.g();
                return;
        }
    }
}
