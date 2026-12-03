package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
public final class x9a extends View {
    public final byte a = 0;
    public final Paint b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x9a(Activity activity, rtb rtbVar) {
        super(activity);
        this.c = new cn0(380L, this, j63.h);
        this.b = new Paint(1);
        this.d = rtbVar;
        zdc zdcVar = new zdc(true);
        this.e = zdcVar;
        zdcVar.setCallback(this);
        zdcVar.b(-1);
        zdcVar.i = true;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                ((zdc) this.e).d();
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                ((zdc) this.e).e();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        View[] viewPages;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                super.onDraw(canvas);
                int v0 = wtb.v0(wtb.Pe, (rtb) obj);
                Paint paint = this.b;
                paint.setColor(v0);
                canvas.drawCircle(width, height, ol.M(19.0f), paint);
                float f = ((cn0) obj2).e;
                float f2 = 1.0f - f;
                if (f2 > 0.0f) {
                    ct3.b(canvas, (zdc) obj3, f2 * 1.35f);
                    invalidate();
                }
                if (f > 0.0f) {
                    float M = ol.M(6.666f) * f;
                    float M2 = ol.M(2.666f) * f;
                    canvas.drawRoundRect(width - M, height - M, width + M, height + M, M2, M2, wtb.l0(-1));
                    return;
                }
                return;
            default:
                zvc zvcVar = (zvc) obj3;
                int T0 = zvcVar.T0();
                Paint paint2 = this.b;
                paint2.setColor(T0);
                ViewGroup viewGroup = zvcVar.S1;
                int[] iArr = (int[]) obj2;
                viewGroup.getLocationInWindow(iArr);
                int[] iArr2 = (int[]) obj;
                getLocationInWindow(iArr2);
                float f3 = iArr[0] - iArr2[0];
                View view = ((voc) viewGroup).getViewPages()[0];
                if (view != null) {
                    i2 = view.getPaddingLeft();
                    i = view.getPaddingRight();
                } else {
                    i = 0;
                    i2 = 0;
                }
                canvas.save();
                canvas.clipRect(i2 + f3, 0.0f, (f3 + viewGroup.getWidth()) - i, getHeight());
                for (View view2 : ((voc) viewGroup).getViewPages()) {
                    if (view2 != null && view2.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(view2.getLeft() + (iArr[0] - iArr2[0]), view2.getTop() + (iArr[1] - iArr2[1]));
                        canvas.concat(view2.getMatrix());
                        canvas.drawRect(view2.getPaddingLeft(), 0.0f, view2.getWidth() - view2.getPaddingRight(), ol.M(100.0f) + view2.getHeight(), paint2);
                        canvas.restore();
                    }
                }
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                ct3.d((zdc) this.e, i / 2.0f, i2 / 2.0f, 17);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                if (!super.verifyDrawable(drawable) && (drawable != ((zdc) this.e) || ((cn0) this.c).f)) {
                    return false;
                }
                return true;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public x9a(zvc zvcVar, Context context) {
        super(context);
        this.e = zvcVar;
        this.b = new Paint(1);
        this.c = new int[2];
        this.d = new int[2];
    }
}
