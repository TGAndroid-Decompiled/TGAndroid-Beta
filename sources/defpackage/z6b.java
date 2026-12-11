package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class z6b extends k3b {
    public Paint[] r;
    public final short s;
    public final byte w;

    public z6b(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        int i;
        int f;
        float f2;
        int i2;
        int i3;
        j3b j3bVar = new j3b(this.s);
        this.a = j3bVar;
        j3bVar.N = 105;
        int i4 = 0;
        j3bVar.L = false;
        j3bVar.G = false;
        j3bVar.J = true;
        j3bVar.H = true;
        j3bVar.I = false;
        j3bVar.m = true;
        j3bVar.h = true;
        byte b = this.w;
        if (b == 1) {
            j3bVar.k = am.M(24.0f);
        }
        if (b == 2) {
            i = 40;
        } else {
            i = 20;
        }
        this.r = new Paint[i];
        while (true) {
            Paint[] paintArr = this.r;
            if (i4 >= paintArr.length) {
                break;
            }
            paintArr[i4] = new Paint(1);
            if (b == 2) {
                if (i4 >= 20) {
                    f2 = (i4 - 20) / 19.0f;
                    i2 = -1005568;
                    i3 = -2062336;
                } else if (i4 % 5 == 0) {
                    f = -2340;
                } else {
                    f2 = i4 / 19.0f;
                    i2 = -10645;
                    i3 = -20165;
                }
                f = vo2.f(f2, i2, i3);
            } else {
                f = vo2.f(i4 / (this.r.length - 1), -371690, -14281);
            }
            this.r[i4].setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN));
            i4++;
        }
        j3b j3bVar2 = this.a;
        j3bVar2.l = new d32(this, (byte) 10);
        j3bVar2.r = (byte) 17;
        j3bVar2.s = (byte) 18;
        j3bVar2.t = (byte) 19;
        if (b == 2) {
            j3bVar2.M = true;
            j3bVar2.r = (byte) 9;
            j3bVar2.s = (byte) 11;
            j3bVar2.t = (byte) 13;
            j3bVar2.o = 1.6f;
            j3bVar2.x = (short) 1400;
            j3bVar2.y = (short) 1600;
            j3bVar2.K = true;
        }
        j3bVar2.P = jwb.G6;
        j3bVar2.c();
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
