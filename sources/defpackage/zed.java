package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class zed extends mgd {
    public final IBinder h;
    public final zha n;

    public zed(zha zhaVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = zhaVar;
    }

    @Override
    public final void b() {
        bfd bfdVar = (bfd) this.n.b;
        bfdVar.n = (IInterface) bfdVar.i.a(this.h);
        kgd kgdVar = bfdVar.b;
        int i = 0;
        kgdVar.b("linkToDeath", new Object[0]);
        try {
            bfdVar.n.asBinder().linkToDeath(bfdVar.k, 0);
        } catch (RemoteException e) {
            kgdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        bfdVar.g = false;
        ArrayList arrayList = bfdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        bfdVar.d.clear();
    }
}
