package defpackage;

import android.content.Context;
import android.view.View;
public final class yb8 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        zb8 zb8Var = (zb8) view;
        dmc dmcVar = (dmc) d3fVar.H;
        q45 q45Var = zb8Var.h;
        m45 m45Var = zb8Var.e;
        zb8Var.a = dmcVar.gift.id;
        zb8Var.setPadding(0, 0, 0, 0);
        zb8Var.c(dmcVar.gift.getDocument(), dmcVar.gift);
        zb8Var.b = (rpc) o5b.i(dmcVar.gift.attributes, rpc.class);
        zb8Var.c = (xpc) o5b.i(dmcVar.gift.attributes, xpc.class);
        m45Var.d(zb8Var.b);
        m45Var.e(zb8Var.c);
        if (q45Var != null) {
            q45Var.setBackdrop(zb8Var.b);
            String concat = "#".concat(ki6.E(dmcVar.gift.num, ','));
            q45Var.b = concat;
            q45Var.a.h(9, concat, false);
        }
        zb8Var.b(d3fVar.e, false);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new zb8(wieVar, context, true);
    }
}
