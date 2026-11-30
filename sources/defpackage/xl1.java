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
                Pattern pattern = ij.a;
                if (cv1Var.getParentActivity() != null) {
                    nx0 i4 = km8.i(cv1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752151;
                    } else {
                        i = 2131752150;
                    }
                    i4.P = sc6.M0(i, null);
                    i4.Q = true;
                    LinearLayout linearLayout = new LinearLayout(cv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(cv1Var.getParentActivity());
                    linearLayout.addView(textView, que.t(-1, -1, 0, 21, 0, 21, 8));
                    nrb.X(textView, pqb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(gl.T2(sc6.a0("ChatWithAdminMessage", null, 2131752149, str, sc6.s(i3, false))));
                    TextView textView2 = new TextView(cv1Var.getParentActivity());
                    textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(gl.o());
                    textView2.setText(sc6.M0(2131749020, null));
                    nrb.X(textView2, pqb.Ji, null);
                    int M = gl.M(8.0f);
                    int i5 = pqb.Fi;
                    int w0 = pqb.w0(null, i5, false);
                    int i6 = pqb.Hi;
                    int w02 = pqb.w0(null, i6, false);
                    hf0 i0 = pqb.i0(M, M, M, M, w0, w02, w02);
                    jrb M2 = nrb.M(i5);
                    jrb M3 = nrb.M(i6);
                    textView2.setBackground(i0);
                    nrb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, que.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.O = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new qg(i4, (byte) 0));
                    return;
                }
                return;
            default:
                dk3 dk3Var = (dk3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = sc6.M0(2131743554, null);
                int i7 = pqb.xj;
                SpannableStringBuilder O2 = gl.O2(M0, i7, 0, new lh3(dk3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                fn2 fn2Var = new fn2(2131230878, 0);
                fn2Var.y = pqb.w0(null, i7, false);
                fn2Var.I = 0.7f;
                fn2Var.J = 0.7f;
                fn2Var.F = gl.M(12.0f);
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                gl.H2(O2, spannableString, ">");
                e31 b0 = e31.b0(dk3Var);
                if (z) {
                    i2 = 2131743555;
                } else {
                    i2 = 2131743556;
                }
                b0.I(2131623990, sc6.M0(i2, null), O2).j();
                ce7.s1(i3).R1().f(true, arrayList, new s2c((byte) 1));
                ce7.s1(i3).R1().a();
                return;
        }
    }

    public xl1(dk3 dk3Var, boolean z, int i, ArrayList arrayList) {
        this.d = dk3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
