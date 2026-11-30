package defpackage;

import org.telegram.messenger.voip.OrientationHelper;
public final class xqb extends OrientationHelper {
    public final zqb a;

    public xqb(zqb zqbVar) {
        this.a = zqbVar;
    }

    @Override
    public final void onOrientationUpdate(int i) {
        zqb zqbVar = this.a;
        if (!zqbVar.x) {
            zqbVar.f();
        }
    }
}
