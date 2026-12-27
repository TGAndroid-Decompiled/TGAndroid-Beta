package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class ye1 {
    public final int a;
    public final Drawable b;
    public final p71 c;
    public final go d;
    public final go e;
    public final RectF f;
    public String g;
    public eod h;
    public eod i;
    public float j;
    public boolean k;
    public final ze1 l;

    public ye1(ze1 ze1Var, int i) {
        int i2;
        this.l = ze1Var;
        this.c = new p71(ze1Var);
        d93 d93Var = d93.h;
        this.d = new go(ze1Var, 0L, 260L, d93Var);
        this.e = new go(ze1Var, 0L, 260L, d93Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = ze1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230937;
        } else {
            i2 = 2131230936;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = an.M(30.0f);
        int i = this.a;
        ze1 ze1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(an.M(8.0f) + f, (ze1Var.h - an.M(8.0f)) - f);
        }
        return (M / 2.0f) + ze1Var.n + an.M(8.0f);
    }

    public final void b(String str) {
        eod eodVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ze1 ze1Var = this.l;
        if (str == null) {
            eodVar = null;
        } else {
            eod eodVar2 = new eod(str, 14.0f, an.o());
            eodVar2.p = w50.d(110.0f, ze1Var.getWidth(), an.M(40.0f));
            eodVar = eodVar2;
        }
        this.h = eodVar;
        ze1Var.invalidate();
    }
}
