package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_wallet;
public final class wqf extends ijf {
    public final ArrayList a;
    public final Context b;
    public final ule c;
    public final Rect d;
    public final int e;
    public final kt7[] f;

    public wqf(ArrayList arrayList, Context context, ule uleVar, Rect rect, int i, kt7[] kt7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = uleVar;
        this.d = rect;
        this.e = i;
        this.f = kt7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        kt7[] kt7VarArr = this.f;
        frameLayout.addView(wrf.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, kt7VarArr, true), euh.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = nm.M(20.0f);
        int i2 = yle.X5;
        ule uleVar = this.c;
        ShapeDrawable a0 = yle.a0(M, 0, yle.u0(i2, uleVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        wme M2 = ane.M(i2);
        frameLayout.setBackground(insetDrawable);
        ane.j(frameLayout, insetDrawable, M2, null, uleVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
