package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class zdc extends r3a {
    public final kec f;

    public zdc(kec kecVar, Context context, ewb ewbVar) {
        super(context, 14.0f, ewbVar);
        this.f = kecVar;
    }

    @Override
    public final void a(String str) {
        hdb hdbVar = this.f.w;
        gdb gdbVar = hdbVar.T;
        int i = hdbVar.c;
        if (hdbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(hdbVar.O, true);
            hdbVar.O = 0;
        }
        if (hdbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(hdbVar.P, true);
            hdbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            hdbVar.S = null;
            hdbVar.G.clear();
            hdbVar.J.clear();
            hdbVar.F.clear();
            hdbVar.e.b(false);
            hdbVar.f();
        } else {
            hdbVar.S = str.toLowerCase();
        }
        am.r(gdbVar);
        am.g3(gdbVar, 300L);
    }
}
