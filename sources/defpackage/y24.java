package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class y24 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    public static hdc i(TLRPC.StickerSetCovered stickerSetCovered, p24 p24Var, boolean z) {
        hdc L = hdc.L(y24.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = p24Var;
        L.e = z;
        return L;
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        zq4 zq4Var = (zq4) view;
        Object obj = hdcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            zq4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((p24) hdcVar.I).e;
            zq4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            zq4Var.c.d(document, null, null, null, false, false);
        }
        zq4Var.a(hdcVar.e, false);
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.C == hdcVar2.C && hdcVar.e == hdcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        zq4 zq4Var = new zq4(context, atbVar);
        zq4Var.setLayoutParams(new lc9(gl.M(64.0f), -1));
        return zq4Var;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        if (hdcVar.C == hdcVar2.C) {
            return true;
        }
        return false;
    }
}
