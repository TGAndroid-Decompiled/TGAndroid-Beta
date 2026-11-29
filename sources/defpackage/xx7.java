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
public final class xx7 extends LinearLayout {
    public final t49[] a;
    public wx7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public xx7(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = v11.a;
        this.a = new t49[list.size() + 2];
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
            List list2 = v11.a;
            if (i < list2.size() + 2) {
                t49[] t49VarArr = this.a;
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
                int L = hm.L(f);
                int L2 = hm.L(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(L, L2, hm.L(f2), hm.L(8.0f));
                imageView.setLayoutParams(dve.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                t49VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final xx7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            xx7 xx7Var = this.b;
                            switch (b) {
                                case 0:
                                    xx7Var.b.a();
                                    return;
                                default:
                                    xx7Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    v11 v11Var = (v11) list2.get(i - 1);
                    if (z || !(v11Var instanceof p11)) {
                        this.a[i2].f(v11Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new af(this, i2, v11Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232048);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final xx7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            xx7 xx7Var = this.b;
                            switch (b) {
                                case 0:
                                    xx7Var.b.a();
                                    return;
                                default:
                                    xx7Var.b.z();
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
            t49[] t49VarArr = this.a;
            if (i < t49VarArr.length) {
                if (this.r == null || this.h != i) {
                    t49 t49Var = t49VarArr[i];
                    if (t49Var != null) {
                        Drawable drawable = t49Var.getDrawable();
                        if (drawable instanceof q49) {
                            q49 q49Var = (q49) drawable;
                            q49Var.H(0);
                            q49Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            hm.L3(t49VarArr[this.d + 1], 2131232048);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(r53.f);
                        this.r.addUpdateListener(new fx7(this, (byte) 1));
                        this.r.addListener(new zb5(this, (byte) 23));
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
                            post(new vd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new vd(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        t49 t49Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        t49[] t49VarArr = this.a;
        t49 t49Var2 = t49VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            t49Var = t49VarArr[i2];
        } else {
            t49Var = null;
        }
        float f4 = 0.0f;
        if (t49Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? te4.x(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float L = (hm.L(3.0f) * f5) + (Math.min((t49Var2.getWidth() - t49Var2.getPaddingLeft()) - t49Var2.getPaddingRight(), (t49Var2.getHeight() - t49Var2.getPaddingTop()) - t49Var2.getPaddingBottom()) / 2.0f) + hm.L(3.0f);
        float width = (t49Var2.getWidth() / 2.0f) + t49Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = hm.L(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (t49Var != null) {
            f3 = (t49Var.getWidth() / 2.0f) + t49Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = hm.L(4.0f);
        }
        canvas.drawCircle(hm.R1(f6, f3 + f4, f), (t49Var2.getHeight() / 2.0f) + t49Var2.getY(), L, this.c);
    }

    public void setDelegate(wx7 wx7Var) {
        this.b = wx7Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            hm.L3(this.a[this.d + 1], 2131232048);
        }
        invalidate();
    }
}
