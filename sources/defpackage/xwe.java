package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class xwe extends FrameLayout {
    public final int a;
    public final Rect b;
    public final kxe c;

    public xwe(kxe kxeVar, Context context, int i, Rect rect) {
        super(context);
        this.c = kxeVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kxe kxeVar = this.c;
        Drawable drawable = kxeVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(kxeVar.a0.getLeft() - rect.left, 0, kxeVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        kxeVar.r.draw(canvas);
    }
}
