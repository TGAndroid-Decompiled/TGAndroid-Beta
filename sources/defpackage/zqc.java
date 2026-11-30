package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class zqc {
    public final tl a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final mpc k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public zqc(TLRPC.User user, mpc mpcVar, int i) {
        this.k = mpcVar;
        this.l = i;
        boolean e = l96.e(512);
        long o = cec.o(user);
        if (e && o != 0) {
            tl tlVar = new tl(i, 13, mpcVar, false);
            this.a = tlVar;
            tlVar.j(o, false);
            tlVar.k(-16777216);
            tlVar.w = this.m;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = ofFloat;
            ofFloat.addUpdateListener(new voc(this, mpcVar, (byte) 3));
            this.e = gl.M(12.0f) + this.c;
            this.f = gl.M(12.0f) + this.d;
            SecureRandom secureRandom = Utilities.b;
            this.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
            this.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
            this.b.setInterpolator(new LinearInterpolator());
            this.b.addListener(new yqc(this));
            this.b.setDuration(2000L);
        }
    }

    public final void a(Canvas canvas) {
        tl tlVar = this.a;
        if (tlVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, gl.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        tlVar.setBounds(i, i2, i + i3, i3 + i2);
        tlVar.w = this.m;
        tlVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        int i3;
        ml mlVar;
        tl tlVar = this.a;
        if (tlVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (!this.q) {
                Drawable drawable = tlVar.f[0];
                if ((drawable instanceof vl) && ((mlVar = ((vl) drawable).k) == null || !mlVar.C())) {
                    return;
                }
                this.q = true;
                if (this.i > this.o / 2) {
                    i3 = gl.M(12.0f);
                } else {
                    i3 = -gl.M(12.0f);
                }
                this.p = i3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new t43(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new xqc(this, (byte) 0));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, 255, 255);
                ofInt.setInterpolator(t43.f);
                ofInt.addUpdateListener(new xqc(this, (byte) 1));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
