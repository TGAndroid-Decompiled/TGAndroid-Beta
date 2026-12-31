package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class xoe extends gya {
    public Paint[] r;
    public final byte s;
    public final boolean w;

    public xoe(Context context, int i, int i2) {
        super(context);
        this.s = i;
        this.w = i2;
        c();
    }

    @Override
    public final void a() {
        fya fyaVar = new fya(this.s);
        this.a = fyaVar;
        fyaVar.N = 106;
        int i = 0;
        fyaVar.L = false;
        fyaVar.G = false;
        fyaVar.J = true;
        fyaVar.H = true;
        fyaVar.I = false;
        fyaVar.m = true;
        fyaVar.h = true;
        if (this.w) {
            fyaVar.k = pm.M(24.0f);
        }
        this.r = new Paint[20];
        while (true) {
            Paint[] paintArr = this.r;
            if (i < paintArr.length) {
                paintArr[i] = new Paint(1);
                this.r[i].setColorFilter(new PorterDuffColorFilter(en2.f(i / (this.r.length - 1), -13729319, -14238726), PorterDuff.Mode.SRC_IN));
                i++;
            } else {
                fya fyaVar2 = this.a;
                fyaVar2.l = new u12(this, (byte) 11);
                fyaVar2.r = (byte) 17;
                fyaVar2.s = (byte) 18;
                fyaVar2.t = (byte) 19;
                fyaVar2.P = ave.A6;
                fyaVar2.c();
                return;
            }
        }
    }

    @Override
    public final int getStarsRectWidth() {
        return getMeasuredWidth();
    }
}
