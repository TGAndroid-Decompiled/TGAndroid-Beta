package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class wj8 extends FrameLayout {
    public final xzb a;
    public final b61 b;
    public final ov3 c;
    public bnc d;
    public long e;
    public float f;
    public kx4 h;
    public fkc n;
    public Runnable r;

    public wj8(Context context, hvb hvbVar, rm0 rm0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, hvbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(ag6.M0(2131751162, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new hw5(this, (byte) 22));
        addView(aVar, j0f.e(-1, -2, 55));
        xzb xzbVar = new xzb(context, null, null, hvbVar, rm0Var);
        this.a = xzbVar;
        xzbVar.Y0 = true;
        addView(xzbVar, j0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        b61 b61Var = new b61(hvbVar, context, true);
        this.b = b61Var;
        b61Var.i(ag6.M0(2131751163, null), false, true);
        b61Var.f();
        addView(b61Var, j0f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        ov3 ov3Var = new ov3(context, ag6.M0(2131751164, null));
        this.c = ov3Var;
        ov3Var.setOnClickListener(new d05(this, context, hvbVar, (byte) 16));
        addView(ov3Var, j0f.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        xzbVar.setDelegate(new cq4(this));
    }

    public final void a(ws6 ws6Var, bnc bncVar, hvb hvbVar) {
        int i;
        b61 b61Var = this.b;
        b61Var.a = hvbVar;
        b61Var.F = false;
        b61Var.updateColors();
        int i2 = ws6Var.F;
        if (i2 > 0 && (i = ws6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = bncVar;
        long j = ws6Var.d;
        if (j >= 0) {
            this.e = j;
            bncVar.p0(j, false);
        } else {
            this.e = bncVar.S();
        }
        String path = bncVar.G.getPath();
        long U = bncVar.U();
        t84 t84Var = bncVar.d;
        t84Var.y1();
        this.a.o(false, path, U, t84Var.b0);
        long U2 = bncVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, bncVar.U())));
        xzb xzbVar = this.a;
        xzbVar.setVideoLeft(max2);
        xzbVar.setVideoRight(max2 + max);
        xzbVar.a1 = 0L;
        xzbVar.b1 = U2;
        szb szbVar = xzbVar.h;
        if (szbVar != null) {
            szbVar.a(true);
        }
        xzbVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(fkc fkcVar) {
        this.n = fkcVar;
    }
}
