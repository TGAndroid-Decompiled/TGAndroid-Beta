package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class z6h implements ServiceConnection {
    public final int a;
    public final bi0 b;

    public z6h(bi0 bi0Var, int i) {
        this.b = bi0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ajg ajgVar;
        bi0 bi0Var = this.b;
        if (iBinder == null) {
            bi0Var.z();
            return;
        }
        synchronized (bi0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ajg)) {
                ajgVar = (ajg) queryLocalInterface;
            } else {
                ajgVar = new ajg(iBinder);
            }
            bi0Var.n = ajgVar;
        }
        bi0 bi0Var2 = this.b;
        int i = this.a;
        qjh qjhVar = new qjh(bi0Var2, 0, null);
        gpg gpgVar = bi0Var2.k;
        gpgVar.sendMessage(gpgVar.obtainMessage(7, i, -1, qjhVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        bi0 bi0Var = this.b;
        synchronized (bi0Var.m) {
            bi0Var.n = null;
        }
        bi0 bi0Var2 = this.b;
        int i = this.a;
        gpg gpgVar = bi0Var2.k;
        gpgVar.sendMessage(gpgVar.obtainMessage(6, i, 1));
    }
}
