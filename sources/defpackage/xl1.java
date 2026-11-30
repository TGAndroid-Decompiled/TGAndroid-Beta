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
public final class xl1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public xl1(cv1 cv1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = cv1Var;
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
                cv1 cv1Var = (cv1) eVar;
                String str = (String) serializable;
                Pattern pattern = jj.a;
                if (cv1Var.getParentActivity() != null) {
                    nx0 i4 = tn8.i(cv1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752151;
                    } else {
                        i = 2131752150;
                    }
                    i4.P = xd6.M0(i, null);
                    i4.Q = true;
                    LinearLayout linearLayout = new LinearLayout(cv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(cv1Var.getParentActivity());
                    linearLayout.addView(textView, rwe.t(-1, -1, 0, 21, 0, 21, 8));
                    vsb.X(textView, xrb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(hl.T2(xd6.a0("ChatWithAdminMessage", null, 2131752149, str, xd6.s(i3, false))));
                    TextView textView2 = new TextView(cv1Var.getParentActivity());
                    textView2.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(hl.o());
                    textView2.setText(xd6.M0(2131749020, null));
                    vsb.X(textView2, xrb.Ji, null);
                    int M = hl.M(8.0f);
                    int i5 = xrb.Fi;
                    int w0 = xrb.w0(null, i5, false);
                    int i6 = xrb.Hi;
                    int w02 = xrb.w0(null, i6, false);
                    hf0 i0 = xrb.i0(M, M, M, M, w0, w02, w02);
                    rsb M2 = vsb.M(i5);
                    rsb M3 = vsb.M(i6);
                    textView2.setBackground(i0);
                    vsb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, rwe.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.O = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new rg(i4, (byte) 0));
                    return;
                }
                return;
            default:
                gk3 gk3Var = (gk3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = xd6.M0(2131743554, null);
                int i7 = xrb.xj;
                SpannableStringBuilder O2 = hl.O2(M0, i7, 0, new oh3(gk3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                gn2 gn2Var = new gn2(2131230878, 0);
                gn2Var.y = xrb.w0(null, i7, false);
                gn2Var.I = 0.7f;
                gn2Var.J = 0.7f;
                gn2Var.F = hl.M(12.0f);
                spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
                hl.H2(O2, spannableString, ">");
                e31 b0 = e31.b0(gk3Var);
                if (z) {
                    i2 = 2131743555;
                } else {
                    i2 = 2131743556;
                }
                b0.I(2131623990, xd6.M0(i2, null), O2).j();
                ef7.s1(i3).R1().f(true, arrayList, new z3c((byte) 1));
                ef7.s1(i3).R1().a();
                return;
        }
    }

    public xl1(gk3 gk3Var, boolean z, int i, ArrayList arrayList) {
        this.d = gk3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
