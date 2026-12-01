package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class xh8 extends FrameLayout {
    public final nxb a;
    public final o51 b;
    public final tu3 c;
    public okc d;
    public long e;
    public float f;
    public hw4 h;
    public shc n;
    public Runnable r;

    public xh8(Context context, ysb ysbVar, em0 em0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, ysbVar);
        aVar.setBackButtonImage(2131231246);
        aVar.setTitle(ve6.M0(2131751162, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new ev5(this, (byte) 22));
        addView(aVar, uxe.e(-1, -2, 55));
        nxb nxbVar = new nxb(context, null, null, ysbVar, em0Var);
        this.a = nxbVar;
        nxbVar.Y0 = true;
        addView(nxbVar, uxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        o51 o51Var = new o51(ysbVar, context, true);
        this.b = o51Var;
        o51Var.i(ve6.M0(2131751163, null), false, true);
        o51Var.f();
        addView(o51Var, uxe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        tu3 tu3Var = new tu3(context, ve6.M0(2131751164, null));
        this.c = tu3Var;
        tu3Var.setOnClickListener(new az4(this, context, ysbVar, (byte) 16));
        addView(tu3Var, uxe.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        nxbVar.setDelegate(new ap4(this));
    }

    public final void a(sr6 sr6Var, okc okcVar, ysb ysbVar) {
        int i;
        o51 o51Var = this.b;
        o51Var.a = ysbVar;
        o51Var.F = false;
        o51Var.updateColors();
        int i2 = sr6Var.F;
        if (i2 > 0 && (i = sr6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = okcVar;
        long j = sr6Var.d;
        if (j >= 0) {
            this.e = j;
            okcVar.p0(j, false);
        } else {
            this.e = okcVar.S();
        }
        String path = okcVar.G.getPath();
        long U = okcVar.U();
        z74 z74Var = okcVar.d;
        z74Var.y1();
        this.a.o(false, path, U, z74Var.b0);
        long U2 = okcVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, okcVar.U())));
        nxb nxbVar = this.a;
        nxbVar.setVideoLeft(max2);
        nxbVar.setVideoRight(max2 + max);
        nxbVar.a1 = 0L;
        nxbVar.b1 = U2;
        hxb hxbVar = nxbVar.h;
        if (hxbVar != null) {
            hxbVar.a(true);
        }
        nxbVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(shc shcVar) {
        this.n = shcVar;
    }
}
