package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wg9 extends FrameLayout implements otb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final pfc f;
    public final gp0 h;
    public vg9 n;
    public FrameLayout r;
    public a61 s;
    public final xg9 w;

    public wg9(xg9 xg9Var, Context context) {
        super(context);
        this.w = xg9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ol.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, 119));
        int i = xg9.r1;
        gp0 gp0Var = new gp0(context, xg9Var.H0);
        TextView textView = (TextView) gp0Var.b;
        this.h = gp0Var;
        gp0Var.e = new ug9(this, (byte) 0);
        if (xg9Var.k1) {
            textView.setText(of6.M0(2131745948, null));
        } else if (xg9Var.l1) {
            textView.setText(of6.M0(2131745909, null));
        } else {
            textView.setText(of6.M0(2131745957, null));
        }
        ((de0) gp0Var.d).a(wtb.v0(wtb.G6, xg9Var.H0));
        uub.h(wtb.h5, xg9Var.H0, gp0Var);
        addView(gp0Var, sye.e(-1, -2, 55));
        pfc pfcVar = new pfc(context, xg9Var.a, 0, true, new qn8(this, (byte) 8), new h48(this, (byte) 29), null, xg9Var.H0);
        this.f = pfcVar;
        pfcVar.setClipToPadding(false);
        pfcVar.f3.j1(true);
        pfcVar.setOnScrollListener(new lu7(this, (byte) 11));
        frameLayout.addView(pfcVar, sye.c(-1.0f, -1));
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
        pfc pfcVar = this.f;
        if (pfcVar != null) {
            pfcVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            ol.e3(new ug9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        de0 de0Var;
        try {
            gp0 gp0Var = this.h;
            if (gp0Var != null && (de0Var = (de0) gp0Var.d) != null) {
                int i = wtb.G6;
                xg9 xg9Var = this.w;
                int i2 = xg9.r1;
                de0Var.a(wtb.v0(i, xg9Var.H0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
