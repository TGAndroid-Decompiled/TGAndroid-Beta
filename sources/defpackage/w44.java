package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class w44 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    public static d3f i(rrc rrcVar, n44 n44Var, boolean z) {
        d3f M = d3f.M(w44.class);
        long j = rrcVar.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = rrcVar;
        M.I = n44Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        tt4 tt4Var = (tt4) view;
        Object obj = d3fVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            tt4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof rrc) {
            TLRPC.Document document = ((n44) d3fVar.I).e;
            tt4Var.d.setText(((rrc) obj).set.short_name);
            tt4Var.c.d(document, null, null, null, false, false);
        }
        tt4Var.a(d3fVar.e, false);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.C == d3fVar2.C && d3fVar.e == d3fVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        tt4 tt4Var = new tt4(context, wieVar);
        tt4Var.setLayoutParams(new wf9(nm.M(64.0f), -1));
        return tt4Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.C == d3fVar2.C) {
            return true;
        }
        return false;
    }
}
