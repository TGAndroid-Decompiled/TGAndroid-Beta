package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class xed extends kgd {
    public final IBinder h;
    public final xha n;

    public xed(xha xhaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = xhaVar;
    }

    @Override
    public final void b() {
        zed zedVar = (zed) this.n.b;
        zedVar.n = (IInterface) zedVar.i.a(this.h);
        igd igdVar = zedVar.b;
        int i = 0;
        igdVar.b("linkToDeath", new Object[0]);
        try {
            zedVar.n.asBinder().linkToDeath(zedVar.k, 0);
        } catch (RemoteException e) {
            igdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        zedVar.g = false;
        ArrayList arrayList = zedVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        zedVar.d.clear();
    }
}
