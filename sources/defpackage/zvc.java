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
public final class zvc extends ooc {
    public final ArrayList a;
    public final Context b;
    public final stb c;
    public final Rect d;
    public final int e;
    public final mp7[] f;

    public zvc(ArrayList arrayList, Context context, stb stbVar, Rect rect, int i, mp7[] mp7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = stbVar;
        this.d = rect;
        this.e = i;
        this.f = mp7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        mp7[] mp7VarArr = this.f;
        frameLayout.addView(ywc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, mp7VarArr, true), sye.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = pl.M(20.0f);
        int i2 = wtb.d6;
        stb stbVar = this.c;
        ShapeDrawable c0 = wtb.c0(M, 0, wtb.v0(i2, stbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        qub M2 = uub.M(i2);
        frameLayout.setBackground(insetDrawable);
        uub.j(frameLayout, insetDrawable, M2, null, stbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
