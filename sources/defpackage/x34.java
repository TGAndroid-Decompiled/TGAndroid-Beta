package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class x34 implements View.OnClickListener {
    public final boolean[] a;
    public final oo6 b;
    public final h6 c;

    public x34(h6 h6Var, boolean[] zArr, oo6 oo6Var) {
        this.c = h6Var;
        this.a = zArr;
        this.b = oo6Var;
    }

    @Override
    public final void onClick(View view) {
        a44 a44Var = (a44) this.c.b;
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        de[] deVarArr = {new de(3, null, a44Var.G.getContext())};
        TLRPC.TL_messages_getEmojiURL tL_messages_getEmojiURL = new TLRPC.TL_messages_getEmojiURL();
        a54 a54Var = a44Var.G;
        String str = a44Var.x;
        if (str == null) {
            str = a54Var.X0[0];
        }
        tL_messages_getEmojiURL.lang_code = str;
        bm.g3(new cl7(this, deVarArr, ConnectionsManager.getInstance(a54Var.d1).sendRequest(tL_messages_getEmojiURL, new no0(this, deVarArr, this.b, (byte) 23)), (byte) 24), 1000L);
    }
}
