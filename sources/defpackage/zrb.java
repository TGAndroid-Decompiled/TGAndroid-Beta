package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class zrb extends OrientationHelper {
    public final bsb a;

    public zrb(bsb bsbVar) {
        this.a = bsbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        bsb bsbVar = this.a;
        if (!bsbVar.x) {
            bsbVar.f();
        }
    }
}
