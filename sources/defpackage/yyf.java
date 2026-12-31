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
public final class yyf extends mrf {
    public final ArrayList a;
    public final Context b;
    public final wue c;
    public final Rect d;
    public final int e;
    public final ep7[] f;

    public yyf(ArrayList arrayList, Context context, wue wueVar, Rect rect, int i, ep7[] ep7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = wueVar;
        this.d = rect;
        this.e = i;
        this.f = ep7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        ep7[] ep7VarArr = this.f;
        frameLayout.addView(wzf.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, ep7VarArr, true), g2i.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = pm.M(20.0f);
        int i2 = ave.X5;
        wue wueVar = this.c;
        ShapeDrawable a0 = ave.a0(M, 0, ave.u0(i2, wueVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        xve M2 = bwe.M(i2);
        frameLayout.setBackground(insetDrawable);
        bwe.j(frameLayout, insetDrawable, M2, null, wueVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
