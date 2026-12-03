package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class x76 extends View {
    public final byte a = 1;
    public final Paint b;
    public final Drawable c;

    public x76(Context context, Context context2) {
        super(context);
        this.b = new Paint(1);
        this.c = context2.getDrawable(2131231607).mutate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Paint paint = this.b;
        Drawable drawable = this.c;
        switch (b) {
            case 0:
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                canvas.drawCircle(measuredWidth, measuredHeight, getMeasuredWidth() / 2.0f, paint);
                gq8.d().f(-ol.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - ol.M(2.0f), gq8.d().e());
                float M = ol.M(18.0f) / 2.0f;
                drawable.setBounds((int) (measuredWidth - M), (int) (measuredHeight - M), (int) (measuredWidth + M), (int) (measuredHeight + M));
                drawable.draw(canvas);
                return;
            default:
                float width = getWidth();
                float height = getHeight();
                if (paint.getShader() == null) {
                    paint.setShader(new LinearGradient(width, 0.0f, 0.0f, height, -4690704, -9794305, Shader.TileMode.CLAMP));
                }
                canvas.drawCircle(width / 2.0f, height / 2.0f, Math.min(width, height) / 2.0f, paint);
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                float min = (int) (Math.min(width, height) * 0.68f);
                drawable.setBounds(((int) (width - min)) / 2, ((int) (height - min)) / 2, ((int) (width + min)) / 2, ((int) (height + min)) / 2);
                drawable.draw(canvas);
                return;
        }
    }

    public x76(Context context, Paint paint, Drawable drawable) {
        super(context);
        this.b = paint;
        this.c = drawable;
    }
}
