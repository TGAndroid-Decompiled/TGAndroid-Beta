package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yo1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public yo1(yx1 yx1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = yx1Var;
        this.e = str;
        this.b = z;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        byte b = this.a;
        Serializable serializable = this.e;
        int i3 = this.c;
        boolean z = this.b;
        e eVar = this.d;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) eVar;
                String str = (String) serializable;
                Pattern pattern = el.a;
                if (yx1Var.getParentActivity() != null) {
                    i01 j = j19.j(yx1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752117;
                    } else {
                        i = 2131752116;
                    }
                    j.R = xo6.M0(i, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(yx1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(yx1Var.getParentActivity());
                    linearLayout.addView(textView, mgf.t(-1, -1, 0, 21, 0, 21, 8));
                    n9c.X(textView, l8c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(cn.W2(xo6.a0("ChatWithAdminMessage", null, 2131752115, str, xo6.s(i3, false))));
                    TextView textView2 = new TextView(yx1Var.getParentActivity());
                    textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(cn.o());
                    textView2.setText(xo6.M0(2131748913, null));
                    n9c.X(textView2, l8c.Bi, null);
                    int M = cn.M(8.0f);
                    int i4 = l8c.xi;
                    int v0 = l8c.v0(null, i4, false);
                    int i5 = l8c.zi;
                    int v02 = l8c.v0(null, i5, false);
                    l4a h0 = l8c.h0(M, M, M, M, v0, v02, v02);
                    j9c M2 = n9c.M(i4);
                    j9c M3 = n9c.M(i5);
                    textView2.setBackground(h0);
                    n9c.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, mgf.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new mi(j, (byte) 0));
                    return;
                }
                return;
            default:
                gq3 gq3Var = (gq3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = xo6.M0(2131743353, null);
                int i6 = l8c.pj;
                SpannableStringBuilder R2 = cn.R2(M0, i6, 0, new rn3(gq3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                pr2 pr2Var = new pr2(2131230879, 0);
                pr2Var.y = l8c.v0(null, i6, false);
                pr2Var.L = 0.7f;
                pr2Var.M = 0.7f;
                pr2Var.I = cn.M(12.0f);
                spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
                cn.K2(R2, spannableString, ">");
                d61 b0 = d61.b0(gq3Var);
                if (z) {
                    i2 = 2131743354;
                } else {
                    i2 = 2131743355;
                }
                b0.I(2131623990, xo6.M0(i2, null), R2).j();
                pq7.v1(i3).U1().f(true, arrayList, new buc((byte) 0));
                pq7.v1(i3).U1().a();
                return;
        }
    }

    public yo1(gq3 gq3Var, boolean z, int i, ArrayList arrayList) {
        this.d = gq3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
