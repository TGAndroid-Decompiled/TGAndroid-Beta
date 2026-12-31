package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class zcg extends meg {
    public final IBinder h;
    public final pca n;

    public zcg(pca pcaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = pcaVar;
    }

    @Override
    public final void b() {
        bdg bdgVar = (bdg) this.n.b;
        bdgVar.n = (IInterface) bdgVar.i.a(this.h);
        keg kegVar = bdgVar.b;
        int i = 0;
        kegVar.b("linkToDeath", new Object[0]);
        try {
            bdgVar.n.asBinder().linkToDeath(bdgVar.k, 0);
        } catch (RemoteException e) {
            kegVar.a(e, "linkToDeath failed", new Object[0]);
        }
        bdgVar.g = false;
        ArrayList arrayList = bdgVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        bdgVar.d.clear();
    }
}
