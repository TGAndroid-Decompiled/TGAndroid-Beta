package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class w3c extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        boolean z2;
        int i;
        x3c x3cVar = (x3c) view;
        boolean z3 = false;
        if (tacVar.s) {
            x3cVar.f();
        } else {
            Object obj = tacVar.H;
            if (obj == null) {
                if (tacVar.d == -2) {
                    x3cVar.c();
                } else {
                    if ((tacVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x3cVar.d(z2, tacVar.r, tacVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = tacVar.J;
                long j = tacVar.y;
                if (!z4) {
                    x3cVar.g(j, (TLRPC.TL_forumTopic) obj, tacVar.e);
                } else {
                    x3cVar.b(j, (TLRPC.TL_forumTopic) obj, tacVar.e);
                }
            }
        }
        if (svd.a(tacVar.z, 8)) {
            i = gl.M(10.0f);
        } else {
            i = 0;
        }
        x3cVar.M = i;
        if (hccVar != null && hccVar.k3 && x3cVar.s) {
            z3 = true;
        }
        x3cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new x3c(i, kqbVar, context);
    }
}
