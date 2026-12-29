package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class zke extends OrientationHelper {
    public final ble a;

    public zke(ble bleVar) {
        this.a = bleVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        ble bleVar = this.a;
        if (!bleVar.x) {
            bleVar.f();
        }
    }
}
