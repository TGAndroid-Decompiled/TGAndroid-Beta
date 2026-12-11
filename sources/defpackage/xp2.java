package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class xp2 extends wz0 {
    public final qi2 O1;
    public rhc P1;

    public xp2(Context context, TLRPC.Chat chat, Runnable runnable) {
        super((ewb) null, context, false);
        int i;
        int i2;
        this.A1 = am.M(30.0f);
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, am.M(130.0f) + am.n);
        this.j1.setClipToPadding(false);
        l61 l61Var = new l61(this.H0, context, true);
        l61Var.setText(jh6.M0(2131752564, null));
        l61Var.e();
        l61Var.f();
        l61Var.setOnClickListener(new u81(this, (byte) 19));
        boolean V = ve2.V(chat);
        l61 l61Var2 = new l61(this.H0, context, true);
        if (V) {
            i = 2131751883;
        } else {
            i = 2131751881;
        }
        l61Var2.setText(jh6.M0(i, null));
        l61Var2.f();
        l61Var2.setOnClickListener(new cd1(this, runnable, (byte) 23));
        qi2 qi2Var = new qi2(context, (byte) 3);
        TextView textView = (TextView) qi2Var.d;
        TextView textView2 = (TextView) qi2Var.c;
        this.O1 = qi2Var;
        qi2Var.setPadding(am.M(20.0f), 0, am.M(20.0f), am.M(17.0f));
        ((lf0) qi2Var.b).g(chat, new zc0(chat));
        textView2.setText(fi3.l(chat));
        int i4 = jwb.G6;
        hxb.X(textView2, i4, this.H0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new wo2(2131231950, 0), 0, 1, 33);
        if (V) {
            i2 = 2131751884;
        } else {
            i2 = 2131751882;
        }
        spannableStringBuilder.append((CharSequence) jh6.M0(i2, null));
        hxb.X(textView, i4, this.H0);
        textView.setText(spannableStringBuilder);
        this.b.addView(l61Var2, b1f.f(48.0f, -1, 80, am.M(12.0f) + this.s0, 0, am.M(12.0f) + this.s0, am.M(70.0f) + am.n));
        this.b.addView(l61Var, b1f.f(48.0f, -1, 80, am.M(12.0f) + this.s0, 0, am.M(12.0f) + this.s0, am.M(12.0f) + am.n));
        this.P1.O(false);
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new ia2(this, (byte) 8), this.H0);
        this.P1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return null;
    }
}
