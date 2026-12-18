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
public final class wad extends h3d {
    public final ArrayList a;
    public final Context b;
    public final f6c c;
    public final Rect d;
    public final int e;
    public final dy7[] f;

    public wad(ArrayList arrayList, Context context, f6c f6cVar, Rect rect, int i, dy7[] dy7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = f6cVar;
        this.d = rect;
        this.e = i;
        this.f = dy7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        dy7[] dy7VarArr = this.f;
        frameLayout.addView(vbd.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, dy7VarArr, true), zdf.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = cm.M(20.0f);
        int i2 = j6c.X5;
        f6c f6cVar = this.c;
        ShapeDrawable Z = j6c.Z(M, 0, j6c.u0(i2, f6cVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        i7c M2 = m7c.M(i2);
        frameLayout.setBackground(insetDrawable);
        m7c.j(frameLayout, insetDrawable, M2, null, f6cVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
