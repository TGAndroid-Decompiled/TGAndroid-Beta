package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class yce extends j3b {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public yce(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        i3b i3bVar = new i3b(this.s);
        this.a = i3bVar;
        i3bVar.N = 106;
        int i = 0;
        i3bVar.L = false;
        i3bVar.G = false;
        i3bVar.J = true;
        i3bVar.H = true;
        i3bVar.I = false;
        i3bVar.m = true;
        i3bVar.h = true;
        if (this.w) {
            i3bVar.k = nm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(ro2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                i3b i3bVar2 = this.a;
                i3bVar2.l = new x22(this, (byte) 11);
                i3bVar2.r = (byte) 17;
                i3bVar2.s = (byte) 18;
                i3bVar2.t = (byte) 19;
                i3bVar2.P = aje.A6;
                i3bVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
