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
public class z9e extends d01 {
    public final int k1;
    public final GradientDrawable l1;
    public final nae m1;
    public int n1;

    public z9e(Context context, e eVar, nae naeVar, krd krdVar) {
        super(1, krdVar, context, true);
        this.k1 = an.M(12.0f);
        this.l1 = new GradientDrawable();
        y9e y9eVar = new y9e(this, context);
        y9eVar.addView(naeVar, tzg.c(-1.0f, -1));
        this.b = y9eVar;
        this.m1 = naeVar;
        naeVar.setParentFragment(eVar);
        naeVar.setOnScrollListener(new w9e(this));
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        nae naeVar = this.m1;
        Objects.requireNonNull(naeVar);
        k30 k30Var = new k30(naeVar, (byte) 24);
        cae caeVar = naeVar.h;
        arrayList.add(new ssd(caeVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.I5));
        arrayList.add(new ssd(caeVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.K5));
        mae maeVar = naeVar.s;
        dae daeVar = naeVar.n;
        maeVar.getClass();
        pg4.a(arrayList, k30Var);
        arrayList.add(new ssd(daeVar, 4, new Class[]{mg4.class}, new String[]{"delButton"}, (Drawable[]) null, (rsd) null, ord.Ai));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.wi));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.zi));
        iob iobVar = naeVar.w;
        iobVar.getClass();
        pg4.a(arrayList, k30Var);
        int i = ord.Ff;
        arrayList.add(new ssd(daeVar, 4, new Class[]{dnb.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(daeVar, 4, new Class[]{dnb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(daeVar, 8, new Class[]{dnb.class}, new String[]{"buttonView"}, (Drawable[]) null, (rsd) null, ord.Hf));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.Gf));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i));
        ImageView imageView = iobVar.P;
        int i2 = ord.xf;
        arrayList.add(new ssd(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(iobVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(naeVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.P5));
        arrayList.add(new ssd(naeVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        nae naeVar = this.m1;
        e38 f = e38.f(naeVar.a);
        f.n(naeVar, e38.z0);
        f.n(naeVar, e38.B0);
        e38.e().k(e38.m1, 2);
    }

    @Override
    public final void o0(boolean z) {
        this.s0 = true;
    }

    @Override
    public final void show() {
        super.show();
        e38.e().k(e38.l1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.rj));
        hashSet.add(Integer.valueOf(ord.b5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
