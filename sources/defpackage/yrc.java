package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class yrc implements View.OnClickListener {
    public final byte a;
    public final msc b;

    public yrc(msc mscVar, byte b) {
        this.a = b;
        this.b = mscVar;
    }

    @Override
    public final void onClick(View view) {
        VoIPService sharedInstance;
        byte b = this.a;
        int i = 1;
        msc mscVar = this.b;
        switch (b) {
            case 0:
                if (VoIPService.getSharedInstance() != null) {
                    ul.r(mscVar.S0);
                    mscVar.R0 = false;
                    VoIPService.getSharedInstance().hangUp();
                    return;
                }
                return;
            case 1:
                if (mscVar.n0 && mscVar.m0 && System.currentTimeMillis() - mscVar.K0 > 500) {
                    ul.r(mscVar.S0);
                    mscVar.R0 = false;
                    mscVar.K0 = System.currentTimeMillis();
                    mscVar.a0.setRelativePosition(mscVar.Z);
                    mscVar.b0 = true;
                    mscVar.H0 = true;
                    mscVar.q0 = mscVar.p0;
                    mscVar.y();
                    return;
                }
                return;
            case 2:
                if (mscVar.H0 && System.currentTimeMillis() - mscVar.K0 > 500) {
                    ul.r(mscVar.S0);
                    mscVar.R0 = false;
                    mscVar.K0 = System.currentTimeMillis();
                    mscVar.Z.setRelativePosition(mscVar.a0);
                    mscVar.b0 = false;
                    mscVar.H0 = false;
                    mscVar.q0 = mscVar.p0;
                    mscVar.y();
                    return;
                }
                return;
            case 3:
                if (System.currentTimeMillis() - mscVar.K0 >= 500) {
                    mscVar.K0 = System.currentTimeMillis();
                    boolean z = mscVar.C0;
                    if (!z && mscVar.B0) {
                        mscVar.c(!z);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (System.currentTimeMillis() - mscVar.K0 >= 500) {
                    mscVar.K0 = System.currentTimeMillis();
                    if (mscVar.B0) {
                        mscVar.c(!mscVar.C0);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (mscVar.L.getTag() != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
                    mscVar.s();
                    if (sharedInstance.isBluetoothOn()) {
                        i = 2;
                    } else if (sharedInstance.isSpeakerphoneOn()) {
                        i = 0;
                    }
                    sharedInstance.toggleSpeakerphoneOrShowRouteSheet(mscVar.b, false, Integer.valueOf(i));
                    return;
                }
                return;
            default:
                mscVar.g();
                return;
        }
    }
}
