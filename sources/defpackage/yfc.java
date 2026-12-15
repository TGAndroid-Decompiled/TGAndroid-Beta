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
public class yfc extends vy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final mgc j1;
    public int k1;

    public yfc(Context context, e eVar, mgc mgcVar, ayb aybVar) {
        super(1, aybVar, context, true);
        this.h1 = bm.M(12.0f);
        this.i1 = new GradientDrawable();
        xfc xfcVar = new xfc(this, context);
        xfcVar.addView(mgcVar, j3f.c(-1.0f, -1));
        this.b = xfcVar;
        this.j1 = mgcVar;
        mgcVar.setParentFragment(eVar);
        mgcVar.setOnScrollListener(new vfc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        mgc mgcVar = this.j1;
        Objects.requireNonNull(mgcVar);
        b20 b20Var = new b20(mgcVar, (byte) 24);
        bgc bgcVar = mgcVar.h;
        arrayList.add(new izb(bgcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.I5));
        arrayList.add(new izb(bgcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.K5));
        lgc lgcVar = mgcVar.s;
        cgc cgcVar = mgcVar.n;
        lgcVar.getClass();
        fc4.a(arrayList, b20Var);
        arrayList.add(new izb(cgcVar, 4, new Class[]{cc4.class}, new String[]{"delButton"}, (Drawable[]) null, (hzb) null, eyb.Ai));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.wi));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.zi));
        yeb yebVar = mgcVar.w;
        yebVar.getClass();
        fc4.a(arrayList, b20Var);
        int i = eyb.Ff;
        arrayList.add(new izb(cgcVar, 4, new Class[]{sdb.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(cgcVar, 4, new Class[]{sdb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(cgcVar, 8, new Class[]{sdb.class}, new String[]{"buttonView"}, (Drawable[]) null, (hzb) null, eyb.Hf));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.Gf));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i));
        ImageView imageView = yebVar.M;
        int i2 = eyb.xf;
        arrayList.add(new izb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(yebVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(mgcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.P5));
        arrayList.add(new izb(mgcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        mgc mgcVar = this.j1;
        sv7 f = sv7.f(mgcVar.a);
        f.n(mgcVar, sv7.z0);
        f.n(mgcVar, sv7.B0);
        sv7.e().k(sv7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        sv7.e().k(sv7.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.rj));
        hashSet.add(Integer.valueOf(eyb.b5));
    }
}
