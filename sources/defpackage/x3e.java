package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class x3e implements ServiceConnection {
    public final int a;
    public final sg0 b;

    public x3e(sg0 sg0Var, int i) {
        this.b = sg0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rfd rfdVar;
        sg0 sg0Var = this.b;
        if (iBinder == null) {
            sg0Var.z();
            return;
        }
        synchronized (sg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof rfd)) {
                rfdVar = (rfd) queryLocalInterface;
            } else {
                rfdVar = new rfd(iBinder);
            }
            sg0Var.n = rfdVar;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        pge pgeVar = new pge(sg0Var2, 0, null);
        bmd bmdVar = sg0Var2.k;
        bmdVar.sendMessage(bmdVar.obtainMessage(7, i, -1, pgeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        sg0 sg0Var = this.b;
        synchronized (sg0Var.m) {
            sg0Var.n = null;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        bmd bmdVar = sg0Var2.k;
        bmdVar.sendMessage(bmdVar.obtainMessage(6, i, 1));
    }
}
