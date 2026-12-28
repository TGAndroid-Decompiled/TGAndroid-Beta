package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class xja extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(String str, CharSequence charSequence, String str2, View.OnClickListener onClickListener, CharSequence charSequence2, View.OnClickListener onClickListener2) {
        d3f M = d3f.M(xja.class);
        M.m = str;
        M.n = charSequence;
        M.o = str2;
        M.E = onClickListener;
        M.p = charSequence2;
        M.F = onClickListener2;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        yja yjaVar = (yja) view;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        CharSequence charSequence3 = d3fVar.o;
        View.OnClickListener onClickListener = d3fVar.E;
        CharSequence charSequence4 = d3fVar.p;
        View.OnClickListener onClickListener2 = d3fVar.F;
        v61 v61Var = yjaVar.e;
        kd6 kd6Var = yjaVar.b;
        int i = 0;
        kd6Var.setText(nz3.m(charSequence, kd6Var.getPaint().getFontMetricsInt(), false, null, 0));
        kd6 kd6Var2 = yjaVar.c;
        kd6Var2.setText(nz3.m(charSequence2, kd6Var2.getPaint().getFontMetricsInt(), false, null, 0));
        v61 v61Var2 = yjaVar.d;
        if (TextUtils.isEmpty(charSequence3)) {
            i = 8;
        }
        v61Var2.setVisibility(i);
        v61Var2.setText(charSequence3);
        v61Var2.setOnClickListener(onClickListener);
        v61Var.setText(charSequence4);
        v61Var.setOnClickListener(onClickListener2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new yja(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
