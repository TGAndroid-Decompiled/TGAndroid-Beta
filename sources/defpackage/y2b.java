package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class y2b extends FrameLayout {
    public final byte a;
    public final Object b;
    public final Object c;

    public y2b(Context context) {
        super(context);
        this.a = (byte) 0;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, b1f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(am.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, b1f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public final void a(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = (ImageView) this.b;
        if (z) {
            am.O3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 4:
                hzc hzcVar = (hzc) this.c;
                if (view == hzcVar.A0 && hzcVar.G) {
                    int save = canvas.save();
                    canvas.concat(hzcVar.J);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restoreToCount(save);
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 2:
                super.invalidate();
                m7 m7Var = ((zyb) this.c).v0;
                if (m7Var != null) {
                    m7Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((md) this.b);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 4:
                getViewTreeObserver().removeOnPreDrawListener((md) this.b);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 1:
                int intrinsicHeight = jwb.i3.getIntrinsicHeight();
                jwb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                jwb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((zyb) obj2).getThemedColor(jwb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 2:
                int[] iArr = (int[]) obj;
                zyb zybVar = (zyb) obj2;
                if (!am.D) {
                    getLocationInWindow(iArr);
                    float translationY = zybVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        zybVar.u0.setTranslationY(-i);
                        zybVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < zybVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                canvas.save();
                ltc ltcVar = ((mtc) obj2).b;
                canvas.scale(ltcVar.getScaleX(), ltcVar.getScaleY(), ltcVar.getPivotX() + ltcVar.getLeft(), ltcVar.getPivotY() + ltcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(ltcVar.getLeft() - am.M(2.0f), ltcVar.getTop() - am.M(2.0f), am.M(2.0f) + ltcVar.getRight(), am.M(2.0f) + ltcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        float f;
        boolean z2;
        float f2;
        float f3;
        StaticLayout staticLayout;
        float f4;
        switch (this.a) {
            case 0:
                float f5 = 8.0f;
                int size = View.MeasureSpec.getSize(i) - am.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint = new TextPaint(textView.getPaint());
                    textPaint.setTextSize(am.M(12.0f));
                    float measureText = textPaint.measureText(text, 0, text.length());
                    float f6 = size;
                    if (measureText > f6) {
                        textPaint.setTextSize(am.M(11.0f));
                        String[] split = text.toString().split("\\s+");
                        int length = split.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length) {
                                if (textPaint.measureText(split[i5]) > f6) {
                                    staticLayout = null;
                                    z = true;
                                    f4 = 12.0f;
                                    i3 = 2;
                                } else {
                                    i5++;
                                }
                            } else {
                                f4 = 12.0f;
                                z = true;
                                i3 = 2;
                                staticLayout = new StaticLayout(text, textPaint, size, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                            }
                        }
                        if (staticLayout != null && staticLayout.getLineCount() <= i3) {
                            i4 = i3;
                            f = 11.0f;
                        } else {
                            f = Math.max(8.0f, (f6 * f4) / measureText);
                            i4 = z ? 1 : 0;
                        }
                    } else {
                        z = true;
                        i3 = 2;
                        i4 = 1;
                        f = 12.0f;
                    }
                    textView.setTextSize(z ? 1 : 0, f);
                    textView.setMaxLines(i4);
                    if (i4 == z) {
                        z2 = z ? 1 : 0;
                    } else {
                        z2 = false;
                    }
                    textView.setSingleLine(z2);
                    if (i4 == i3) {
                        f2 = 0.85f;
                    } else {
                        f2 = 1.0f;
                    }
                    textView.setLineSpacing(0.0f, f2);
                    if (i4 == i3) {
                        z = false;
                    }
                    textView.setIncludeFontPadding(z);
                    if (i4 == i3) {
                        f3 = 29.0f;
                    } else {
                        f3 = 35.0f;
                    }
                    layoutParams.topMargin = am.M(f3);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == i3) {
                        f5 = 4.0f;
                    }
                    layoutParams2.topMargin = am.M(f5);
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public y2b(hzc hzcVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = hzcVar;
        this.b = new md(this, (byte) 10);
    }

    public y2b(zyb zybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 2:
                this.c = zybVar;
                super(context);
                this.b = new int[2];
                return;
            default:
                this.c = zybVar;
                this.b = new Paint();
                return;
        }
    }

    public y2b(mtc mtcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 3;
        this.c = mtcVar;
        this.b = drawable;
    }
}
