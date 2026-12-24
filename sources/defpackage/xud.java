package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class xud {
    public final byte a;
    public final qv2 b;

    public xud(qv2 qv2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(qv2Var);
                this.b = qv2Var;
                return;
            default:
                Objects.requireNonNull(qv2Var);
                this.b = qv2Var;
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
        qv2 qv2Var = this.b;
        switch (b) {
            case 0:
                xh8 xh8Var = (xh8) qv2Var.a;
                wga wgaVar = (wga) xh8Var.b;
                xof xofVar = (xof) xh8Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = xofVar.R();
                    j9e.b(R, bundle);
                    xofVar.V(R, 2);
                    fae.b(bundle, null);
                    Parcel Q = xofVar.Q(xofVar.R(), 8);
                    lx5 T = a78.T(Q.readStrongBinder());
                    Q.recycle();
                    xh8Var.d = (View) a78.U(T);
                    wgaVar.removeAllViews();
                    wgaVar.addView((View) xh8Var.d);
                    return;
                } catch (RemoteException e) {
                    uod.k(e);
                    return;
                }
            default:
                xh8 xh8Var2 = (xh8) qv2Var.a;
                xh8Var2.getClass();
                try {
                    xof xofVar2 = (xof) xh8Var2.c;
                    xofVar2.V(xofVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    uod.k(e2);
                    return;
                }
        }
    }
}
