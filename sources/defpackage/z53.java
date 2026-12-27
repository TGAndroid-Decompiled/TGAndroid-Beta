package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z53 extends e11 {
    public final t86 R1;
    public final ArrayList S1;
    public final boolean T1;
    public final boolean U1;
    public final boolean V1;
    public boolean W1;
    public TLRPC.Peer X1;
    public TLRPC.InputPeer Y1;
    public final e Z1;
    public final long a2;

    public z53(e eVar, ArrayList arrayList, long j, t86 t86Var) {
        super(eVar, false);
        boolean z;
        String a0;
        boolean z2;
        String a02;
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-j));
        this.Z1 = eVar;
        this.a2 = j;
        this.t1 = 0.26f;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.S1 = arrayList2;
        this.R1 = t86Var;
        boolean W = yg2.W(O0);
        this.V1 = W;
        this.X1 = (TLRPC.Peer) arrayList2.get(0);
        if (arrayList2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        this.U1 = yg2.w(14, O0);
        Context context = this.b.getContext();
        this.b.addView(new wb((byte) 10, context, this), tzg.d(-1, 120.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        if (W) {
            a0 = qo6.a0(null, null, 2131742900, new Object[0]);
        } else {
            a0 = qo6.a0(null, null, 2131742769, new Object[0]);
        }
        textView.setText(a0);
        qsd.X(textView, ord.Bi, null);
        int M = an.M(8.0f);
        int i = ord.xi;
        int v0 = ord.v0(null, i, false);
        int i2 = ord.X5;
        int p = gr2.p(ord.v0(null, i2, false), 120);
        e4a h0 = ord.h0(M, M, M, M, v0, p, p);
        msd M2 = qsd.M(i);
        msd g = qsd.g(i2, 120);
        textView.setBackground(h0);
        qsd.j(textView, h0, M2, g, null);
        this.b.addView(textView, tzg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 60.0f));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        if (W) {
            z2 = false;
            a02 = qo6.a0(null, null, 2131742907, new Object[0]);
        } else {
            z2 = false;
            a02 = qo6.a0(null, null, 2131742786, new Object[0]);
        }
        textView2.setText(a02);
        textView2.setLetterSpacing(0.025f);
        qsd.X(textView2, i, null);
        int M3 = an.M(8.0f);
        int p2 = gr2.p(ord.v0(null, i, z2), 120);
        e4a h02 = ord.h0(M3, M3, M3, M3, 0, p2, p2);
        msd g2 = qsd.g(i, 120);
        textView2.setBackground(h02);
        qsd.j(textView2, h02, null, g2, null);
        this.b.addView(textView2, tzg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 6.0f));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final z53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z53 z53Var = this.b;
                switch (b) {
                    case 0:
                        z53Var.Y1 = kq7.w1(z53Var.a).n1(vh7.F1(z53Var.X1));
                        z53Var.dismiss();
                        return;
                    default:
                        z53Var.Y1 = kq7.w1(z53Var.a).n1(vh7.F1(z53Var.X1));
                        z53Var.W1 = true;
                        z53Var.dismiss();
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final z53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z53 z53Var = this.b;
                switch (b) {
                    case 0:
                        z53Var.Y1 = kq7.w1(z53Var.a).n1(vh7.F1(z53Var.X1));
                        z53Var.dismiss();
                        return;
                    default:
                        z53Var.Y1 = kq7.w1(z53Var.a).n1(vh7.F1(z53Var.X1));
                        z53Var.W1 = true;
                        z53Var.dismiss();
                        return;
                }
            }
        });
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(120.0f));
        this.m1.setOnItemClickListener(new t(this, (byte) 19));
        D();
        S0();
    }

    @Override
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.Y1;
        if (inputPeer != null) {
            boolean z = true;
            if (this.S1.size() <= 1) {
                z = false;
            }
            this.R1.a(inputPeer, z, this.W1, false);
        }
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        return new y53(this);
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return qo6.M0(2131744356, null);
        }
        return qo6.M0(2131744353, null);
    }
}
