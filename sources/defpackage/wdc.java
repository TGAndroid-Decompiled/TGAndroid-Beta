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
public class wdc extends vy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final kec j1;
    public int k1;

    public wdc(Context context, e eVar, kec kecVar, ewb ewbVar) {
        super(1, ewbVar, context, true);
        this.h1 = am.M(12.0f);
        this.i1 = new GradientDrawable();
        vdc vdcVar = new vdc(this, context);
        vdcVar.addView(kecVar, b1f.c(-1.0f, -1));
        this.b = vdcVar;
        this.j1 = kecVar;
        kecVar.setParentFragment(eVar);
        kecVar.setOnScrollListener(new tdc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        kec kecVar = this.j1;
        Objects.requireNonNull(kecVar);
        b20 b20Var = new b20(kecVar, (byte) 24);
        zdc zdcVar = kecVar.h;
        arrayList.add(new jxb(zdcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.O5));
        arrayList.add(new jxb(zdcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Q5));
        jec jecVar = kecVar.s;
        aec aecVar = kecVar.n;
        jecVar.getClass();
        ob4.a(arrayList, b20Var);
        arrayList.add(new jxb(aecVar, 4, new Class[]{lb4.class}, new String[]{"delButton"}, (Drawable[]) null, (ixb) null, jwb.Gi));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.Ci));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.Fi));
        hdb hdbVar = kecVar.w;
        hdbVar.getClass();
        ob4.a(arrayList, b20Var);
        int i = jwb.Lf;
        arrayList.add(new jxb(aecVar, 4, new Class[]{bcb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(aecVar, 4, new Class[]{bcb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(aecVar, 8, new Class[]{bcb.class}, new String[]{"buttonView"}, (Drawable[]) null, (ixb) null, jwb.Nf));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.Mf));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i));
        ImageView imageView = hdbVar.M;
        int i2 = jwb.Df;
        arrayList.add(new jxb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(hdbVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(kecVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.V5));
        arrayList.add(new jxb(kecVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        kec kecVar = this.j1;
        ru7 f = ru7.f(kecVar.a);
        f.n(kecVar, ru7.z0);
        f.n(kecVar, ru7.B0);
        ru7.e().k(ru7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        ru7.e().k(ru7.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.xj));
        hashSet.add(Integer.valueOf(jwb.h5));
    }
}
