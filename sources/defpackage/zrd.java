package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
public final class zrd extends mtd {
    public final IBinder h;
    public final nra n;

    public zrd(nra nraVar, IBinder iBinder) {
        this.h = iBinder;
        this.n = nraVar;
    }

    @Override
    public final void b() {
        bsd bsdVar = (bsd) this.n.b;
        bsdVar.n = (IInterface) bsdVar.i.a(this.h);
        ktd ktdVar = bsdVar.b;
        int i = 0;
        ktdVar.b("linkToDeath", new Object[0]);
        try {
            bsdVar.n.asBinder().linkToDeath(bsdVar.k, 0);
        } catch (RemoteException e) {
            ktdVar.a(e, "linkToDeath failed", new Object[0]);
        }
        bsdVar.g = false;
        ArrayList arrayList = bsdVar.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        bsdVar.d.clear();
    }
}
