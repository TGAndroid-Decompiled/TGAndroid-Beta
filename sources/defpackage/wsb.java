package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class wsb extends OrientationHelper {
    public final ysb a;

    public wsb(ysb ysbVar) {
        this.a = ysbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        ysb ysbVar = this.a;
        if (!ysbVar.x) {
            ysbVar.f();
        }
    }
}
