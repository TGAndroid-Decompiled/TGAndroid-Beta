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
public final class x04 extends View {
    public final ule H;
    public nbf I;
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
    public final sn x;
    public final sn y;

    public x04(Context context, ule uleVar) {
        super(context);
        float f;
        if (nm.S1()) {
            f = 40.0f;
        } else {
            f = 32.0f;
        }
        this.a = nm.M(f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        i63 i63Var = i63.h;
        this.x = new sn(125L, this, i63Var);
        this.y = new sn(125L, this, i63Var);
        this.J = -1;
        this.K = true;
        this.H = uleVar;
        this.c = getResources().getDrawable(2131232795);
        this.d = getResources().getDrawable(2131232796);
        a();
    }

    public final void a() {
        int i = yle.b5;
        ule uleVar = this.H;
        yle.B1(yle.u0(i, uleVar), this.c);
        yle.B1(yle.u0(i, uleVar), this.d);
        mt2.b.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.yf, uleVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        sn snVar;
        float f;
        int M2;
        int Y1;
        x04 x04Var = this;
        int measuredWidth = x04Var.getMeasuredWidth();
        int measuredHeight = x04Var.getMeasuredHeight() - nm.M(2.0f);
        Drawable drawable = x04Var.c;
        boolean z = false;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M3 = x04Var.h - nm.M(9.0f);
        int measuredHeight2 = x04Var.getMeasuredHeight() - nm.M(6.34f);
        int M4 = nm.M(9.0f) + x04Var.h;
        int measuredHeight3 = x04Var.getMeasuredHeight();
        Drawable drawable2 = x04Var.d;
        drawable2.setBounds(M3, measuredHeight2, M4, measuredHeight3);
        drawable2.draw(canvas);
        if (x04Var.e != null) {
            boolean z2 = x04Var.f;
            ule uleVar = x04Var.H;
            int[] iArr = x04Var.n;
            sn snVar2 = x04Var.x;
            Paint paint = x04Var.s;
            Drawable[] drawableArr = x04Var.b;
            RectF rectF = x04Var.w;
            float f2 = 1.0f;
            int i = x04Var.a;
            if (z2) {
                int i2 = 0;
                while (i2 < 2) {
                    if (i2 == 0) {
                        snVar = snVar2;
                    } else {
                        snVar = x04Var.y;
                    }
                    float f3 = snVar.f(z, iArr[i2]);
                    boolean z3 = z;
                    float max = Math.max(0.0f, Math.min(f2, -f3));
                    rectF.set((int) ((i * (f3 + f2)) + nm.M((f * 4.0f) + (Math.max(0.0f, Math.min(f2, f)) * 3.0f) + 5.0f)), nm.Y1(max, ((nm.M(f2) + i) * i2) + nm.M(3.0f), (x04Var.getMeasuredHeight() - i) / 2), M2 + i, Y1 + i);
                    rectF.inset(nm.M(-2.0f), nm.M(max * (-2.0f)));
                    paint.setColor(yle.q1(nm.V1(f2, 0.5f, max), yle.u0(yle.c6, uleVar)));
                    canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
                    int i3 = z3;
                    while (i3 < 5) {
                        i3++;
                        int i4 = (i2 * 5) + i3;
                        int M5 = nm.M((i3 << 2) + 8) + (i * i3);
                        int M6 = ((nm.M(f2) + i) * i2) + nm.M(3.0f);
                        drawableArr[i4].setBounds(M5, M6, M5 + i, M6 + i);
                        drawableArr[i4].draw(canvas);
                        f2 = f2;
                    }
                    i2++;
                    x04Var = this;
                    z = z3;
                }
                boolean z4 = z;
                drawableArr[z4 ? 1 : 0].setBounds(nm.M(5.0f), (getMeasuredHeight() - i) / 2, nm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
                drawableArr[z4 ? 1 : 0].draw(canvas);
                canvas.drawRect(nm.M(8.45f) + i, nm.M(2.0f), y69.v(8.45f, i, 1), getMeasuredHeight() - nm.M(6.0f), yle.h0);
                return;
            }
            float f4 = snVar2.f(false, iArr[0]);
            float f5 = i;
            int M7 = nm.M(5.0f);
            float f6 = M7;
            int i5 = M7 + i;
            rectF.set((int) ((f5 * f4) + nm.M((f4 * 4.0f) + 5.0f)), f6, M + i, i5);
            rectF.inset(nm.M(-2.0f), nm.M(-2.0f));
            paint.setColor(yle.u0(yle.c6, uleVar));
            canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
            for (int i6 = 0; i6 < 6; i6++) {
                Drawable drawable3 = drawableArr[i6];
                if (drawable3 != null) {
                    int M8 = nm.M((i6 << 2) + 5) + (i * i6);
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
                nm.c4(this);
                nbf nbfVar = this.I;
                if (nbfVar != null) {
                    nbfVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(nbf nbfVar) {
        this.I = nbfVar;
    }
}
