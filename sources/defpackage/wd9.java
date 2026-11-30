package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wd9 extends FrameLayout implements hqb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final hcc f;
    public final jo0 h;
    public vd9 n;
    public FrameLayout r;
    public d51 s;
    public final xd9 w;

    public wd9(xd9 xd9Var, Context context) {
        super(context);
        this.w = xd9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, que.e(-1, -1, 119));
        int i = xd9.v1;
        jo0 jo0Var = new jo0(context, xd9Var.J0);
        TextView textView = (TextView) jo0Var.b;
        this.h = jo0Var;
        jo0Var.e = new td9(this, (byte) 0);
        if (xd9Var.o1) {
            textView.setText(sc6.M0(2131745953, null));
        } else if (xd9Var.p1) {
            textView.setText(sc6.M0(2131745914, null));
        } else {
            textView.setText(sc6.M0(2131745962, null));
        }
        ((gd0) jo0Var.d).a(pqb.v0(pqb.G6, xd9Var.J0));
        nrb.h(pqb.h5, xd9Var.J0, jo0Var);
        addView(jo0Var, que.e(-1, -2, 55));
        hcc hccVar = new hcc(context, xd9Var.a, 0, true, new jl8(this, (byte) 7), new ud9(this, (byte) 0), null, xd9Var.J0);
        this.f = hccVar;
        hccVar.setClipToPadding(false);
        hccVar.f3.j1(true);
        hccVar.setOnScrollListener(new cb8(this, (byte) 10));
        frameLayout.addView(hccVar, que.c(-1.0f, -1));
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
        hcc hccVar = this.f;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            gl.e3(new td9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        gd0 gd0Var;
        try {
            jo0 jo0Var = this.h;
            if (jo0Var != null && (gd0Var = (gd0) jo0Var.d) != null) {
                int i = pqb.G6;
                xd9 xd9Var = this.w;
                int i2 = xd9.v1;
                gd0Var.a(pqb.v0(i, xd9Var.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
