package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class zja implements pg5, zka {
    public final tla a;

    public zja(tla tlaVar) {
        this.a = tlaVar;
    }

    @Override
    public final c8 A(String str) {
        woa woaVar = this.a.h;
        return woaVar.d(0, 0, null, str, true, true, woaVar.q0);
    }

    @Override
    public final void h(qg5 qg5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        qg5Var.presentFragment(new wu1(bundle), true);
        pka pkaVar = this.a.I;
        e eVar = pkaVar.r.k1;
        if (pkaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(pkaVar.n, true);
            pkaVar.n = 0;
        }
        pkaVar.d.clear();
        pkaVar.e = false;
        pkaVar.h = false;
        pkaVar.E(0L);
        s8d b2 = eVar.getMessagesController().b2(Long.valueOf(pkaVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().i3(b2, eVar.getClassGuid(), true, null);
        }
    }

    @Override
    public final c8 p0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        tla tlaVar = this.a;
        c8 e = tlaVar.h.e(0, i, str);
        if (z) {
            int i2 = ave.j7;
            e.d(tlaVar.e0(i2), tlaVar.e0(i2));
        }
        e.setOnClickListener(new qw2(this, z2, runnable));
        return e;
    }

    @Override
    public final void t() {
        this.a.h.a(-1);
    }
}
