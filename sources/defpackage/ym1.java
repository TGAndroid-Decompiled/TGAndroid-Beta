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
public final class ym1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public ym1(cw1 cw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = cw1Var;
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
                cw1 cw1Var = (cw1) eVar;
                String str = (String) serializable;
                Pattern pattern = rj.a;
                if (cw1Var.getParentActivity() != null) {
                    ly0 i4 = op8.i(cw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752151;
                    } else {
                        i = 2131752150;
                    }
                    i4.O = qf6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(cw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(cw1Var.getParentActivity());
                    linearLayout.addView(textView, sye.t(-1, -1, 0, 21, 0, 21, 8));
                    uub.X(textView, wtb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pl.U2(qf6.a0("ChatWithAdminMessage", null, 2131752149, str, qf6.s(i3, false))));
                    TextView textView2 = new TextView(cw1Var.getParentActivity());
                    textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pl.o());
                    textView2.setText(qf6.M0(2131749020, null));
                    uub.X(textView2, wtb.Ji, null);
                    int M = pl.M(8.0f);
                    int i5 = wtb.Fi;
                    int w0 = wtb.w0(null, i5, false);
                    int i6 = wtb.Hi;
                    int w02 = wtb.w0(null, i6, false);
                    fg0 i0 = wtb.i0(M, M, M, M, w0, w02, w02);
                    qub M2 = uub.M(i5);
                    qub M3 = uub.M(i6);
                    textView2.setBackground(i0);
                    uub.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, sye.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new zg(i4, (byte) 0));
                    return;
                }
                return;
            default:
                sl3 sl3Var = (sl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = qf6.M0(2131743546, null);
                int i7 = wtb.xj;
                SpannableStringBuilder P2 = pl.P2(M0, i7, 0, new bj3(sl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                no2 no2Var = new no2(2131230878, 0);
                no2Var.y = wtb.w0(null, i7, false);
                no2Var.I = 0.7f;
                no2Var.J = 0.7f;
                no2Var.F = pl.M(12.0f);
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                pl.I2(P2, spannableString, ">");
                c41 b0 = c41.b0(sl3Var);
                if (z) {
                    i2 = 2131743547;
                } else {
                    i2 = 2131743548;
                }
                b0.I(2131623990, qf6.M0(i2, null), P2).j();
                ah7.s1(i3).R1().f(true, arrayList, new z5c((byte) 1));
                ah7.s1(i3).R1().a();
                return;
        }
    }

    public ym1(sl3 sl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = sl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
