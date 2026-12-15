package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class wrb extends a5b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public wrb(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        z4b z4bVar = new z4b(this.s);
        this.a = z4bVar;
        z4bVar.N = 106;
        int i = 0;
        z4bVar.L = false;
        z4bVar.G = false;
        z4bVar.J = true;
        z4bVar.H = true;
        z4bVar.I = false;
        z4bVar.m = true;
        z4bVar.h = true;
        if (this.w) {
            z4bVar.k = bm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(hp2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                z4b z4bVar2 = this.a;
                z4bVar2.l = new d32(this, (byte) 11);
                z4bVar2.r = (byte) 17;
                z4bVar2.s = (byte) 18;
                z4bVar2.t = (byte) 19;
                z4bVar2.P = eyb.A6;
                z4bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
