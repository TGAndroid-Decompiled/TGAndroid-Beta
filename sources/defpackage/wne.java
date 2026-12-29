package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class wne extends FrameLayout {
    public final int a;
    public final Rect b;
    public final ooe c;

    public wne(ooe ooeVar, Context context, int i, Rect rect) {
        super(context);
        this.c = ooeVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ooe ooeVar = this.c;
        Drawable drawable = ooeVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(ooeVar.a0.getLeft() - rect.left, 0, ooeVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        ooeVar.r.draw(canvas);
    }
}
