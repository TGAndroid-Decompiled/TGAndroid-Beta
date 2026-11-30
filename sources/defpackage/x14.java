package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class x14 implements View.OnClickListener {
    public final boolean[] a;
    public final pdd b;
    public final g6 c;

    public x14(g6 g6Var, boolean[] zArr, pdd pddVar) {
        this.c = g6Var;
        this.a = zArr;
        this.b = pddVar;
    }

    @Override
    public final void onClick(View view) {
        a24 a24Var = (a24) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        id[] idVarArr = {new id(3, null, a24Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        a34 a34Var = a24Var.G;
        String str = a24Var.x;
        if (str == null) {
            str = a34Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        hl.e3(new lh7(this, idVarArr, ConnectionsManager.getInstance(a34Var.d1).sendRequest(tL_messages_getEmojiURL, new fn0(this, idVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
