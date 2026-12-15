package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
public final class y78 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        z78 z78Var = (z78) view;
        TL_account.Passkey passkey = (TL_account.Passkey) gicVar.H;
        View.OnClickListener onClickListener = gicVar.E;
        yxb yxbVar = z78Var.d;
        FrameLayout frameLayout = z78Var.e;
        mf0 mf0Var = z78Var.f;
        z78Var.w = passkey.id;
        long j = passkey.software_emoji_id;
        if (j != 0) {
            mf0Var.setAnimatedEmojiDrawable(qm.m(z78Var.c, j, null, 3));
            frameLayout.setBackground(null);
            mf0Var.setColorFilter(null);
            z78Var.a = false;
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            int M = bm.M(4.0f);
            int i = cyb.A6;
            ezb.B(frameLayout, cyb.Y(M, cyb.p1(0.04f, cyb.u0(i, yxbVar))), ezb.K(0.04f, i), yxbVar);
            z78Var.a();
            mf0Var.setImageResource(2131232042);
            mf0Var.setScaleX(0.666f);
            mf0Var.setScaleY(0.666f);
            mf0Var.setAnimatedEmojiDrawable(null);
        }
        boolean isEmpty = TextUtils.isEmpty(passkey.name);
        TextView textView = z78Var.h;
        if (isEmpty) {
            textView.setText(hi6.M0(2131747270, null));
        } else {
            textView.setText(passkey.name);
        }
        int i2 = passkey.last_usage_date;
        TextView textView2 = z78Var.n;
        if (i2 != 0) {
            textView2.setText(hi6.a0(null, null, 2131747276, hi6.x(i2, false)));
        } else {
            textView2.setText(hi6.a0(null, null, 2131747289, hi6.x(passkey.date, false)));
        }
        z78Var.r.setOnClickListener(onClickListener);
        z78Var.s = z;
        z78Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new z78(i, yxbVar, context);
    }
}
