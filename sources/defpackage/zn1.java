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
public final class zn1 implements View.OnClickListener {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final e d;
    public final Serializable e;

    public zn1(zw1 zw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = zw1Var;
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
                zw1 zw1Var = (zw1) eVar;
                String str = (String) serializable;
                Pattern pattern = ek.a;
                if (zw1Var.getParentActivity() != null) {
                    jz0 i4 = wz8.i(zw1Var.getParentActivity(), false, 1, null);
                    if (z) {
                        i = 2131752153;
                    } else {
                        i = 2131752152;
                    }
                    i4.R = on6.M0(i, null);
                    i4.S = true;
                    LinearLayout linearLayout = new LinearLayout(zw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(zw1Var.getParentActivity());
                    linearLayout.addView(textView, zdf.t(-1, -1, 0, 21, 0, 21, 8));
                    m7c.X(textView, j6c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(cm.V2(on6.a0("ChatWithAdminMessage", null, 2131752151, str, on6.s(i3, false))));
                    TextView textView2 = new TextView(zw1Var.getParentActivity());
                    textView2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(cm.o());
                    textView2.setText(on6.M0(2131748959, null));
                    m7c.X(textView2, j6c.Bi, null);
                    int M = cm.M(8.0f);
                    int i5 = j6c.xi;
                    int v0 = j6c.v0(null, i5, false);
                    int i6 = j6c.zi;
                    int v02 = j6c.v0(null, i6, false);
                    w2a g0 = j6c.g0(M, M, M, M, v0, v02, v02);
                    i7c M2 = m7c.M(i5);
                    i7c M3 = m7c.M(i6);
                    textView2.setBackground(g0);
                    m7c.j(textView2, g0, M2, M3, null);
                    linearLayout.addView(textView2, zdf.t(-1, 48, 0, 16, 12, 16, 8));
                    i4.Q = linearLayout;
                    i4.show();
                    textView2.setOnClickListener(new mh(i4, (byte) 0));
                    return;
                }
                return;
            default:
                bp3 bp3Var = (bp3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = on6.M0(2131743429, null);
                int i7 = j6c.pj;
                SpannableStringBuilder Q2 = cm.Q2(M0, i7, 0, new lm3(bp3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                mq2 mq2Var = new mq2(2131230878, 0);
                mq2Var.y = j6c.v0(null, i7, false);
                mq2Var.L = 0.7f;
                mq2Var.M = 0.7f;
                mq2Var.I = cm.M(12.0f);
                spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
                cm.J2(Q2, spannableString, ">");
                d51 b0 = d51.b0(bp3Var);
                if (z) {
                    i2 = 2131743430;
                } else {
                    i2 = 2131743431;
                }
                b0.I(2131623990, on6.M0(i2, null), Q2).j();
                ep7.s1(i3).R1().f(true, arrayList, new trc((byte) 0));
                ep7.s1(i3).R1().a();
                return;
        }
    }

    public zn1(bp3 bp3Var, boolean z, int i, ArrayList arrayList) {
        this.d = bp3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
