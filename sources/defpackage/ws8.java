package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ws8 extends FrameLayout {
    public final fbc a;
    public final f71 b;
    public final yy3 c;
    public b0d d;
    public long e;
    public float f;
    public m25 h;
    public yvc n;
    public Runnable r;

    public ws8(Context context, f6c f6cVar, tn0 tn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, f6cVar);
        aVar.setBackButtonImage(2131231248);
        aVar.setTitle(on6.M0(2131751164, null));
        aVar.J(-1, false);
        aVar.I(587202559, false);
        aVar.setActionBarMenuOnItemClick(new t36(this, (byte) 23));
        addView(aVar, zdf.e(-1, -2, 55));
        fbc fbcVar = new fbc(context, null, null, f6cVar, tn0Var);
        this.a = fbcVar;
        fbcVar.b1 = true;
        addView(fbcVar, zdf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        f71 f71Var = new f71(f6cVar, context, true);
        this.b = f71Var;
        f71Var.i(on6.M0(2131751165, null), false, true);
        f71Var.f();
        addView(f71Var, zdf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        yy3 yy3Var = new yy3(context, on6.M0(2131751166, null));
        this.c = yy3Var;
        yy3Var.setOnClickListener(new i65(this, context, f6cVar, (byte) 16));
        addView(yy3Var, zdf.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        fbcVar.setDelegate(new lu4(this));
    }

    public final void a(p07 p07Var, b0d b0dVar, f6c f6cVar) {
        int i;
        f71 f71Var = this.b;
        f71Var.a = f6cVar;
        f71Var.I = false;
        f71Var.updateColors();
        int i2 = p07Var.F;
        if (i2 > 0 && (i = p07Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = b0dVar;
        long j = p07Var.d;
        if (j >= 0) {
            this.e = j;
            b0dVar.p0(j, false);
        } else {
            this.e = b0dVar.S();
        }
        String path = b0dVar.J.getPath();
        long U = b0dVar.U();
        vc4 vc4Var = b0dVar.d;
        vc4Var.B1();
        this.a.o(false, path, U, vc4Var.b0);
        long U2 = b0dVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, b0dVar.U())));
        fbc fbcVar = this.a;
        fbcVar.setVideoLeft(max2);
        fbcVar.setVideoRight(max2 + max);
        fbcVar.d1 = 0L;
        fbcVar.e1 = U2;
        abc abcVar = fbcVar.h;
        if (abcVar != null) {
            abcVar.a(true);
        }
        fbcVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(yvc yvcVar) {
        this.n = yvcVar;
    }
}
