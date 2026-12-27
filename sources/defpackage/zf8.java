package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zf8 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ag8 ag8Var = (ag8) view;
        m6c m6cVar = (m6c) lceVar.H;
        View.OnClickListener onClickListener = lceVar.E;
        krd krdVar = ag8Var.d;
        FrameLayout frameLayout = ag8Var.e;
        vg0 vg0Var = ag8Var.f;
        ag8Var.w = m6cVar.id;
        long j = m6cVar.software_emoji_id;
        if (j != 0) {
            vg0Var.setAnimatedEmojiDrawable(pn.m(ag8Var.c, j, null, 3));
            frameLayout.setBackground(null);
            vg0Var.setColorFilter(null);
            ag8Var.a = false;
            vg0Var.setScaleX(1.0f);
            vg0Var.setScaleY(1.0f);
        } else {
            int M = an.M(4.0f);
            int i = ord.A6;
            qsd.B(frameLayout, ord.Z(M, ord.q1(0.04f, ord.u0(i, krdVar))), qsd.K(0.04f, i), krdVar);
            ag8Var.a();
            vg0Var.setImageResource(2131232047);
            vg0Var.setScaleX(0.666f);
            vg0Var.setScaleY(0.666f);
            vg0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(m6cVar.name);
        TextView textView = ag8Var.h;
        if (isEmpty) {
            textView.setText(qo6.M0(2131747193, null));
        } else {
            textView.setText(m6cVar.name);
        }
        int i2 = m6cVar.last_usage_date;
        TextView textView2 = ag8Var.n;
        if (i2 != 0) {
            textView2.setText(qo6.a0(null, null, 2131747199, qo6.x(i2, false)));
        } else {
            textView2.setText(qo6.a0(null, null, 2131747212, qo6.x(m6cVar.date, false)));
        }
        ag8Var.r.setOnClickListener(onClickListener);
        ag8Var.s = z;
        ag8Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new ag8(i, krdVar, context);
    }
}
