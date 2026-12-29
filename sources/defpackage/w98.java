package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class w98 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        x98 x98Var = (x98) view;
        mkc mkcVar = (mkc) v6fVar.H;
        View.OnClickListener onClickListener = v6fVar.E;
        ule uleVar = x98Var.d;
        FrameLayout frameLayout = x98Var.e;
        cg0 cg0Var = x98Var.f;
        x98Var.w = mkcVar.id;
        long j = mkcVar.software_emoji_id;
        if (j != 0) {
            cg0Var.setAnimatedEmojiDrawable(cn.m(x98Var.c, j, null, 3));
            frameLayout.setBackground(null);
            cg0Var.setColorFilter(null);
            x98Var.a = false;
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        } else {
            int M = nm.M(4.0f);
            int i = yle.A6;
            ane.B(frameLayout, yle.Z(M, yle.q1(0.04f, yle.u0(i, uleVar))), ane.K(0.04f, i), uleVar);
            x98Var.a();
            cg0Var.setImageResource(2131232047);
            cg0Var.setScaleX(0.666f);
            cg0Var.setScaleY(0.666f);
            cg0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(mkcVar.name);
        TextView textView = x98Var.h;
        if (isEmpty) {
            textView.setText(fj6.M0(2131747160, null));
        } else {
            textView.setText(mkcVar.name);
        }
        int i2 = mkcVar.last_usage_date;
        TextView textView2 = x98Var.n;
        if (i2 != 0) {
            textView2.setText(fj6.a0(null, null, 2131747166, fj6.x(i2, false)));
        } else {
            textView2.setText(fj6.a0(null, null, 2131747179, fj6.x(mkcVar.date, false)));
        }
        x98Var.r.setOnClickListener(onClickListener);
        x98Var.s = z;
        x98Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new x98(i, uleVar, context);
    }
}
