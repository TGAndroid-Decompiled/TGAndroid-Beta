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
public final class xm1 implements View.OnClickListener {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public xm1(bw1 bw1Var, TLRPC.User user, String str, boolean z, int i) {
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
                Pattern pattern = rj.a;
                if (bw1Var.getParentActivity() != null) {
                    ly0 i4 = xq8.i(bw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752151;
                    } else {
                        i = 2131752150;
                    }
                    i4.O = ag6.M0(i, null);
                    i4.P = true;
                    LinearLayout linearLayout = new LinearLayout(bw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(bw1Var.getParentActivity());
                    linearLayout.addView(textView, j0f.t(-1, -1, 0, 21, 0, 21, 8));
                    jwb.X(textView, lvb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pl.U2(ag6.a0("ChatWithAdminMessage", null, 2131752149, str, ag6.s(i3, false))));
                    TextView textView2 = new TextView(bw1Var.getParentActivity());
                    textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pl.o());
                    textView2.setText(ag6.M0(2131749020, null));
                    jwb.X(textView2, lvb.Ji, null);
                    int M = pl.M(8.0f);
                    int i5 = lvb.Fi;
                    int w0 = lvb.w0(null, i5, false);
                    int i6 = lvb.Hi;
                    int w02 = lvb.w0(null, i6, false);
                    fg0 i0 = lvb.i0(M, M, M, M, w0, w02, w02);
                    fwb M2 = jwb.M(i5);
                    fwb M3 = jwb.M(i6);
                    textView2.setBackground(i0);
                    jwb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, j0f.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.N = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new zg(i4, (byte) 0));
                    return;
                }
                return;
            default:
                rl3 rl3Var = (rl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = ag6.M0(2131743503, null);
                int i7 = lvb.xj;
                SpannableStringBuilder P2 = pl.P2(M0, i7, 0, new aj3(rl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                no2 no2Var = new no2(2131230878, 0);
                no2Var.y = lvb.w0(null, i7, false);
                no2Var.I = 0.7f;
                no2Var.J = 0.7f;
                no2Var.F = pl.M(12.0f);
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
                pl.I2(P2, spannableString, ">");
                c41 b0 = c41.b0(rl3Var);
                if (z) {
                    i2 = 2131743504;
                } else {
                    i2 = 2131743505;
                }
                b0.I(2131623990, ag6.M0(i2, null), P2).j();
                kh7.s1(i3).R1().f(true, arrayList, new n7c((byte) 1));
                kh7.s1(i3).R1().a();
                return;
        }
    }

    public xm1(rl3 rl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = rl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
