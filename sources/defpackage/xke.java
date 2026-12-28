package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class xke extends FrameLayout {
    public final int a;
    public final Rect b;
    public final ple c;

    public xke(ple pleVar, Context context, int i, Rect rect) {
        super(context);
        this.c = pleVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ple pleVar = this.c;
        Drawable drawable = pleVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(pleVar.a0.getLeft() - rect.left, 0, pleVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        pleVar.r.draw(canvas);
    }
}
