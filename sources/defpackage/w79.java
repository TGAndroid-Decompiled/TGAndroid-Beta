package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class w79 extends View {
    public static final int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final x98 f;
    public boolean h;
    public final ProfileActivity n;

    public w79(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        x98 adapter = profileActivity.r0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(cm.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(i83.j);
        ofFloat.addUpdateListener(new v79(this, (byte) 0));
        ofFloat.addListener(new ro4((byte) 24, this, profileActivity.q1));
        profileActivity.r0.b(new sl2(this, (byte) 1));
        adapter.a.registerObserver(new s83(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            u79 u79Var = profileActivity.Q;
            u79Var.N = u79Var.P;
            u79Var.O = u79Var.Q;
            u79Var.R = 0.0f;
            u79Var.S = 1;
        }
        profileActivity.Q.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.r0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - cm.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (cm.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = cm.m;
                float M = cm.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + cm.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = cm.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + cm.M(26.0f);
        setPivotX(rectF.centerX());
        setPivotY(rectF.centerY());
        invalidate();
    }

    public final void b(float f) {
        boolean z;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.t2 && profileActivity.r0.getRealCount() > 20) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            this.h = z;
            ValueAnimator valueAnimator = this.d;
            valueAnimator.cancel();
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float[] fArr = this.e;
            float V1 = cm.V1(animatedFraction, fArr);
            float f2 = 0.0f;
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration(((1.0f - V1) * 250.0f) / f);
            } else {
                valueAnimator.setDuration((250.0f * V1) / f);
            }
            fArr[0] = V1;
            if (z) {
                f2 = 1.0f;
            }
            fArr[1] = f2;
            valueAnimator.start();
        }
    }

    public final void c() {
        e69 e69Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.W0 != null && (e69Var = profileActivity.r0) != null && profileActivity.t2) {
            int realPosition = e69Var.getRealPosition();
            g3b g3bVar = profileActivity.W0;
            if (realPosition == 0) {
                g3bVar.u(33);
                profileActivity.W0.S(36);
                return;
            }
            g3bVar.S(33);
            profileActivity.W0.u(36);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float O = cm.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.r0.getCurrentItem())).toString(), rectF.centerX(), cm.O(18.5f) + rectF.top, this.b);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
