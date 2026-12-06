package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yna implements fh5 {
    public final oqa a;

    public yna(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final void a(gh5 gh5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        gh5Var.presentFragment(new gw1(bundle), true);
        cpa cpaVar = this.a.S;
        e eVar = cpaVar.r.y1;
        if (cpaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(cpaVar.n, true);
            cpaVar.n = 0;
        }
        cpaVar.d.clear();
        cpaVar.e = false;
        cpaVar.h = false;
        cpaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(cpaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
