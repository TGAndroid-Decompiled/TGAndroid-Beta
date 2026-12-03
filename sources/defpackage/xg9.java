package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xg9 extends FrameLayout implements ptb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final qfc f;
    public final hp0 h;
    public wg9 n;
    public FrameLayout r;
    public b61 s;
    public final yg9 w;

    public xg9(yg9 yg9Var, Context context) {
        super(context);
        this.w = yg9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, 119));
        int i = yg9.r1;
        hp0 hp0Var = new hp0(context, yg9Var.H0);
        TextView textView = (TextView) hp0Var.b;
        this.h = hp0Var;
        hp0Var.e = new vg9(this, (byte) 0);
        if (yg9Var.k1) {
            textView.setText(qf6.M0(2131745946, null));
        } else if (yg9Var.l1) {
            textView.setText(qf6.M0(2131745907, null));
        } else {
            textView.setText(qf6.M0(2131745955, null));
        }
        ((ee0) hp0Var.d).a(wtb.v0(wtb.G6, yg9Var.H0));
        uub.h(wtb.h5, yg9Var.H0, hp0Var);
        addView(hp0Var, sye.e(-1, -2, 55));
        qfc qfcVar = new qfc(context, yg9Var.a, 0, true, new rn8(this, (byte) 8), new i48(this, (byte) 29), null, yg9Var.H0);
        this.f = qfcVar;
        qfcVar.setClipToPadding(false);
        qfcVar.f3.j1(true);
        qfcVar.setOnScrollListener(new mu7(this, (byte) 11));
        frameLayout.addView(qfcVar, sye.c(-1.0f, -1));
    }

    public final void a(int i) {
        boolean z;
        this.a = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h.a(z);
        qfc qfcVar = this.f;
        if (qfcVar != null) {
            qfcVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            pl.f3(new vg9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ee0 ee0Var;
        try {
            hp0 hp0Var = this.h;
            if (hp0Var != null && (ee0Var = (ee0) hp0Var.d) != null) {
                int i = wtb.G6;
                yg9 yg9Var = this.w;
                int i2 = yg9.r1;
                ee0Var.a(wtb.v0(i, yg9Var.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
