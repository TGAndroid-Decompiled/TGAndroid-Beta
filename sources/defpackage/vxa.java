package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vxa implements bo5 {
    public final m0b a;

    public vxa(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final void a(co5 co5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        co5Var.presentFragment(new zw1(bundle), true);
        zya zyaVar = this.a.I;
        e eVar = zyaVar.r.i1;
        if (zyaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(zyaVar.n, true);
            zyaVar.n = 0;
        }
        zyaVar.d.clear();
        zyaVar.e = false;
        zyaVar.h = false;
        zyaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(zyaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
