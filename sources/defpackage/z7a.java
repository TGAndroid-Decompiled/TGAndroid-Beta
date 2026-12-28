package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class z7a implements re, oe9 {
    public final v9a a;

    public z7a(v9a v9aVar) {
        this.a = v9aVar;
    }

    @Override
    public final void c() {
        this.a.k();
    }

    @Override
    public final void u(ze zeVar, int i) {
        v9a v9aVar = this.a;
        int i2 = v9aVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod<>(), null);
        sy6 e0 = sy6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new fy6(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        v9aVar.A(false, true, true);
    }
}
