package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class yjc extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        int i;
        zjc zjcVar = (zjc) view;
        boolean z3 = false;
        if (zqcVar.s) {
            zjcVar.f();
        } else {
            Object obj = zqcVar.H;
            if (obj == null) {
                if (zqcVar.d == -2) {
                    zjcVar.c();
                } else {
                    if ((zqcVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zjcVar.d(z2, zqcVar.r, zqcVar.e);
                }
            } else if (obj instanceof TLRPC.TL_forumTopic) {
                boolean z4 = zqcVar.J;
                long j = zqcVar.y;
                if (!z4) {
                    zjcVar.g(j, (TLRPC.TL_forumTopic) obj, zqcVar.e);
                } else {
                    zjcVar.b(j, (TLRPC.TL_forumTopic) obj, zqcVar.e);
                }
            }
        }
        if (dfe.a(zqcVar.z, 8)) {
            i = cm.M(10.0f);
        } else {
            i = 0;
        }
        zjcVar.P = i;
        if (qscVar != null && qscVar.o3 && zjcVar.s) {
            z3 = true;
        }
        zjcVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new zjc(i, f6cVar, context);
    }
}
