package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x8c extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        int i;
        y8c y8cVar = (y8c) view;
        boolean z3 = false;
        if (yfcVar.s) {
            y8cVar.f();
        } else {
            Object obj = yfcVar.H;
            if (obj == null) {
                if (yfcVar.d == -2) {
                    y8cVar.c();
                } else {
                    if ((yfcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y8cVar.d(z2, yfcVar.r, yfcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = yfcVar.J;
                long j = yfcVar.y;
                if (!z4) {
                    y8cVar.g(j, (TLRPC.TL_forumTopic) obj, yfcVar.e);
                } else {
                    y8cVar.b(j, (TLRPC.TL_forumTopic) obj, yfcVar.e);
                }
            }
        }
        if (v1e.a(yfcVar.z, 8)) {
            i = ul.M(10.0f);
        } else {
            i = 0;
        }
        y8cVar.M = i;
        if (mhcVar != null && mhcVar.l3 && y8cVar.s) {
            z3 = true;
        }
        y8cVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new y8c(i, nvbVar, context);
    }
}
