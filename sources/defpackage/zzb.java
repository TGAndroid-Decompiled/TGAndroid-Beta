package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class zzb extends FrameLayout {
    public final int a;
    public final Rect b;
    public final w0c c;

    public zzb(w0c w0cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = w0cVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        w0c w0cVar = this.c;
        Drawable drawable = w0cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(w0cVar.X.getLeft() - rect.left, 0, w0cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        w0cVar.r.draw(canvas);
    }
}
