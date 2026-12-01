package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class wub extends FrameLayout {
    public final int a;
    public final Rect b;
    public final uvb c;

    public wub(uvb uvbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = uvbVar;
        this.a = i;
        this.b = rect;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        uvb uvbVar = this.c;
        Drawable drawable = uvbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(uvbVar.X.getLeft() - rect.left, 0, uvbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        uvbVar.r.draw(canvas);
    }
}
