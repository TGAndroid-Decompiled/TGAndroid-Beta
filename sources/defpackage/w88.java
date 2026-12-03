package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class w88 extends y6a {
    public final z88 f2;
    public final o6a[] g2;
    public final a98 h2;

    public w88(a98 a98Var, e eVar, Context context, Integer num, int i, stb stbVar, int i2, int i3, z88 z88Var, o6a[] o6aVarArr) {
        super(eVar, context, true, num, i, true, stbVar, i2, i3);
        this.h2 = a98Var;
        this.f2 = z88Var;
        this.g2 = o6aVarArr;
    }

    @Override
    public final float getScrimDrawableTranslationY() {
        return 0.0f;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        long longValue;
        a98 a98Var = this.h2;
        if (tL_starGiftUnique != null) {
            if (!a98Var.n0) {
                TLRPC.PeerColor peerColor = tL_starGiftUnique.peer_color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    a98Var.s = (TLRPC.TL_peerColorCollectible) peerColor;
                    a98Var.r = null;
                } else {
                    return;
                }
            } else {
                a98Var.s = null;
                a98Var.r = ah7.p0(tL_starGiftUnique);
            }
            a98Var.J = null;
            a98Var.h = -1;
        } else {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            a98Var.n = longValue;
            a98Var.r = null;
            a98Var.s = null;
            a98Var.J = null;
        }
        this.f2.b(true);
        a98Var.j(true);
        a98Var.i();
        a98Var.f(true);
        o6a o6aVar = this.g2[0];
        if (o6aVar != null) {
            a98Var.p0 = null;
            o6aVar.dismiss();
        }
    }
}
