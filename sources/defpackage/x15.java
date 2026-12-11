package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x15 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        vaa vaaVar = (vaa) view;
        TLRPC.Chat chat = (TLRPC.Chat) ggcVar.H;
        vaaVar.h(chat.participants_count, chat);
        vaaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        vaa vaaVar = new vaa(context, false, false, ewbVar, false);
        vaaVar.setCellBackgroundVisible(false);
        return vaaVar;
    }
}
