package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
public final class zu4 extends FrameLayout {
    public static final float[] w = {0.0f, -10.5f, 0.33f, 0.0f, 5.5f, 230.0f, 0.0f, -12.3f, 0.99f, 0.0f, 4.5f, 230.0f, 1.0f, 12.8f, 0.15f, 0.0f, 3.5f, 230.0f, 1.0f, 11.2f, 0.79f, 0.0f, 4.5f, 230.0f, 0.0f, 11.2f, 0.0f, -11.0f, 6.0f, 51.0f, 1.0f, -30.5f, 0.0f, -11.0f, 6.0f, 51.0f};
    public static final float[] x = {150.0f, 22.0f, 7.0f, 0.0f, 210.0f, 22.0f, 7.0f, 0.0f, 120.0f, 35.0f, 6.0f, 0.0f, 240.0f, 35.0f, 6.0f, 0.0f, 181.0f, 42.0f, 20.0f, 1.0f, 114.0f, 56.0f, 17.0f, 2.0f, 246.0f, 56.0f, 17.0f, 3.0f, 15.0f, 59.0f, 15.0f, 3.0f, 80.0f, 59.0f, 6.0f, 0.0f, 280.0f, 58.0f, 6.0f, 0.0f, 339.0f, 60.0f, 15.0f, 4.0f, 66.0f, 80.0f, 15.0f, 4.0f, 297.0f, 83.0f, 17.0f, 2.0f, 62.0f, 118.0f, 17.0f, 3.0f, 299.0f, 124.0f, 18.0f, 1.0f, 45.0f, 129.0f, 6.0f, 0.0f, 316.0f, 130.0f, 6.0f, 0.0f, 27.0f, 152.0f, 13.0f, 1.0f, 85.0f, 148.0f, 6.0f, 0.0f, 276.0f, 148.0f, 6.0f, 0.0f, 348.0f, 152.0f, 14.0f, 4.0f, 83.0f, 168.0f, 17.0f, 4.0f, 277.0f, 170.0f, 15.0f, 2.0f, 179.0f, 180.0f, 15.0f, 3.0f};
    public final Paint a;
    public final Paint b;
    private final Path c;
    private final Path d;
    public final Drawable[] e;
    public final int[] f;
    public final TextView h;
    public final Rect n;
    public final Rect r;
    public final RectF s;

    public zu4(Activity activity, String str) {
        super(activity);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Drawable[5];
        this.n = new Rect();
        this.r = new Rect();
        this.s = new RectF();
        setWillNotDraw(false);
        int hashCode = str.toLowerCase(Locale.ROOT).hashCode();
        int i = hashCode % 19;
        if (i == 0) {
            i = 0;
        } else if ((((hashCode ^ 19) >> 31) | 1) <= 0) {
            i += 19;
        }
        int b = we0.b(av4.a[i][1]);
        int[] iArr = b < 0 ? null : new int[]{we0.b[b], we0.c[b], we0.d[b], we0.e[b]};
        this.f = iArr == null ? new int[]{-8614926, -10788903, -12960344, -2301697} : iArr;
        int[] iArr2 = {0, 2131231059, 2131231108, 2131232720, 2131232786};
        int i2 = 1;
        while (true) {
            Drawable[] drawableArr = this.e;
            if (i2 < drawableArr.length) {
                drawableArr[i2] = activity.getResources().getDrawable(iArr2[i2]).mutate();
                this.e[i2].setColorFilter(new PorterDuffColorFilter(this.f[2], PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                this.b.setColor(-1);
                TextView textView = new TextView(activity);
                this.h = textView;
                textView.setTypeface(bm.q1("fonts/rextrabold.ttf"));
                textView.setTextColor(-1);
                textView.setTextSize(1, 40.0f);
                textView.setSingleLine();
                textView.setGravity(17);
                textView.setText("@".concat(str));
                addView(textView, j3f.d(-1, -2.0f, 48, 0.0f, 78.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(activity);
                textView2.setTextColor(this.f[3]);
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setText(ii6.M0(2131750469, null));
                addView(textView2, j3f.d(-1, -2.0f, 48, 20.0f, 132.0f, 20.0f, 0.0f));
                return;
            }
        }
    }

    public final void a(float f, float f2, float f3, int i, Canvas canvas) {
        this.d.rewind();
        float f4 = f2 - f3;
        this.d.moveTo(f, f4);
        float f5 = 0.28f * f3 * 0.3f;
        float f6 = f + f5;
        float f7 = f2 - f5;
        this.d.quadTo(f6, f7, f + f3, f2);
        float f8 = f2 + f5;
        this.d.quadTo(f6, f8, f, f2 + f3);
        float f9 = f - f5;
        this.d.quadTo(f9, f8, f - f3, f2);
        this.d.quadTo(f9, f7, f, f4);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawPath(this.d, paint);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        zu4 zu4Var = this;
        canvas.save();
        canvas.clipPath(zu4Var.c);
        canvas.drawRect(0.0f, 0.0f, zu4Var.getWidth(), zu4Var.getHeight(), zu4Var.a);
        TextView textView = zu4Var.h;
        float measureText = textView.getPaint().measureText(textView.getText().toString());
        float f2 = 2.0f;
        float y = ds1.y(textView.getWidth(), measureText, 2.0f, textView.getX());
        float f3 = y + measureText;
        float y2 = textView.getY() + textView.getBaseline();
        Rect rect = zu4Var.r;
        RectF rectF = zu4Var.s;
        rectF.set(rect.left + y, rect.top + y2, rect.right + y, rect.bottom + y2);
        rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
        float width = (zu4Var.getWidth() - bm.M(360.0f)) / 2.0f;
        int i = 0;
        int i2 = 0;
        while (i2 < 96) {
            float[] fArr = x;
            float M = bm.M(fArr[i2]) + width;
            float M2 = bm.M(fArr[i2 + 1]);
            float M3 = bm.M(fArr[i2 + 2]) / f2;
            int i3 = (int) fArr[i2 + 3];
            float f4 = M - M3;
            float f5 = M2 - M3;
            float f6 = M + M3;
            float f7 = f2;
            float f8 = M2 + M3;
            if (!rectF.intersects(f4, f5, f6, f8)) {
                if (i3 == 0) {
                    zu4Var.a(M, M2, M3, 51, canvas);
                } else {
                    Drawable[] drawableArr = zu4Var.e;
                    drawableArr[i3].setBounds((int) f4, (int) f5, (int) f6, (int) f8);
                    drawableArr[i3].setAlpha(68);
                    drawableArr[i3].draw(canvas);
                }
            }
            i2 += 4;
            f2 = f7;
        }
        Canvas canvas2 = canvas;
        float f9 = f2;
        super.dispatchDraw(canvas);
        float f10 = -zu4Var.n.top;
        while (i < 36) {
            float[] fArr2 = w;
            if (fArr2[i] == 0.0f) {
                f = y;
            } else {
                f = f3;
            }
            zu4Var.a(f + bm.M(fArr2[i + 1]), e37.z(1.0f, fArr2[i + 2], f10, y2) + bm.M(fArr2[i + 3]), bm.M(fArr2[i + 4]) / f9, (int) fArr2[i + 5], canvas2);
            i += 6;
            zu4Var = this;
            canvas2 = canvas;
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        Rect rect;
        int size = View.MeasureSpec.getSize(i) - bm.M(64.0f);
        TextView textView = this.h;
        textView.setTextSize(1, 40.0f);
        float measureText = textView.getPaint().measureText(textView.getText().toString());
        float f2 = size;
        if (measureText > f2 && measureText > 0.0f) {
            f = Math.max(20.0f, (f2 * 40.0f) / measureText);
            textView.setTextSize(1, f);
        } else {
            f = 40.0f;
        }
        TextPaint paint = textView.getPaint();
        paint.getTextBounds("k", 0, 1, this.n);
        textView.setTranslationY(((40.0f / f) - 1.0f) * ((-paint.getFontMetrics().top) + rect.top));
        String charSequence = textView.getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), this.r);
        super.onMeasure(i, i2);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        float f2 = i2;
        int[] iArr = this.f;
        this.a.setShader(new RadialGradient(f / 2.0f, 0.55f * f2, Math.max(i, i2) * 0.6f, iArr[0], iArr[1], Shader.TileMode.CLAMP));
        float M = bm.M(12.0f);
        this.c.rewind();
        this.c.addRoundRect(0.0f, 0.0f, f, f2 + M, M, M, Path.Direction.CW);
    }
}
