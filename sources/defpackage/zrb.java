package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class zrb extends c5b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public zrb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        b5b b5bVar = new b5b(this.s);
        this.a = b5bVar;
        b5bVar.N = 106;
        int i = 0;
        b5bVar.L = false;
        b5bVar.G = false;
        b5bVar.J = true;
        b5bVar.H = true;
        b5bVar.I = false;
        b5bVar.m = true;
        b5bVar.h = true;
        if (this.w) {
            b5bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(hp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                b5b b5bVar2 = this.a;
                b5bVar2.l = new d32(this, (byte) 11);
                b5bVar2.r = (byte) 17;
                b5bVar2.s = (byte) 18;
                b5bVar2.t = (byte) 19;
                b5bVar2.P = gyb.A6;
                b5bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
