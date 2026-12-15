package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class wwb extends OrientationHelper {
    public final ywb a;

    public wwb(ywb ywbVar) {
        this.a = ywbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        ywb ywbVar = this.a;
        if (!ywbVar.x) {
            ywbVar.f();
        }
    }
}
