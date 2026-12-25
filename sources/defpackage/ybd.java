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
public final class ybd extends g4d {
    public final ArrayList a;
    public final Context b;
    public final z6c c;
    public final Rect d;
    public final int e;
    public final az7[] f;

    public ybd(ArrayList arrayList, Context context, z6c z6cVar, Rect rect, int i, az7[] az7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = z6cVar;
        this.d = rect;
        this.e = i;
        this.f = az7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        az7[] az7VarArr = this.f;
        frameLayout.addView(ycd.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, az7VarArr, true), eff.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = cn.M(20.0f);
        int i2 = d7c.X5;
        z6c z6cVar = this.c;
        ShapeDrawable a0 = d7c.a0(M, 0, d7c.u0(i2, z6cVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        b8c M2 = f8c.M(i2);
        frameLayout.setBackground(insetDrawable);
        f8c.j(frameLayout, insetDrawable, M2, null, z6cVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
