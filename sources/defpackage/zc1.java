package defpackage;

import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
public final class zc1 {
    public final int a;
    public final Drawable b;
    public final t51 c;
    public final tm d;
    public final tm e;
    public final RectF f;
    public String g;
    public mqb h;
    public mqb i;
    public float j;
    public boolean k;
    public final ad1 l;

    public zc1(ad1 ad1Var, int i) {
        int i2;
        this.l = ad1Var;
        this.c = new t51(ad1Var);
        j63 j63Var = j63.h;
        this.d = new tm(ad1Var, 0L, 260L, j63Var);
        this.e = new tm(ad1Var, 0L, 260L, j63Var);
        this.f = new RectF();
        this.a = i;
        Resources resources = ad1Var.getContext().getResources();
        if (i < 0) {
            i2 = 2131230936;
        } else {
            i2 = 2131230935;
        }
        this.b = resources.getDrawable(i2).mutate();
    }

    public final float a() {
        float M = ol.M(30.0f);
        int i = this.a;
        ad1 ad1Var = this.l;
        if (i < 0) {
            float f = M / 2.0f;
            return Math.max(ol.M(8.0f) + f, (ad1Var.h - ol.M(8.0f)) - f);
        }
        return (M / 2.0f) + ad1Var.n + ol.M(8.0f);
    }

    public final void b(String str) {
        mqb mqbVar;
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        this.g = str;
        ad1 ad1Var = this.l;
        if (str == null) {
            mqbVar = null;
        } else {
            mqb mqbVar2 = new mqb(str, 14.0f, ol.o());
            mqbVar2.p = z00.d(110.0f, ad1Var.getWidth(), ol.M(40.0f));
            mqbVar = mqbVar2;
        }
        this.h = mqbVar;
        ad1Var.invalidate();
    }
}
