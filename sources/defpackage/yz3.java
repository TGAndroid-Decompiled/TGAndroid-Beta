package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class yz3 extends vz3 {
    public qe9 i;
    public qe9 j;
    public int k;
    public final gn l;
    public Timer m;
    public final emb n;
    public final ArrayList o;
    public final zz3 p;

    public yz3(zz3 zz3Var) {
        super(zz3Var);
        ArrayList arrayList;
        this.p = zz3Var;
        this.i = new qe9(zz3Var);
        this.j = new qe9(zz3Var);
        this.l = new gn(zz3Var);
        this.n = new emb(zz3Var);
        this.o = new ArrayList();
        this.a = (byte) 3;
        this.b = bm.M(44.0f);
        this.c = bm.M(36.0f);
        b04 b04Var = zz3Var.f;
        int i = b04.y1;
        ArrayList arrayList2 = uz6.e0(b04Var.a).h;
        int i2 = 0;
        while (true) {
            int min = Math.min(arrayList2.size(), 8);
            arrayList = this.o;
            if (i2 >= min) {
                break;
            }
            arrayList.add(vf9.c((TLRPC.TL_availableReaction) arrayList2.get(i2)));
            i2++;
        }
        Collections.sort(arrayList, new t23((byte) 15));
        if (!this.o.isEmpty()) {
            this.i.e((vf9) this.o.get(this.k));
        }
        this.l.f(true, 1.0f);
    }

    @Override
    public final void a(Canvas canvas, float f, float f2) {
        float M = f2 - bm.M(4.0f);
        float f3 = this.b;
        RectF rectF = this.f;
        rectF.set((int) f, (int) M, (int) (f + f3), (int) (M + f3));
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        emb embVar = this.n;
        embVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        embVar.draw(canvas);
        Rect rect = bm.Q;
        float M2 = bm.M(30.0f) / 2.0f;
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
            qe9 qe9Var = this.j;
            qe9Var.h = f5;
            qe9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f4, f4, rectF.centerX(), rectF.bottom);
            qe9 qe9Var2 = this.i;
            qe9Var2.h = f4;
            qe9Var2.a(canvas);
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
            timer2.schedule(new xz3(this, (byte) 0), 2000L, 2000L);
        }
    }
}
