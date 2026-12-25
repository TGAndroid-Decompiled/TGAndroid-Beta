package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class y34 extends v34 {
    public kk9 i;
    public kk9 j;
    public int k;
    public final io l;
    public Timer m;
    public final btb n;
    public final ArrayList o;
    public final z34 p;

    public y34(z34 z34Var) {
        super(z34Var);
        ArrayList arrayList;
        this.p = z34Var;
        this.i = new kk9(z34Var);
        this.j = new kk9(z34Var);
        this.l = new io(z34Var);
        this.n = new btb(z34Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = cn.M(44.0f);
        this.c = cn.M(36.0f);
        b44 b44Var = z34Var.f;
        int i = b44.B1;
        ArrayList arrayList2 = i57.e0(b44Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(pl9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new b53((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((pl9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - cn.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        btb btbVar = this.n;
        btbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        btbVar.draw(canvas);
        Rect rect = cn.Q;
        float M2 = cn.M(30.0f) / 2.0f;
        rect.set((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
        float f4 = this.l.f(false, 1.0f);
        this.j.c(rect);
        this.i.c(rect);
        if (f4 == 1.0f) {
            this.i.a(canvas);
        } else {
            canvas.save();
            float f5 = 1.0f - f4;
            canvas.scale(f5, f5, rectF.centerX(), rectF.top);
            kk9 kk9Var = this.j;
            kk9Var.h = f5;
            kk9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            kk9 kk9Var2 = this.i;
            kk9Var2.h = f4;
            kk9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void b(boolean z) {
        this.i.b(z);
        this.j.b(z);
        Timer timer = this.m;
        if (timer != null) {
            timer.cancel();
            this.m = null;
        }
        if (z) {
            Timer timer2 = new Timer();
            this.m = timer2;
            timer2.schedule(new x34(this, (byte) 0), 2000L, 2000L);
        }
    }
}
