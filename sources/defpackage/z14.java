package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class z14 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    public static tac i(TLRPC.StickerSetCovered stickerSetCovered, q14 q14Var, boolean z) {
        tac K = tac.K(z14.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        K.d = (int) (j2 ^ (j2 >>> 32));
        K.C = j;
        K.H = stickerSetCovered;
        K.I = q14Var;
        K.e = z;
        return K;
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        yp4 yp4Var = (yp4) view;
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            yp4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((q14) tacVar.I).e;
            yp4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            yp4Var.c.d(document, null, null, null, false, false);
        }
        yp4Var.a(tacVar.e, false);
    }

    @Override
    public final boolean c(tac tacVar, tac tacVar2) {
        if (tacVar.C == tacVar2.C && tacVar.e == tacVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        yp4 yp4Var = new yp4(context, kqbVar);
        yp4Var.setLayoutParams(new z99(gl.M(64.0f), -1));
        return yp4Var;
    }

    @Override
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.C == tacVar2.C) {
            return true;
        }
        return false;
    }
}
