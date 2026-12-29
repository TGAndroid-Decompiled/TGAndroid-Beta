package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x44 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    public static v6f i(juc jucVar, o44 o44Var, boolean z) {
        v6f M = v6f.M(x44.class);
        long j = jucVar.set.id;
        long j2 = 1 + j;
        M.d = (int) (j2 ^ (j2 >>> 32));
        M.C = j;
        M.H = jucVar;
        M.I = o44Var;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ut4 ut4Var = (ut4) view;
        Object obj = v6fVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ut4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof juc) {
            TLRPC.Document document = ((o44) v6fVar.I).e;
            ut4Var.d.setText(((juc) obj).set.short_name);
            ut4Var.c.d(document, null, null, null, false, false);
        }
        ut4Var.a(v6fVar.e, false);
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.C == v6fVar2.C && v6fVar.e == v6fVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        ut4 ut4Var = new ut4(context, uleVar);
        ut4Var.setLayoutParams(new oh9(nm.M(64.0f), -1));
        return ut4Var;
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.C == v6fVar2.C) {
            return true;
        }
        return false;
    }
}
