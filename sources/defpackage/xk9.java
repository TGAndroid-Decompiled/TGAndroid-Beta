package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
public final class xk9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        yk9 yk9Var = (yk9) view;
        tpc tpcVar = (tpc) d3fVar.H;
        int i = d3fVar.A;
        String str = (String) d3fVar.m;
        boolean z2 = d3fVar.e;
        sa9 sa9Var = yk9Var.c;
        wk9 wk9Var = yk9Var.g0;
        if (wk9Var == null || yk9Var.f0 != tpcVar.document.id) {
            yk9Var.f0 = tpcVar.document.id;
            if (wk9Var != null) {
                wk9Var.o(sa9Var);
            }
            yk9Var.g0 = new cn(3, yk9Var.e0, tpcVar.document);
        }
        if (sa9Var.isAttachedToWindow()) {
            yk9Var.g0.b(sa9Var);
        }
        SpannableStringBuilder spannableStringBuilder = tpcVar.name;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder = nm.y1(spannableStringBuilder, str, yk9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
            spannableStringBuilder2.append((CharSequence) "  ");
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) Integer.toString(i));
            spannableStringBuilder2.setSpan(new a3f(nm.o()), length, spannableStringBuilder2.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        yk9Var.k(spannableStringBuilder, 0, yk9Var.g0);
        yk9Var.setChecked(z2);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new yk9(i, wieVar, context);
    }
}
