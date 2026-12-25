package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.OvershootInterpolator;
import java.util.Random;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tlgen.TLMethod_agent_setEffort;
public final class wc extends View {
    public static final int[] r0 = {-9648385, -13660938, -8758017};
    public static final int[] s0 = {-6650113, -11127568, -9815041};
    public static final k93 t0 = new k93(0.23d, 1.0d, 0.32d, 1.0d);
    public static final k93 u0 = new k93(0.4d, 0.0d, 0.2d, 1.0d);
    public static final k93 v0 = new k93(0.42d, 0.0d, 0.58d, 1.0d);
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public int L;
    public final int M;
    public final float[] N;
    public final float[] O;
    public final float[] P;
    public final float[] Q;
    public final float[] R;
    public final long S;
    public long T;
    public float U;
    public float V;
    public float W;
    public final z6c a;
    public float a0;
    public final byte b;
    public float b0;
    public final int c;
    public float c0;
    public sc d;
    public final Paint d0;
    public float e;
    public final Paint e0;
    public float f;
    public final Paint f0;
    public final RectF g0;
    public float h;
    private final Path h0;
    private final Path i0;
    public final PathMeasure j0;
    public final float[] k0;
    public vc l0;
    public LinearGradient m0;
    public float n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public boolean r;
    public ValueAnimator s;
    public ValueAnimator w;
    public ValueAnimator x;
    public ValueAnimator y;

    public wc(Context context, z6c z6cVar) {
        super(context);
        this.c = cn.M(14.0f);
        this.N = new float[64];
        this.O = new float[64];
        this.P = new float[64];
        this.Q = new float[64];
        this.R = new float[64];
        this.S = System.nanoTime();
        this.a0 = -1.0f;
        this.d0 = new Paint(1);
        this.e0 = new Paint(1);
        Paint paint = new Paint(1);
        this.f0 = paint;
        this.g0 = new RectF();
        this.h0 = new Path();
        this.i0 = new Path();
        this.j0 = new PathMeasure();
        this.k0 = new float[2];
        this.b = (byte) 4;
        this.a = z6cVar;
        this.M = ViewConfiguration.get(context).getScaledTouchSlop();
        paint.setDither(true);
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(BlendMode.PLUS);
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        }
        Random random = new Random(27L);
        for (int i = 0; i < 64; i++) {
            this.N[i] = random.nextFloat();
            this.O[i] = (random.nextFloat() * 2.0f) - 1.0f;
            this.P[i] = random.nextFloat() + 0.5f;
            this.Q[i] = k09.f(random, 0.8f, 0.6f);
            this.R[i] = random.nextFloat() * 3.1415927f * 2.0f;
            random.nextFloat();
        }
    }

    public static int b(int i, int i2, float f, int i3) {
        float i4 = Utilities.i(f, 1.0f, 0.0f);
        if (i4 < 0.5f) {
            return g(i4 * 2.0f, i, i2);
        }
        return g((i4 - 0.5f) * 2.0f, i2, i3);
    }

    public static int g(float f, int i, int i2) {
        return mr2.f(Utilities.i(f, 1.0f, 0.0f), i, i2);
    }

    private void setPos(float f) {
        boolean z;
        float f2;
        this.e = f;
        if (f > this.b - 1.5f) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.r) {
            this.r = z;
            ValueAnimator valueAnimator = this.y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = this.n;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new rc(this, (byte) 3));
            this.y.setDuration(420L);
            this.y.setInterpolator(u0);
            this.y.start();
        }
        invalidate();
    }

    public final void a(int i) {
        float f;
        float f2;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e, i);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new rc(this, (byte) 1));
        this.s.setDuration(Math.max(180L, Math.abs(f2 - f) * 220.0f));
        this.s.setInterpolator(t0);
        this.s.start();
    }

    public final void c(boolean z) {
        int i;
        int i2;
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (z) {
                if (i3 >= 30) {
                    i2 = 16;
                } else {
                    i2 = 0;
                }
                performHapticFeedback(i2, 1);
                return;
            }
            if (i3 >= 27) {
                i = 9;
            } else {
                i = 3;
            }
            performHapticFeedback(i, 1);
        } catch (Exception unused) {
        }
    }

    public final void d(boolean z) {
        float f;
        long j;
        TimeInterpolator overshootInterpolator;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new rc(this, (byte) 0));
        ValueAnimator valueAnimator2 = this.w;
        if (z) {
            j = 220;
        } else {
            j = 300;
        }
        valueAnimator2.setDuration(j);
        ValueAnimator valueAnimator3 = this.w;
        if (z) {
            overshootInterpolator = t0;
        } else {
            overshootInterpolator = new OvershootInterpolator(1.3f);
        }
        valueAnimator3.setInterpolator(overshootInterpolator);
        this.w.start();
    }

    public final float e(float f) {
        float M = cn.M(40.0f);
        float M2 = cn.M(3.0f);
        return (((((getWidth() - (this.c << 1)) - (M2 * 2.0f)) - M) * f) / (this.b - 1)) + (M / 2.0f) + M2;
    }

    public final void f(ValueAnimator valueAnimator) {
        setPos(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public int getStop() {
        return Math.round(this.e);
    }

    public final void h(int i) {
        boolean z;
        float f = this.e;
        int i2 = this.b - 1;
        if (i == i2 && f < i2 - 0.001f) {
            z = true;
        } else {
            z = false;
        }
        a(i);
        if (!z && i != i2) {
            c(false);
        } else {
            c(true);
            this.V = 0.0f;
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new rc(this, (byte) 2));
            this.x.addListener(new g0(this, (byte) 7));
            this.x.setDuration(460L);
            this.x.start();
        }
        sc scVar = this.d;
        if (scVar != null) {
            bd bdVar = (bd) ((l0) scVar).b;
            bdVar.b(i, true);
            fd fdVar = bdVar.w;
            String str = qc.i[i];
            qc qcVar = fdVar.y;
            if (!TextUtils.equals(qcVar.b(), str)) {
                TL_agent.settings settingsVar = qcVar.d;
                if (settingsVar != null) {
                    settingsVar.effort = str;
                    qcVar.i();
                }
                TLMethod_agent_setEffort tLMethod_agent_setEffort = new TLMethod_agent_setEffort();
                tLMethod_agent_setEffort.effort = str;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_setEffort, new oc((byte) 0), new pc(qcVar, (byte) 4));
            }
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r75) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(28.0f) + (this.c << 1), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int i = this.c;
        boolean z = false;
        if (actionMasked != 0) {
            byte b = this.b;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                } else {
                    float x = (motionEvent.getX() - i) - this.J;
                    if (!this.I && Math.abs(x) > this.M) {
                        this.I = true;
                        this.H = true;
                    }
                    if (this.I) {
                        float f = b - 1;
                        float i2 = Utilities.i(((x / Math.max(1.0f, e(f) - e(0.0f))) * f) + this.K, f, 0.0f);
                        setPos(i2);
                        int round = Math.round(i2);
                        if (round != this.L && Math.abs(i2 - round) < 0.12f) {
                            this.L = round;
                            c(false);
                            return true;
                        }
                    }
                }
            }
            d(false);
            boolean z2 = this.I;
            this.H = false;
            this.I = false;
            if (z2) {
                h(Math.round(this.e));
                return true;
            } else if (motionEvent.getActionMasked() == 1) {
                float f2 = this.J;
                float M = cn.M(40.0f);
                float M2 = cn.M(3.0f);
                float max = ((f2 - M2) - (M / 2.0f)) / Math.max(1.0f, ((getWidth() - (i << 1)) - (M2 * 2.0f)) - M);
                float f3 = b - 1;
                h(Math.round(Utilities.i(max * f3, f3, 0.0f)));
                return true;
            }
        } else {
            d(true);
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float x2 = motionEvent.getX() - i;
            this.J = x2;
            float f4 = this.e;
            this.K = f4;
            if (Math.abs(x2 - e(f4)) < cn.M(40.0f)) {
                z = true;
            }
            this.I = z;
            this.H = z;
            this.L = Math.round(this.K);
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return true;
    }

    public void setListener(sc scVar) {
        this.d = scVar;
    }
}
