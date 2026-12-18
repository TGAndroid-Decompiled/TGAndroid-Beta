package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xuc extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        zqc M = zqc.M(xuc.class);
        M.H = tLObject;
        if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.Chat) {
            j = -((TLRPC.Chat) tLObject).id;
        } else {
            j = 0;
        }
        M.y = j;
        M.m = str;
        if (z) {
            charSequence = on6.M0(2131750460, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        wuc wucVar = (wuc) view;
        wucVar.getClass();
        int i = j6c.s6;
        f6c f6cVar = wucVar.f0;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.Rl, f6cVar);
        if (zqcVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        wucVar.e0 = true;
        wucVar.U = u0;
        wucVar.V = u02;
        if (zqcVar.H != null) {
            z2 = false;
        }
        wucVar.h0 = z2;
        if (z2 && wucVar.g0 == null) {
            wucVar.g0 = bvc.k(wucVar.getContext(), f6cVar);
        }
        wucVar.d(zqcVar.H, zqcVar.m, zqcVar.n, z);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.y == zqcVar2.y && zqcVar.e == zqcVar2.e && TextUtils.equals(zqcVar.n, zqcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new wuc(context, f6cVar);
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.y == zqcVar2.y) {
            return true;
        }
        return false;
    }
}
