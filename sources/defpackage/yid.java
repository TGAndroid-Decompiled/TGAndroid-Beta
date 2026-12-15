package defpackage;

import android.os.Bundle;
public final class yid implements f65, g65 {
    public final ap a;
    public final boolean b;
    public hhd c;

    public yid(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        j7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        j7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        hhd hhdVar = this.c;
        hhdVar.a.lock();
        try {
            hhdVar.m.h1(mv2Var, apVar, z);
        } finally {
            hhdVar.a.unlock();
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        j7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
