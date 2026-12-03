package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class xsb extends OrientationHelper {
    public final zsb a;

    public xsb(zsb zsbVar) {
        this.a = zsbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        zsb zsbVar = this.a;
        if (!zsbVar.x) {
            zsbVar.f();
        }
    }
}
