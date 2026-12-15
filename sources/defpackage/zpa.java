package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zpa implements gj5 {
    public final rsa a;

    public zpa(rsa rsaVar) {
        this.a = rsaVar;
    }

    @Override
    public final void a(hj5 hj5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        hj5Var.presentFragment(new gw1(bundle), true);
        era eraVar = this.a.S;
        e eVar = eraVar.r.y1;
        if (eraVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(eraVar.n, true);
            eraVar.n = 0;
        }
        eraVar.d.clear();
        eraVar.e = false;
        eraVar.h = false;
        eraVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(eraVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
