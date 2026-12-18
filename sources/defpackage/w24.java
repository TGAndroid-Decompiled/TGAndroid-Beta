package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
public final class w24 extends View {
    public final f6c H;
    public rvc I;
    public int J;
    public boolean K;
    public long L;
    public boolean M;
    public final int a;
    public final Drawable[] b;
    public final Drawable c;
    public final Drawable d;
    public String e;
    public boolean f;
    public int h;
    public final int[] n;
    public final int[] r;
    public final Paint s;
    public final RectF w;
    public final hn x;
    public final hn y;

    public w24(Context context, f6c f6cVar) {
        super(context);
        float f;
        if (cm.R1()) {
            f = 40.0f;
        } else {
            f = 32.0f;
        }
        this.a = cm.M(f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        i83 i83Var = i83.h;
        this.x = new hn(125L, this, i83Var);
        this.y = new hn(125L, this, i83Var);
        this.J = -1;
        this.K = true;
        this.H = f6cVar;
        this.c = getResources().getDrawable(2131232794);
        this.d = getResources().getDrawable(2131232795);
        a();
    }

    public final void a() {
        int i = j6c.b5;
        f6c f6cVar = this.H;
        j6c.A1(j6c.u0(i, f6cVar), this.c);
        j6c.A1(j6c.u0(i, f6cVar), this.d);
        fv2.b.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.yf, f6cVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        hn hnVar;
        float f;
        int M2;
        int X1;
        w24 w24Var = this;
        int measuredWidth = w24Var.getMeasuredWidth();
        int measuredHeight = w24Var.getMeasuredHeight() - cm.M(2.0f);
        Drawable drawable = w24Var.c;
        boolean z = false;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M3 = w24Var.h - cm.M(9.0f);
        int measuredHeight2 = w24Var.getMeasuredHeight() - cm.M(6.34f);
        int M4 = cm.M(9.0f) + w24Var.h;
        int measuredHeight3 = w24Var.getMeasuredHeight();
        Drawable drawable2 = w24Var.d;
        drawable2.setBounds(M3, measuredHeight2, M4, measuredHeight3);
        drawable2.draw(canvas);
        if (w24Var.e != null) {
            boolean z2 = w24Var.f;
            f6c f6cVar = w24Var.H;
            int[] iArr = w24Var.n;
            hn hnVar2 = w24Var.x;
            Paint paint = w24Var.s;
            Drawable[] drawableArr = w24Var.b;
            RectF rectF = w24Var.w;
            float f2 = 1.0f;
            int i = w24Var.a;
            if (z2) {
                int i2 = 0;
                while (i2 < 2) {
                    if (i2 == 0) {
                        hnVar = hnVar2;
                    } else {
                        hnVar = w24Var.y;
                    }
                    float e = hnVar.e(z, iArr[i2]);
                    boolean z3 = z;
                    float max = Math.max(0.0f, Math.min(f2, -e));
                    rectF.set((int) ((i * (e + f2)) + cm.M((f * 4.0f) + (Math.max(0.0f, Math.min(f2, f)) * 3.0f) + 5.0f)), cm.X1(max, ((cm.M(f2) + i) * i2) + cm.M(3.0f), (w24Var.getMeasuredHeight() - i) / 2), M2 + i, X1 + i);
                    rectF.inset(cm.M(-2.0f), cm.M(max * (-2.0f)));
                    paint.setColor(j6c.p1(cm.U1(f2, 0.5f, max), j6c.u0(j6c.c6, f6cVar)));
                    canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
                    int i3 = z3;
                    while (i3 < 5) {
                        i3++;
                        int i4 = (i2 * 5) + i3;
                        int M5 = cm.M((i3 << 2) + 8) + (i * i3);
                        int M6 = ((cm.M(f2) + i) * i2) + cm.M(3.0f);
                        drawableArr[i4].setBounds(M5, M6, M5 + i, M6 + i);
                        drawableArr[i4].draw(canvas);
                        f2 = f2;
                    }
                    i2++;
                    w24Var = this;
                    z = z3;
                }
                boolean z4 = z;
                drawableArr[z4 ? 1 : 0].setBounds(cm.M(5.0f), (getMeasuredHeight() - i) / 2, cm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
                drawableArr[z4 ? 1 : 0].draw(canvas);
                canvas.drawRect(cm.M(8.45f) + i, cm.M(2.0f), le9.w(8.45f, i, 1), getMeasuredHeight() - cm.M(6.0f), j6c.h0);
                return;
            }
            float e2 = hnVar2.e(false, iArr[0]);
            float f3 = i;
            int M7 = cm.M(5.0f);
            float f4 = M7;
            int i5 = M7 + i;
            rectF.set((int) ((f3 * e2) + cm.M((e2 * 4.0f) + 5.0f)), f4, M + i, i5);
            rectF.inset(cm.M(-2.0f), cm.M(-2.0f));
            paint.setColor(j6c.u0(j6c.c6, f6cVar));
            canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
            for (int i6 = 0; i6 < 6; i6++) {
                Drawable drawable3 = drawableArr[i6];
                if (drawable3 != null) {
                    int M8 = cm.M((i6 << 2) + 5) + (i * i6);
                    float min = ((1.0f - (Math.min(0.5f, Math.abs(i6 - e2)) * 2.0f)) * 0.1f) + 0.9f;
                    canvas.save();
                    float f5 = f3 / 2.0f;
                    canvas.scale(min, min, M8 + f5, f5 + f4);
                    drawable3.setBounds(M8, M7, M8 + i, i5);
                    drawable3.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        int i3;
        if (this.M) {
            this.M = false;
            return false;
        } else if (!this.f) {
            return super.onTouchEvent(motionEvent);
        } else {
            int i4 = 0;
            while (true) {
                Drawable[] drawableArr = this.b;
                if (i4 < drawableArr.length) {
                    if (drawableArr[i4].getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) || ((i3 = this.J) != -1 && ((i4 == 0 || ((i3 == 0 && i4 >= 1 && i4 <= 5) || (i3 == 1 && i4 >= 6 && i4 <= 10))) && ((int) motionEvent.getX()) >= drawableArr[i4].getBounds().left && ((int) motionEvent.getX()) <= drawableArr[i4].getBounds().right))) {
                        break;
                    }
                    i4++;
                } else {
                    i4 = -1;
                    break;
                }
            }
            if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2 && motionEvent.getAction() != 1) {
                return false;
            }
            int action = motionEvent.getAction();
            int[] iArr = this.n;
            if (action == 0) {
                this.J = -1;
                this.L = System.currentTimeMillis();
                if (iArr[0] == iArr[1]) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.K = z2;
            }
            int i5 = iArr[0];
            int[] iArr2 = this.r;
            iArr2[0] = i5;
            iArr2[1] = iArr[1];
            if (System.currentTimeMillis() - this.L > 300 && motionEvent.getAction() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (i4 == 0) {
                iArr[0] = -1;
                iArr[1] = -1;
            } else if (i4 >= 1 && i4 <= 5 && ((i2 = this.J) == -1 || i2 == 0)) {
                this.J = 0;
                int i6 = i4 - 1;
                iArr[0] = i6;
                if (iArr[1] == -1 || (this.K && z)) {
                    iArr[1] = i6;
                }
            } else if (i4 >= 6 && i4 <= 10 && ((i = this.J) == -1 || i == 1)) {
                this.J = 1;
                int i7 = i4 - 6;
                iArr[1] = i7;
                if (iArr[0] == -1 || (this.K && z)) {
                    iArr[0] = i7;
                }
            }
            if (iArr2[0] != iArr[0] || iArr2[1] != iArr[1]) {
                cm.Z3(this);
                rvc rvcVar = this.I;
                if (rvcVar != null) {
                    rvcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
                }
            }
            invalidate();
            if (motionEvent.getAction() == 1) {
                this.J = -1;
            }
            return true;
        }
    }

    public void setArrowX(int i) {
        this.h = i;
        invalidate();
    }

    public void setOnSelectionUpdateListener(rvc rvcVar) {
        this.I = rvcVar;
    }
}
