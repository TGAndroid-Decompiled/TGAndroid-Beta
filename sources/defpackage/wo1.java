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
public final class wo1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public wo1(wx1 wx1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = wx1Var;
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
                wx1 wx1Var = (wx1) eVar;
                String str = (String) serializable;
                Pattern pattern = el.a;
                if (wx1Var.getParentActivity() != null) {
                    h01 j = k09.j(wx1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752117;
                    } else {
                        i = 2131752116;
                    }
                    j.R = uo6.M0(i, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(wx1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(wx1Var.getParentActivity());
                    linearLayout.addView(textView, eff.t(-1, -1, 0, 21, 0, 21, 8));
                    f8c.X(textView, d7c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(cn.W2(uo6.a0("ChatWithAdminMessage", null, 2131752115, str, uo6.s(i3, false))));
                    TextView textView2 = new TextView(wx1Var.getParentActivity());
                    textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(cn.o());
                    textView2.setText(uo6.M0(2131748916, null));
                    f8c.X(textView2, d7c.Bi, null);
                    int M = cn.M(8.0f);
                    int i4 = d7c.xi;
                    int v0 = d7c.v0(null, i4, false);
                    int i5 = d7c.zi;
                    int v02 = d7c.v0(null, i5, false);
                    k3a h0 = d7c.h0(M, M, M, M, v0, v02, v02);
                    b8c M2 = f8c.M(i4);
                    b8c M3 = f8c.M(i5);
                    textView2.setBackground(h0);
                    f8c.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, eff.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new mi(j, (byte) 0));
                    return;
                }
                return;
            default:
                eq3 eq3Var = (eq3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = uo6.M0(2131743356, null);
                int i6 = d7c.pj;
                SpannableStringBuilder R2 = cn.R2(M0, i6, 0, new pn3(eq3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                nr2 nr2Var = new nr2(2131230879, 0);
                nr2Var.y = d7c.v0(null, i6, false);
                nr2Var.L = 0.7f;
                nr2Var.M = 0.7f;
                nr2Var.I = cn.M(12.0f);
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
                cn.K2(R2, spannableString, ">");
                b61 b0 = b61.b0(eq3Var);
                if (z) {
                    i2 = 2131743357;
                } else {
                    i2 = 2131743358;
                }
                b0.I(2131623990, uo6.M0(i2, null), R2).j();
                cq7.w1(i3).V1().f(true, arrayList, new ssc((byte) 0));
                cq7.w1(i3).V1().a();
                return;
        }
    }

    public wo1(eq3 eq3Var, boolean z, int i, ArrayList arrayList) {
        this.d = eq3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
