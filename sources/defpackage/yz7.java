package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.List;
public final class yz7 extends LinearLayout {
    public final w69[] a;
    public xz7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public yz7(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = h11.a;
        this.a = new w69[list.size() + 2];
        Paint paint = new Paint(1);
        this.c = paint;
        this.f = 1;
        this.h = -1;
        this.n = 0.0f;
        setOrientation(0);
        setGravity(16);
        setWillNotDraw(false);
        setClipToPadding(false);
        paint.setColor(822083583);
        this.d = list.size() - (!z ? 1 : 0);
        int i = 0;
        int i2 = 0;
        while (true) {
            List list2 = h11.a;
            if (i < list2.size() + 2) {
                w69[] w69VarArr = this.a;
                if (i == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (i == list2.size() + 1) {
                    objArr2 = 1;
                } else {
                    objArr2 = null;
                }
                ImageView imageView = new ImageView(getContext());
                if (objArr != null) {
                    f = 0.0f;
                } else {
                    f = 8.0f;
                }
                int M = gl.M(f);
                int M2 = gl.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, gl.M(f2), gl.M(8.0f));
                imageView.setLayoutParams(vxe.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                w69VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final yz7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            yz7 yz7Var = this.b;
                            switch (b) {
                                case 0:
                                    yz7Var.b.a();
                                    return;
                                default:
                                    yz7Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    h11 h11Var = (h11) list2.get(i - 1);
                    if (z || !(h11Var instanceof b11)) {
                        this.a[i2].f(h11Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new zd(this, i2, h11Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232050);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final yz7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            yz7 yz7Var = this.b;
                            switch (b) {
                                case 0:
                                    yz7Var.b.a();
                                    return;
                                default:
                                    yz7Var.b.z();
                                    return;
                            }
                        }
                    });
                }
                addView(this.a[i2]);
                i2++;
                i++;
            } else {
                return;
            }
        }
    }

    public final void a(int i) {
        if (i >= 0) {
            w69[] w69VarArr = this.a;
            if (i < w69VarArr.length) {
                if (this.r == null || this.h != i) {
                    w69 w69Var = w69VarArr[i];
                    if (w69Var != null) {
                        Drawable drawable = w69Var.getDrawable();
                        if (drawable instanceof t69) {
                            t69 t69Var = (t69) drawable;
                            t69Var.H(0);
                            t69Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            gl.M3(w69VarArr[this.d + 1], 2131232050);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(q53.f);
                        this.r.addUpdateListener(new ws7(this, (byte) 2));
                        this.r.addListener(new fd5(this, (byte) 23));
                        this.r.start();
                    }
                }
            }
        }
    }

    public final void b(int i) {
        a(i);
        this.b.w().i(i - 1, true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            motionEvent.getY();
            for (int i = 1; i < getChildCount() - 1; i++) {
                View childAt = getChildAt(i);
                if (x >= childAt.getLeft() && x <= childAt.getRight()) {
                    if (this.r != null) {
                        if (this.h != i) {
                            a(i);
                            post(new uc(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new uc(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        w69 w69Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        w69[] w69VarArr = this.a;
        w69 w69Var2 = w69VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            w69Var = w69VarArr[i2];
        } else {
            w69Var = null;
        }
        float f4 = 0.0f;
        if (w69Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? nf4.y(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (gl.M(3.0f) * f5) + (Math.min((w69Var2.getWidth() - w69Var2.getPaddingLeft()) - w69Var2.getPaddingRight(), (w69Var2.getHeight() - w69Var2.getPaddingTop()) - w69Var2.getPaddingBottom()) / 2.0f) + gl.M(3.0f);
        float width = (w69Var2.getWidth() / 2.0f) + w69Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = gl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (w69Var != null) {
            f3 = (w69Var.getWidth() / 2.0f) + w69Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = gl.M(4.0f);
        }
        canvas.drawCircle(gl.S1(f6, f3 + f4, f), (w69Var2.getHeight() / 2.0f) + w69Var2.getY(), M, this.c);
    }

    public void setDelegate(xz7 xz7Var) {
        this.b = xz7Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            gl.M3(this.a[this.d + 1], 2131232050);
        }
        invalidate();
    }
}
