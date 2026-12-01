package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class z24 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    public static fdc i(TLRPC.StickerSetCovered stickerSetCovered, q24 q24Var, boolean z) {
        fdc L = fdc.L(z24.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = q24Var;
        L.e = z;
        return L;
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ar4 ar4Var = (ar4) view;
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            ar4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((q24) fdcVar.I).e;
            ar4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            ar4Var.c.d(document, null, null, null, false, false);
        }
        ar4Var.a(fdcVar.e, false);
    }

    @Override
    public final boolean c(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.C == fdcVar2.C && fdcVar.e == fdcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        ar4 ar4Var = new ar4(context, ysbVar);
        ar4Var.setLayoutParams(new kc9(gl.M(64.0f), -1));
        return ar4Var;
    }

    @Override
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        if (fdcVar.C == fdcVar2.C) {
            return true;
        }
        return false;
    }
}
