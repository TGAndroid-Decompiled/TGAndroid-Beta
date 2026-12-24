package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class xn8 extends FrameLayout {
    public final m5c a;
    public final l61 b;
    public final mw3 c;
    public ctc d;
    public long e;
    public float f;
    public py4 h;
    public cqc n;
    public Runnable r;

    public xn8(Context context, k0c k0cVar, an0 an0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, k0cVar);
        aVar.setBackButtonImage(2131231248);
        aVar.setTitle(wi6.M0(2131751161, null));
        aVar.K(-1, false);
        aVar.J(587202559, false);
        aVar.setActionBarMenuOnItemClick(new bz5(this, (byte) 23));
        addView(aVar, n6f.e(-1, -2, 55));
        m5c m5cVar = new m5c(context, null, null, k0cVar, an0Var);
        this.a = m5cVar;
        m5cVar.Y0 = true;
        addView(m5cVar, n6f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        l61 l61Var = new l61(k0cVar, context, true);
        this.b = l61Var;
        l61Var.i(wi6.M0(2131751162, null), false, true);
        l61Var.f();
        addView(l61Var, n6f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        mw3 mw3Var = new mw3(context, wi6.M0(2131751163, null));
        this.c = mw3Var;
        mw3Var.setOnClickListener(new p25(this, context, k0cVar, (byte) 16));
        addView(mw3Var, n6f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        m5cVar.setDelegate(new xq4(this));
    }

    public final void a(xv6 xv6Var, ctc ctcVar, k0c k0cVar) {
        int i;
        l61 l61Var = this.b;
        l61Var.a = k0cVar;
        l61Var.F = false;
        l61Var.updateColors();
        int i2 = xv6Var.F;
        if (i2 > 0 && (i = xv6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = ctcVar;
        long j = xv6Var.d;
        if (j >= 0) {
            this.e = j;
            ctcVar.p0(j, false);
        } else {
            this.e = ctcVar.S();
        }
        String path = ctcVar.G.getPath();
        long U = ctcVar.U();
        o94 o94Var = ctcVar.d;
        o94Var.y1();
        this.a.u(false, path, U, o94Var.b0);
        long U2 = ctcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, ctcVar.U())));
        m5c m5cVar = this.a;
        m5cVar.setVideoLeft(max2);
        m5cVar.setVideoRight(max2 + max);
        m5cVar.a1 = 0L;
        m5cVar.b1 = U2;
        g5c g5cVar = m5cVar.h;
        if (g5cVar != null) {
            g5cVar.a(true);
        }
        m5cVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(cqc cqcVar) {
        this.n = cqcVar;
    }
}
