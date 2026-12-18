package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ysa extends yqc {
    static {
        yqc.h(new yqc());
    }

    public static zqc i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        zqc M = zqc.M(ysa.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        zsa zsaVar = (zsa) view;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        CharSequence charSequence3 = zqcVar.o;
        View.OnClickListener onClickListener = zqcVar.E;
        CharSequence charSequence4 = zqcVar.p;
        View.OnClickListener onClickListener2 = zqcVar.F;
        f71 f71Var = zsaVar.e;
        mi6 mi6Var = zsaVar.b;
        int i = 0;
        mi6Var.setText(m14.m(charSequence, mi6Var.getPaint().getFontMetricsInt(), false, null, 0));
        mi6 mi6Var2 = zsaVar.c;
        mi6Var2.setText(m14.m(charSequence2, mi6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        f71 f71Var2 = zsaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        f71Var2.setVisibility(i);
        f71Var2.setText(charSequence3);
        f71Var2.setOnClickListener(onClickListener);
        f71Var.setText(charSequence4);
        f71Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new zsa(context, f6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
