package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class y05 extends View {
    public final Paint a;
    public final RectF b;
    public TL_stars.starGiftAttributeBackdrop c;

    public y05(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        Paint paint = this.a;
        if (paint.getShader() == null && getWidth() > 0) {
            float width = 0.7f * getWidth();
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c;
            paint.setShader(new RadialGradient(getWidth() / 2.0f, getHeight() / 2.0f, width, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, (float[]) null, Shader.TileMode.CLAMP));
        }
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
    }
}
