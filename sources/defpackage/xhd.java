package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class xhd {
    public final byte a;
    public final b8c b;

    public xhd(b8c b8cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(b8cVar);
                this.b = b8cVar;
                return;
            default:
                Objects.requireNonNull(b8cVar);
                this.b = b8cVar;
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
        b8c b8cVar = this.b;
        switch (b) {
            case 0:
                en9 en9Var = (en9) b8cVar.b;
                p7a p7aVar = (p7a) en9Var.b;
                ecf ecfVar = (ecf) en9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = ecfVar.R();
                    nwd.b(R, bundle);
                    ecfVar.V(R, 2);
                    jxd.b(bundle, null);
                    Parcel Q = ecfVar.Q(ecfVar.R(), 8);
                    mr5 T = kz7.T(Q.readStrongBinder());
                    Q.recycle();
                    en9Var.d = (View) kz7.U(T);
                    p7aVar.removeAllViews();
                    p7aVar.addView((View) en9Var.d);
                    return;
                } catch (RemoteException e) {
                    bbd.g(e);
                    return;
                }
            default:
                en9 en9Var2 = (en9) b8cVar.b;
                en9Var2.getClass();
                try {
                    ecf ecfVar2 = (ecf) en9Var2.c;
                    ecfVar2.V(ecfVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    bbd.g(e2);
                    return;
                }
        }
    }
}
