package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class xfd extends oed implements n55, o55 {
    public static final cx5 l = cgd.a;
    public final Context c;
    public final vg9 d;
    public final cx5 e;
    public final Set f;
    public final qg4 i;
    public wsa j;
    public lfd k;

    public xfd(Context context, vg9 vg9Var, qg4 qg4Var) {
        super((byte) 1);
        this.c = context;
        this.d = vg9Var;
        this.i = qg4Var;
        this.f = (Set) qg4Var.b;
        this.e = l;
    }

    @Override
    public final void U(rgd rgdVar) {
        this.d.post(new jzd((Object) this, (Object) rgdVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(av2 av2Var) {
        this.k.b(av2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        lfd lfdVar = this.k;
        jfd jfdVar = (jfd) lfdVar.f.s.get(lfdVar.b);
        if (jfdVar != null) {
            if (jfdVar.k) {
                jfdVar.k(new av2(17, null, null));
            } else {
                jfdVar.onConnectionSuspended(i);
            }
        }
    }
}
