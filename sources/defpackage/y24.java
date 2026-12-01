package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class y24 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    public static cdc i(TLRPC.StickerSetCovered stickerSetCovered, p24 p24Var, boolean z) {
        cdc K = cdc.K(y24.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        K.d = (int) (j2 ^ (j2 >>> 32));
        K.C = j;
        K.H = stickerSetCovered;
        K.I = p24Var;
        K.e = z;
        return K;
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        zq4 zq4Var = (zq4) view;
        Object obj = cdcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            zq4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((p24) cdcVar.I).e;
            zq4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            zq4Var.c.d(document, null, null, null, false, false);
        }
        zq4Var.a(cdcVar.e, false);
    }

    @Override
    public final boolean c(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.C == cdcVar2.C && cdcVar.e == cdcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        zq4 zq4Var = new zq4(context, vsbVar);
        zq4Var.setLayoutParams(new hc9(gl.M(64.0f), -1));
        return zq4Var;
    }

    @Override
    public final boolean e(cdc cdcVar, cdc cdcVar2) {
        if (cdcVar.C == cdcVar2.C) {
            return true;
        }
        return false;
    }
}
