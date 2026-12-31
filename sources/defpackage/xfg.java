package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class xfg {
    public final byte a;
    public final er2 b;

    public xfg(er2 er2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(er2Var);
                this.b = er2Var;
                return;
            default:
                Objects.requireNonNull(er2Var);
                this.b = er2Var;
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
        er2 er2Var = this.b;
        switch (b) {
            case 0:
                qqf qqfVar = (qqf) er2Var.a;
                o2a o2aVar = (o2a) qqfVar.b;
                t9i t9iVar = (t9i) qqfVar.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = t9iVar.R();
                    hug.b(R, bundle);
                    t9iVar.V(R, 2);
                    dvg.b(bundle, null);
                    Parcel Q = t9iVar.Q(t9iVar.R(), 8);
                    jo5 T = nw7.T(Q.readStrongBinder());
                    Q.recycle();
                    qqfVar.d = (View) nw7.U(T);
                    o2aVar.removeAllViews();
                    o2aVar.addView((View) qqfVar.d);
                    return;
                } catch (RemoteException e) {
                    scg.j(e);
                    return;
                }
            default:
                qqf qqfVar2 = (qqf) er2Var.a;
                qqfVar2.getClass();
                try {
                    t9i t9iVar2 = (t9i) qqfVar2.c;
                    t9iVar2.V(t9iVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    scg.j(e2);
                    return;
                }
        }
    }
}
