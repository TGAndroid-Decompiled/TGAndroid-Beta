package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public class w0f extends dz0 {
    public final int k1;
    public final GradientDrawable l1;
    public final g1f m1;
    public int n1;

    public w0f(Context context, e eVar, g1f g1fVar, wie wieVar) {
        super(1, wieVar, context, true);
        this.k1 = nm.M(12.0f);
        this.l1 = new GradientDrawable();
        v0f v0fVar = new v0f(this, context);
        v0fVar.addView(g1fVar, nqh.c(-1.0f, -1));
        this.b = v0fVar;
        this.m1 = g1fVar;
        g1fVar.setParentFragment(eVar);
        g1fVar.setOnScrollListener(new t0f(this));
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        g1f g1fVar = this.m1;
        Objects.requireNonNull(g1fVar);
        v20 v20Var = new v20(g1fVar, (byte) 24);
        y0f y0fVar = g1fVar.h;
        arrayList.add(new eke(y0fVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.I5));
        arrayList.add(new eke(y0fVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K5));
        f1f f1fVar = g1fVar.s;
        qx qxVar = g1fVar.n;
        f1fVar.getClass();
        xc4.a(arrayList, v20Var);
        arrayList.add(new eke(qxVar, 4, new Class[]{vc4.class}, new String[]{"delButton"}, (Drawable[]) null, (dke) null, aje.Ai));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.wi));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.zi));
        zcb zcbVar = g1fVar.w;
        zcbVar.getClass();
        xc4.a(arrayList, v20Var);
        int i = aje.Ff;
        arrayList.add(new eke(qxVar, 4, new Class[]{vbb.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(qxVar, 4, new Class[]{vbb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(qxVar, 8, new Class[]{vbb.class}, new String[]{"buttonView"}, (Drawable[]) null, (dke) null, aje.Hf));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.Gf));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i));
        ImageView imageView = zcbVar.P;
        int i2 = aje.xf;
        arrayList.add(new eke(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(zcbVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(g1fVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.P5));
        arrayList.add(new eke(g1fVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        g1f g1fVar = this.m1;
        yv7 f = yv7.f(g1fVar.a);
        f.n(g1fVar, yv7.z0);
        f.n(g1fVar, yv7.B0);
        yv7.e().k(yv7.m1, 2);
    }

    @Override
    public final void o0(boolean z) {
        this.s0 = true;
    }

    @Override
    public final void show() {
        super.show();
        yv7.e().k(yv7.l1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.rj));
        hashSet.add(Integer.valueOf(aje.b5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
