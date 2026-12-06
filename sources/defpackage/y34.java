package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class y34 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    public static yfc i(TLRPC.StickerSetCovered stickerSetCovered, p34 p34Var, boolean z) {
        yfc L = yfc.L(y34.class);
        long j = stickerSetCovered.set.id;
        long j2 = 1 + j;
        L.d = (int) (j2 ^ (j2 >>> 32));
        L.C = j;
        L.H = stickerSetCovered;
        L.I = p34Var;
        L.e = z;
        return L;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        es4 es4Var = (es4) view;
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            es4Var.setPack((TLRPC.TL_messages_stickerSet) obj);
        } else if (obj instanceof TLRPC.StickerSetCovered) {
            TLRPC.Document document = ((p34) yfcVar.I).e;
            es4Var.d.setText(((TLRPC.StickerSetCovered) obj).set.short_name);
            es4Var.c.d(document, null, null, null, false, false);
        }
        es4Var.a(yfcVar.e, false);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.C == yfcVar2.C && yfcVar.e == yfcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        es4 es4Var = new es4(context, nvbVar);
        es4Var.setLayoutParams(new qe9(ul.M(64.0f), -1));
        return es4Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.C == yfcVar2.C) {
            return true;
        }
        return false;
    }
}
