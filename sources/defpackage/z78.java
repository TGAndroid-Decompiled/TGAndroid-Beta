package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class z78 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        a88 a88Var = (a88) view;
        TL_account.Passkey passkey = (TL_account.Passkey) iicVar.H;
        View.OnClickListener onClickListener = iicVar.E;
        ayb aybVar = a88Var.d;
        FrameLayout frameLayout = a88Var.e;
        mf0 mf0Var = a88Var.f;
        a88Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            mf0Var.setAnimatedEmojiDrawable(qm.m(a88Var.c, j, null, 3));
            frameLayout.setBackground(null);
            mf0Var.setColorFilter(null);
            a88Var.a = false;
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = eyb.A6;
            gzb.B(frameLayout, eyb.Y(M, eyb.p1(0.04f, eyb.u0(i, aybVar))), gzb.K(0.04f, i), aybVar);
            a88Var.a();
            mf0Var.setImageResource(2131232042);
            mf0Var.setScaleX(0.666f);
            mf0Var.setScaleY(0.666f);
            mf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = a88Var.h;
        if (isEmpty) {
            textView.setText(ii6.M0(2131747270, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = a88Var.n;
        if (i2 != 0) {
            textView2.setText(ii6.a0(null, null, 2131747276, ii6.x(i2, false)));
        } else {
            textView2.setText(ii6.a0(null, null, 2131747289, ii6.x(passkey.date, false)));
        }
        a88Var.r.setOnClickListener(onClickListener);
        a88Var.s = z;
        a88Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new a88(i, aybVar, context);
    }
}
