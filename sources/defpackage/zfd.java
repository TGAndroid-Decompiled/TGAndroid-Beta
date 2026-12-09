package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class zfd {
    public final byte a;
    public final d6c b;

    public zfd(d6c d6cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(d6cVar);
                this.b = d6cVar;
                return;
            default:
                Objects.requireNonNull(d6cVar);
                this.b = d6cVar;
                return;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 5;
        }
    }

    public final void b() {
        byte b = this.a;
        d6c d6cVar = this.b;
        switch (b) {
            case 0:
                kv9 kv9Var = (kv9) d6cVar.b;
                pu puVar = (pu) kv9Var.b;
                gaf gafVar = (gaf) kv9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = gafVar.R();
                    oud.b(R, bundle);
                    gafVar.V(R, 2);
                    kvd.b(bundle, null);
                    Parcel Q = gafVar.Q(gafVar.R(), 8);
                    nq5 T = uy7.T(Q.readStrongBinder());
                    Q.recycle();
                    kv9Var.d = (View) uy7.U(T);
                    puVar.removeAllViews();
                    puVar.addView((View) kv9Var.d);
                    return;
                } catch (RemoteException e) {
                    c9d.j(e);
                    return;
                }
            default:
                kv9 kv9Var2 = (kv9) d6cVar.b;
                kv9Var2.getClass();
                try {
                    gaf gafVar2 = (gaf) kv9Var2.c;
                    gafVar2.V(gafVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    c9d.j(e2);
                    return;
                }
        }
    }
}
