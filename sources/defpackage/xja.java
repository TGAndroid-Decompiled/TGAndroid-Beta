package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xja extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        yja yjaVar = (yja) view;
        yjaVar.setUser((TLRPC.User) zqcVar.H);
        yjaVar.c(zqcVar.e, false);
        yjaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new yja(context, true, false, f6cVar, false);
    }
}
