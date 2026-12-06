package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class zp2 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        String p0;
        aq2 aq2Var = (aq2) view;
        yp2 yp2Var = (yp2) yfcVar.H;
        TLRPC.User user = yp2Var.b;
        long j = yp2Var.a;
        boolean z2 = yp2Var.c;
        boolean z3 = !yfcVar.j;
        int i2 = aq2.I;
        TextView textView = aq2Var.d;
        aq2Var.F = (xp2) yfcVar.I;
        aq2Var.G = j;
        aq2Var.H = user.id;
        int i3 = aq2Var.b;
        TLRPC.Chat M0 = qh7.s1(i3).M0(Long.valueOf(-j));
        TLRPC.User X1 = qh7.s1(i3).X1(Long.valueOf(j));
        aq2Var.f.setText(ai3.k(uic.t0, j));
        TextView textView2 = aq2Var.h;
        if (X1 != null) {
            i = 2131751856;
        } else if (se2.V(M0)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        textView2.setText(ul.O2(fg6.a0(null, null, i, ai3.t(user)), svb.Xl, null, new uc((byte) 10), false));
        if (X1 != null) {
            textView.setVisibility(8);
        } else if (M0 != null && M0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(aq2Var.s, 0, 1, 33);
            long j2 = M0.participants_count;
            if (j2 < 1000000) {
                p0 = fg6.E(j2, ',');
            } else {
                p0 = ul.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = aq2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        aq2Var.y = z3;
        gf0 gf0Var = aq2Var.c;
        if (X1 != null) {
            gf0Var.g(X1, new uc0(0, X1));
        } else {
            gf0Var.g(M0, new uc0(M0));
        }
        aq2Var.e.g(user, new uc0(0, user));
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        aq2 aq2Var = new aq2(i, nvbVar, context);
        aq2Var.setLayoutParams(new qe9(-1, -2));
        aq2Var.setClickable(false);
        return aq2Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        yp2 yp2Var = (yp2) yfcVar.H;
        yp2 yp2Var2 = (yp2) yfcVar2.H;
        if (yp2Var.a == yp2Var2.a && ai3.d(yp2Var.b) == ai3.d(yp2Var2.b)) {
            return true;
        }
        return false;
    }
}
