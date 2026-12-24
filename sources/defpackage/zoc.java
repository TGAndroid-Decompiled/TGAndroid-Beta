package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class zoc extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(int i, String str, String str2, String str3, xoc xocVar) {
        return j(i, str, str2, str3, xocVar, false, null, null);
    }

    public static htc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        htc M = htc.M(zoc.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = a0Var;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        View.OnClickListener onClickListener;
        apc apcVar = (apc) view;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        CharSequence charSequence3 = htcVar.o;
        View.OnClickListener onClickListener2 = htcVar.E;
        boolean z2 = htcVar.e;
        View.OnClickListener onClickListener3 = htcVar.F;
        Object obj = htcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        apcVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (TextUtils.equals(htcVar.m, htcVar2.m) && TextUtils.equals(htcVar.n, htcVar2.n) && TextUtils.equals(htcVar.o, htcVar2.o) && htcVar.F == htcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new apc(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
