package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.View;
public final class zs7 extends View implements o06 {
    public final Paint a;
    public int b;
    public int c;
    public final jt7 d;

    public zs7(jt7 jt7Var, Context context) {
        super(context);
        this.d = jt7Var;
        this.a = new Paint();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int themedColor = this.d.getThemedColor(vxb.X5);
        Paint paint = this.a;
        if (paint.getShader() == null || this.b != themedColor || this.c != getHeight()) {
            this.b = themedColor;
            this.c = getHeight();
            int alpha = Color.alpha(themedColor);
            paint.setShader(new LinearGradient(0.0f, o40.d(60.0f, getHeight(), 0), 0.0f, getHeight(), new int[]{hp2.o(themedColor, (alpha * 232) / 285), hp2.o(themedColor, (alpha * 176) / 285), hp2.o(themedColor, (alpha * 96) / 285), hp2.o(themedColor, 0)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }
}
