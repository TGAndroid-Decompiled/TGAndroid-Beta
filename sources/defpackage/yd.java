package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class yd implements by7, fsa {
    public final byte a;
    public final FrameLayout b;

    public yd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ce9 ce9Var = (ce9) recyclerView;
                yl0.a(ce9Var, canvas, rectF, ce9Var, frameLayout);
                return;
            default:
                ce9 ce9Var2 = (ce9) recyclerView;
                yl0.a(ce9Var2, canvas, rectF, ce9Var2, frameLayout);
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        wad wadVar = zadVar.a;
        if (i >= 30) {
            uu5 f = wadVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(wadVar.i().a, wadVar.i().b, wadVar.i().c, wadVar.i().d);
        }
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(rect.left, rect.top, rect.right, rect.bottom + ul.n);
        frameLayout.requestLayout();
        return zadVar;
    }
}
