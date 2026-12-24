package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class xs2 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        String p0;
        ys2 ys2Var = (ys2) view;
        ws2 ws2Var = (ws2) htcVar.H;
        TLRPC.User user = ws2Var.b;
        long j = ws2Var.a;
        boolean z2 = ws2Var.c;
        boolean z3 = !htcVar.j;
        int i2 = ys2.L;
        TextView textView = ys2Var.d;
        ys2Var.I = (vs2) htcVar.I;
        ys2Var.J = j;
        ys2Var.K = user.id;
        int i3 = ys2Var.b;
        TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-j));
        TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(j));
        ys2Var.f.setText(km3.k(hwc.w0, j));
        TextView textView2 = ys2Var.h;
        if (a2 != null) {
            i = 2131751821;
        } else if (hh2.V(N0)) {
            i = 2131751820;
        } else {
            i = 2131751819;
        }
        textView2.setText(cn.Q2(xo6.a0(null, null, i, km3.t(user)), l8c.Rl, null, new wd((byte) 10), false));
        if (a2 != null) {
            textView.setVisibility(8);
        } else if (N0 != null && N0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(ys2Var.s, 0, 1, 33);
            long j2 = N0.participants_count;
            if (j2 < 1000000) {
                p0 = xo6.E(j2, ',');
            } else {
                p0 = cn.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = ys2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        ys2Var.y = z3;
        yg0 yg0Var = ys2Var.c;
        if (a2 != null) {
            yg0Var.g(a2, new le0(0, a2));
        } else {
            yg0Var.g(N0, new le0(N0));
        }
        ys2Var.e.g(user, new le0(0, user));
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        ys2 ys2Var = new ys2(i, h8cVar, context);
        ys2Var.setLayoutParams(new hp9(-1, -2));
        ys2Var.setClickable(false);
        return ys2Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        ws2 ws2Var = (ws2) htcVar.H;
        ws2 ws2Var2 = (ws2) htcVar2.H;
        if (ws2Var.a == ws2Var2.a && km3.d(ws2Var.b) == km3.d(ws2Var2.b)) {
            return true;
        }
        return false;
    }
}
