package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class w9d extends n8d implements h15, i15 {
    public static final rs5 l = bad.a;
    public final Context c;
    public final jb9 d;
    public final rs5 e;
    public final Set f;
    public final f0c i;
    public jna j;
    public k9d k;

    public w9d(Context context, jb9 jb9Var, f0c f0cVar) {
        super((byte) 1);
        this.c = context;
        this.d = jb9Var;
        this.i = f0cVar;
        this.f = (Set) f0cVar.a;
        this.e = l;
    }

    @Override
    public final void U(qad qadVar) {
        this.d.post(new ftd((Object) this, (Object) qadVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(ft2 ft2Var) {
        this.k.b(ft2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        k9d k9dVar = this.k;
        i9d i9dVar = (i9d) k9dVar.f.s.get(k9dVar.b);
        if (i9dVar != null) {
            if (i9dVar.k) {
                i9dVar.k(new ft2(17, null, null));
            } else {
                i9dVar.onConnectionSuspended(i);
            }
        }
    }
}
