package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w33 extends sz0 {
    public final z26 O1;
    public final ArrayList P1;
    public final boolean Q1;
    public final boolean R1;
    public final boolean S1;
    public boolean T1;
    public TLRPC.Peer U1;
    public TLRPC.InputPeer V1;
    public final e W1;
    public final long X1;

    public w33(e eVar, ArrayList arrayList, long j, z26 z26Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-j));
        this.W1 = eVar;
        this.X1 = j;
        this.q1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.P1 = arrayList2;
        this.O1 = z26Var;
        boolean W = bf2.W(M0);
        this.S1 = W;
        this.U1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.Q1 = z;
        this.R1 = bf2.w(14, M0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), o6f.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        if (W) {
            a0 = wi6.a0(null, null, 2131742928, new Object[0]);
        } else {
            a0 = wi6.a0(null, null, 2131742797, new Object[0]);
        }
        textView.setText(a0);
        r1c.X(textView, p0c.Bi, null);
        int M = bm.M(8.0f);
        int i = p0c.xi;
        int v0 = p0c.v0(null, i, false);
        int i2 = p0c.X5;
        int p = fp2.p(p0c.v0(null, i2, false), 120);
        tx9 h0 = p0c.h0(M, M, M, M, v0, p, p);
        n1c M2 = r1c.M(i);
        n1c g = r1c.g(i2, 120);
        textView.setBackground(h0);
        r1c.j(textView, h0, M2, g, null);
        this.b.addView(textView, o6f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        if (W) {
            z2 = false;
            a02 = wi6.a0(null, null, 2131742935, new Object[0]);
        } else {
            z2 = false;
            a02 = wi6.a0(null, null, 2131742814, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        r1c.X(textView2, i, null);
        int M3 = bm.M(8.0f);
        int p2 = fp2.p(p0c.v0(null, i, z2), 120);
        tx9 h02 = p0c.h0(M3, M3, M3, M3, 0, p2, p2);
        n1c g2 = r1c.g(i, 120);
        textView2.setBackground(h02);
        r1c.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, o6f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final w33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w33 w33Var = this.b;
                switch (b) {
                    case 0:
                        w33Var.V1 = pk7.u1(w33Var.a).l1(fc7.F1(w33Var.U1));
                        w33Var.dismiss();
                        return;
                    default:
                        w33Var.V1 = pk7.u1(w33Var.a).l1(fc7.F1(w33Var.U1));
                        w33Var.T1 = true;
                        w33Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final w33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w33 w33Var = this.b;
                switch (b) {
                    case 0:
                        w33Var.V1 = pk7.u1(w33Var.a).l1(fc7.F1(w33Var.U1));
                        w33Var.dismiss();
                        return;
                    default:
                        w33Var.V1 = pk7.u1(w33Var.a).l1(fc7.F1(w33Var.U1));
                        w33Var.T1 = true;
                        w33Var.dismiss();
                        return;
                }
            }
        });
        bi9 bi9Var = this.j1;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, bm.M(120.0f));
        this.j1.setOnItemClickListener(new u(this, (byte) 18));
        F();
        S0();
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        return new v33(this);
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.V1;
        if (inputPeer != null) {
            boolean z = true;
            if (this.P1.size() <= 1) {
                z = false;
            }
            this.O1.a(inputPeer, z, this.T1, false);
        }
    }

    @Override
    public final CharSequence F0() {
        if (this.S1) {
            return wi6.M0(2131744384, null);
        }
        return wi6.M0(2131744381, null);
    }
}
