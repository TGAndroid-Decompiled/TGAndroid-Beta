package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wkc extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        xkc xkcVar = (xkc) view;
        boolean z3 = false;
        if (yrcVar.s) {
            xkcVar.e();
        } else {
            Object obj = yrcVar.H;
            if (obj == null) {
                if (yrcVar.C == -2) {
                    xkcVar.b(yrcVar.r, yrcVar.e);
                } else {
                    if ((yrcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xkcVar.c(z2, yrcVar.r, yrcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                if (!yrcVar.J) {
                    xkcVar.f((TLRPC.TL_forumTopic) obj, yrcVar.e);
                } else {
                    xkcVar.a(yrcVar.y, (TLRPC.TL_forumTopic) obj, yrcVar.e);
                }
            }
        }
        if (ptcVar != null && ptcVar.n3 && xkcVar.I) {
            z3 = true;
        }
        xkcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new xkc(i, z6cVar, context);
    }
}
