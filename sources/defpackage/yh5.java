package defpackage;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
public final class yh5 implements ep9 {
    public final oo9 a;
    public final xh5 b;
    public final float c;
    public float h;
    public float i;
    public int l;
    public int m;
    public byte e = 0;
    public int f = -1;
    public int g = -1;
    public final long[] j = new long[6];
    public final float[] k = new float[6];
    public final float d = an.M(48.0f);

    public yh5(oo9 oo9Var, xh5 xh5Var) {
        this.a = oo9Var;
        this.b = xh5Var;
        this.c = ViewConfiguration.get(oo9Var.getContext()).getScaledTouchSlop();
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        ViewParent parent;
        xh5 xh5Var = this.b;
        wh5 wh5Var = xh5Var.b;
        byte b = this.e;
        if ((b == 1 || b == 2) && (parent = this.a.getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        if (pointerId == this.f || pointerId == this.g) {
                            e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                byte b2 = this.e;
                if (b2 == 1 || b2 == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f);
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.g);
                    if (findPointerIndex >= 0 && findPointerIndex2 >= 0) {
                        float hypot = (float) Math.hypot(motionEvent.getX(findPointerIndex) - motionEvent.getX(findPointerIndex2), motionEvent.getY(findPointerIndex) - motionEvent.getY(findPointerIndex2));
                        float x = (motionEvent.getX(findPointerIndex2) + motionEvent.getX(findPointerIndex)) / 2.0f;
                        float y = (motionEvent.getY(findPointerIndex2) + motionEvent.getY(findPointerIndex)) / 2.0f;
                        byte b3 = this.e;
                        float f = this.d;
                        if (b3 == 1) {
                            if (Math.abs(hypot - this.h) > Math.max(this.c, this.h * 0.04f)) {
                                if (xh5Var.e == 0 && wh5Var.w(y) && xh5Var.b(x, y)) {
                                    this.e = (byte) 2;
                                    this.i = Math.max(hypot, f);
                                    this.l = 0;
                                    this.m = 0;
                                    d(0.0f);
                                    return;
                                }
                                this.e = (byte) 3;
                                return;
                            }
                            return;
                        }
                        float max = Math.max(hypot, f) / this.i;
                        d((float) Math.log(max));
                        if (xh5Var.e == 1) {
                            zh5 zh5Var = xh5Var.c;
                            zh5Var.r = x;
                            zh5Var.s = y;
                            xh5Var.o(true, xh5Var.i * max);
                            return;
                        }
                        return;
                    }
                    e();
                    return;
                }
                return;
            }
        }
        e();
        if (xh5Var.e == 0) {
            wh5Var.q();
        }
    }

    @Override
    public final boolean b(androidx.recyclerview.widget.RecyclerView r7, android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public final void d(float f) {
        this.j[this.m] = System.nanoTime();
        int i = this.m;
        this.k[i] = f;
        this.m = (i + 1) % 6;
        this.l = Math.min(6, this.l + 1);
    }

    public final void e() {
        zh5 zh5Var;
        byte b = this.e;
        if (b == 1) {
            this.e = (byte) 3;
        } else if (b == 2) {
            this.e = (byte) 3;
            this.g = -1;
            this.f = -1;
            float f = 0.0f;
            if (this.l >= 2) {
                int i = (this.m + 5) % 6;
                long[] jArr = this.j;
                long j = jArr[i];
                int i2 = i;
                int i3 = 1;
                while (i3 < this.l) {
                    int i4 = ((i - i3) + 6) % 6;
                    if (j - jArr[i4] > 100000000) {
                        break;
                    }
                    i3++;
                    i2 = i4;
                }
                long j2 = j - jArr[i2];
                if (j2 >= 8000000 && System.nanoTime() - j <= 100000000) {
                    float[] fArr = this.k;
                    f = (fArr[i] - fArr[i2]) / (((float) j2) / 1.0E9f);
                }
            }
            xh5 xh5Var = this.b;
            if (xh5Var.e != 1) {
                return;
            }
            float max = Math.max(-0.4f, Math.min(0.4f, f * 0.12f));
            xh5Var.l(xh5Var.c.j((float) (Math.exp(max) * zh5Var.B)));
        }
    }

    @Override
    public final void c(boolean z) {
    }
}
