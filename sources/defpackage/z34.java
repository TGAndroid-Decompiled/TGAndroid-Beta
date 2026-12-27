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
public final class z34 extends View {
    public final krd H;
    public jhe I;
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
    public final go x;
    public final go y;

    public z34(Context context, krd krdVar) {
        super(context);
        float f;
        if (an.S1()) {
            f = 40.0f;
        } else {
            f = 32.0f;
        }
        this.a = an.M(f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        d93 d93Var = d93.h;
        this.x = new go(125L, this, d93Var);
        this.y = new go(125L, this, d93Var);
        this.J = -1;
        this.K = true;
        this.H = krdVar;
        this.c = getResources().getDrawable(2131232795);
        this.d = getResources().getDrawable(2131232796);
        a();
    }

    public final void a() {
        int i = ord.b5;
        krd krdVar = this.H;
        ord.B1(ord.u0(i, krdVar), this.c);
        ord.B1(ord.u0(i, krdVar), this.d);
        aw2.b.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.yf, krdVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        go goVar;
        float f;
        int M2;
        int Y1;
        z34 z34Var = this;
        int measuredWidth = z34Var.getMeasuredWidth();
        int measuredHeight = z34Var.getMeasuredHeight() - an.M(2.0f);
        Drawable drawable = z34Var.c;
        boolean z = false;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M3 = z34Var.h - an.M(9.0f);
        int measuredHeight2 = z34Var.getMeasuredHeight() - an.M(6.34f);
        int M4 = an.M(9.0f) + z34Var.h;
        int measuredHeight3 = z34Var.getMeasuredHeight();
        Drawable drawable2 = z34Var.d;
        drawable2.setBounds(M3, measuredHeight2, M4, measuredHeight3);
        drawable2.draw(canvas);
        if (z34Var.e != null) {
            boolean z2 = z34Var.f;
            krd krdVar = z34Var.H;
            int[] iArr = z34Var.n;
            go goVar2 = z34Var.x;
            Paint paint = z34Var.s;
            Drawable[] drawableArr = z34Var.b;
            RectF rectF = z34Var.w;
            float f2 = 1.0f;
            int i = z34Var.a;
            if (z2) {
                int i2 = 0;
                while (i2 < 2) {
                    if (i2 == 0) {
                        goVar = goVar2;
                    } else {
                        goVar = z34Var.y;
                    }
                    float f3 = goVar.f(z, iArr[i2]);
                    boolean z3 = z;
                    float max = Math.max(0.0f, Math.min(f2, -f3));
                    rectF.set((int) ((i * (f3 + f2)) + an.M((f * 4.0f) + (Math.max(0.0f, Math.min(f2, f)) * 3.0f) + 5.0f)), an.Y1(max, ((an.M(f2) + i) * i2) + an.M(3.0f), (z34Var.getMeasuredHeight() - i) / 2), M2 + i, Y1 + i);
                    rectF.inset(an.M(-2.0f), an.M(max * (-2.0f)));
                    paint.setColor(ord.q1(an.V1(f2, 0.5f, max), ord.u0(ord.c6, krdVar)));
                    canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
                    int i3 = z3;
                    while (i3 < 5) {
                        i3++;
                        int i4 = (i2 * 5) + i3;
                        int M5 = an.M((i3 << 2) + 8) + (i * i3);
                        int M6 = ((an.M(f2) + i) * i2) + an.M(3.0f);
                        drawableArr[i4].setBounds(M5, M6, M5 + i, M6 + i);
                        drawableArr[i4].draw(canvas);
                        f2 = f2;
                    }
                    i2++;
                    z34Var = this;
                    z = z3;
                }
                boolean z4 = z;
                drawableArr[z4 ? 1 : 0].setBounds(an.M(5.0f), (getMeasuredHeight() - i) / 2, an.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
                drawableArr[z4 ? 1 : 0].draw(canvas);
                canvas.drawRect(an.M(8.45f) + i, an.M(2.0f), de9.v(8.45f, i, 1), getMeasuredHeight() - an.M(6.0f), ord.h0);
                return;
            }
            float f4 = goVar2.f(false, iArr[0]);
            float f5 = i;
            int M7 = an.M(5.0f);
            float f6 = M7;
            int i5 = M7 + i;
            rectF.set((int) ((f5 * f4) + an.M((f4 * 4.0f) + 5.0f)), f6, M + i, i5);
            rectF.inset(an.M(-2.0f), an.M(-2.0f));
            paint.setColor(ord.u0(ord.c6, krdVar));
            canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
            for (int i6 = 0; i6 < 6; i6++) {
                Drawable drawable3 = drawableArr[i6];
                if (drawable3 != null) {
                    int M8 = an.M((i6 << 2) + 5) + (i * i6);
                    float min = ((1.0f - (Math.min(0.5f, Math.abs(i6 - f4)) * 2.0f)) * 0.1f) + 0.9f;
                    canvas.save();
                    float f7 = f5 / 2.0f;
                    canvas.scale(min, min, M8 + f7, f7 + f6);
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
                an.c4(this);
                jhe jheVar = this.I;
                if (jheVar != null) {
                    jheVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(jhe jheVar) {
        this.I = jheVar;
    }
}
