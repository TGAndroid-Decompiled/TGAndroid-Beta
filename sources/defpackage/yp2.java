package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class yp2 extends wz0 {
    public final qi2 O1;
    public bic P1;

    public yp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((iwb) null, context, false);
        int i;
        int i2;
        this.A1 = bm.M(30.0f);
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(130.0f) + bm.n);
        this.j1.setClipToPadding(false);
        l61 l61Var = new l61(this.H0, context, true);
        l61Var.setText(kh6.M0(2131752563, null));
        l61Var.e();
        l61Var.f();
        l61Var.setOnClickListener(new u81(this, (byte) 19));
        boolean V = we2.V(chat);
        l61 l61Var2 = new l61(this.H0, context, true);
        if (V) {
            i = 2131751882;
        } else {
            i = 2131751880;
        }
        l61Var2.setText(kh6.M0(i, null));
        l61Var2.f();
        l61Var2.setOnClickListener(new cd1(this, runnable, (byte) 23));
        qi2 qi2Var = new qi2(context, (byte) 3);
        TextView textView = (TextView) qi2Var.d;
        TextView textView2 = (TextView) qi2Var.c;
        this.O1 = qi2Var;
        qi2Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(17.0f));
        ((lf0) qi2Var.b).g(chat, new zc0(chat));
        textView2.setText(gi3.l(chat));
        int i4 = nwb.G6;
        lxb.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new wo2(2131231950, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751883;
        } else {
            i2 = 2131751881;
        }
        spannableStringBuilder.append((CharSequence) kh6.M0(i2, null));
        lxb.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(l61Var2, k1f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(70.0f) + bm.n));
        this.b.addView(l61Var, k1f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.P1.O(false);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new ka2(this, (byte) 8), this.H0);
        this.P1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
