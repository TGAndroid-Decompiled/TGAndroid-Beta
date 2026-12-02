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
public final class wm1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public wm1(bw1 bw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = bw1Var;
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
                bw1 bw1Var = (bw1) eVar;
                String str = (String) serializable;
                Pattern pattern = qj.a;
                if (bw1Var.getParentActivity() != null) {
                    ky0 i4 = op8.i(bw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752151;
                    } else {
                        i = 2131752150;
                    }
                    i4.O = pf6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(bw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(bw1Var.getParentActivity());
                    linearLayout.addView(textView, tye.t(-1, -1, 0, 21, 0, 21, 8));
                    vub.X(textView, xtb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(ol.T2(pf6.a0("ChatWithAdminMessage", null, 2131752149, str, pf6.s(i3, false))));
                    TextView textView2 = new TextView(bw1Var.getParentActivity());
                    textView2.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(ol.o());
                    textView2.setText(pf6.M0(2131749020, null));
                    vub.X(textView2, xtb.Ji, null);
                    int M = ol.M(8.0f);
                    int i5 = xtb.Fi;
                    int w0 = xtb.w0(null, i5, false);
                    int i6 = xtb.Hi;
                    int w02 = xtb.w0(null, i6, false);
                    eg0 i0 = xtb.i0(M, M, M, M, w0, w02, w02);
                    rub M2 = vub.M(i5);
                    rub M3 = vub.M(i6);
                    textView2.setBackground(i0);
                    vub.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, tye.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new yg(i4, (byte) 0));
                    return;
                }
                return;
            default:
                rl3 rl3Var = (rl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = pf6.M0(2131743548, null);
                int i7 = xtb.xj;
                SpannableStringBuilder O2 = ol.O2(M0, i7, 0, new aj3(rl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                mo2 mo2Var = new mo2(2131230878, 0);
                mo2Var.y = xtb.w0(null, i7, false);
                mo2Var.I = 0.7f;
                mo2Var.J = 0.7f;
                mo2Var.F = ol.M(12.0f);
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
                ol.H2(O2, spannableString, ">");
                b41 b0 = b41.b0(rl3Var);
                if (z) {
                    i2 = 2131743549;
                } else {
                    i2 = 2131743550;
                }
                b0.I(2131623990, pf6.M0(i2, null), O2).j();
                zg7.s1(i3).R1().f(true, arrayList, new z5c((byte) 1));
                zg7.s1(i3).R1().a();
                return;
        }
    }

    public wm1(rl3 rl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = rl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
