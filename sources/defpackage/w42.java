package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public abstract class w42 extends FrameLayout {
    public static final q3b f0 = new q3b(new dz1((byte) 5), new dz1((byte) 6));
    public Runnable H;
    public Runnable I;
    public v42 J;
    public j7b K;
    public int L;
    public h35 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public boolean W;
    public Object a;
    public final float a0;
    public final hn4 b;
    public final boolean b0;
    public boolean c;
    public long c0;
    public boolean d;
    public float d0;
    public float e;
    public float e0;
    public float f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public j7b w;
    public boolean x;
    public ix0 y;

    public w42(Context context) {
        super(context);
        float f;
        this.e = a.getCurrentActionBarHeight();
        this.f = 0.0f;
        this.h = -1.0f;
        this.n = -2.1474836E9f;
        this.M = new dz1((byte) 7);
        this.Q = true;
        this.V = 0.0f;
        this.W = false;
        this.a0 = cm.M(60.0f);
        this.b0 = true;
        this.b = new hn4(context, new u42(this, ViewConfiguration.get(context).getScaledTouchSlop(), (byte) 0));
        Point point = cm.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.L = cm.M(f);
    }

    public final void a(boolean z, boolean z2) {
        this.S = z;
        this.T = z2;
    }

    public final boolean b(boolean z) {
        ix0 ix0Var = this.y;
        if (ix0Var != null && ix0Var.R) {
            if (z) {
                if (!this.S) {
                    return false;
                }
                return true;
            } else if (!this.T) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    public final void c() {
        setTranslationY(Math.max(this.e, this.f + this.r));
        cm.r(new fq1(this, (byte) 21));
        cm.f3(new fq1(this, (byte) 21));
        Runnable runnable = this.H;
        if (runnable != null) {
            runnable.run();
        }
        w41 w41Var = w41.x;
        if (w41Var != null) {
            w41Var.l();
        }
    }

    public final void d(float f) {
        e(f, false, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        RecordingCanvas recordingCanvas;
        if (canvas.isHardwareAccelerated()) {
            Object obj = this.a;
            if (obj != null) {
                RenderNode f = pn0.f(obj);
                f.setPosition(0, 0, getWidth(), getHeight());
                recordingCanvas = f.beginRecording();
            } else {
                recordingCanvas = canvas;
            }
            super.dispatchDraw(recordingCanvas);
            Object obj2 = this.a;
            if (obj2 != null) {
                RenderNode f2 = pn0.f(obj2);
                f2.endRecording();
                canvas.drawRenderNode(f2);
                return;
            }
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.c || motionEvent.getActionIndex() == 0) {
            if (motionEvent.getAction() == 0) {
                this.c0 = motionEvent.getEventTime();
                this.d0 = motionEvent.getX();
                this.e0 = motionEvent.getY();
                this.W = false;
                this.V = 0.0f;
                if (this.R) {
                    this.S = false;
                    this.T = false;
                }
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            int actionIndex = motionEvent.getActionIndex();
            if (Build.VERSION.SDK_INT >= 29) {
                obtain.setLocation(motionEvent.getRawX(actionIndex), motionEvent.getRawY(actionIndex));
            } else {
                obtain.setLocation(motionEvent.getX(actionIndex) + (motionEvent.getRawX() - motionEvent.getX()), motionEvent.getY(actionIndex) + (motionEvent.getRawY() - motionEvent.getY()));
            }
            boolean onTouchEvent = ((GestureDetector) this.b.b).onTouchEvent(obtain);
            obtain.recycle();
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                boolean z = this.c;
                this.d = false;
                this.c = false;
                if (!this.N || this.P) {
                    if (this.x) {
                        this.x = false;
                    } else if (this.Q && (!this.R || (this.r != (-this.f) + this.e && b(false)))) {
                        float f = this.r;
                        int i = this.L;
                        float f2 = -i;
                        int i2 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
                        boolean z2 = this.b0;
                        if (i2 <= 0) {
                            if (z2) {
                                d((-this.f) + this.e);
                            }
                        } else if (f > f2 && f <= i) {
                            if (z2) {
                                d(0.0f);
                            }
                        } else {
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float f3 = this.d0;
                            float f4 = this.e0;
                            Typeface typeface = cm.a;
                            float f5 = f3 - x;
                            float f6 = f4 - y;
                            float sqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            long eventTime = motionEvent.getEventTime() - this.c0;
                            if (this.J != null && (eventTime > 250 || sqrt > cm.M(200.0f))) {
                                this.J.d(!z);
                            } else if (z2) {
                                d((-this.f) + this.e);
                            }
                        }
                    }
                }
            }
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if ((!dispatchTouchEvent && !onTouchEvent && motionEvent.getAction() == 0) || dispatchTouchEvent || onTouchEvent) {
                return true;
            }
        }
        return false;
    }

    public final void e(float f, boolean z, Runnable runnable) {
        j7b j7bVar;
        if (this.N && !z) {
            f = (-getOffsetY()) + getTopActionBarOffsetY();
        }
        if (this.r != f && ((j7bVar = this.K) == null || ((float) j7bVar.m.i) != f)) {
            this.n = f;
            j7b j7bVar2 = this.w;
            if (j7bVar2 != null) {
                j7bVar2.d();
            }
            j7b j7bVar3 = this.K;
            if (j7bVar3 != null) {
                j7bVar3.d();
            }
            j7b j7bVar4 = new j7b(this, f0, f);
            j7bVar4.m = fr1.k(f, 1200.0f, 1.0f);
            j7bVar4.a(new y31(this, runnable, (byte) 2));
            this.K = j7bVar4;
            j7bVar4.h();
            return;
        }
        if (runnable != null) {
            runnable.run();
        }
        Runnable runnable2 = this.I;
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    public float getOffsetY() {
        return this.f;
    }

    public Object getRenderNode() {
        if (this.a == null && Build.VERSION.SDK_INT >= 31) {
            this.a = bx1.c();
        }
        return this.a;
    }

    public float getSwipeOffsetY() {
        return this.r;
    }

    public float getTopActionBarOffsetY() {
        return this.e;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        float f;
        super.onConfigurationChanged(configuration);
        Point point = cm.q;
        if (point.x > point.y) {
            f = 8.0f;
        } else {
            f = 64.0f;
        }
        this.L = cm.M(f);
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            this.d = true;
            this.c = false;
        }
    }

    public void setAllowFullSizeSwipe(boolean z) {
        this.P = z;
    }

    public void setAllowSwipes(boolean z) {
        if (this.Q != z) {
            this.Q = z;
        }
    }

    public void setDelegate(v42 v42Var) {
        this.J = v42Var;
    }

    public void setForceOffsetY(float f) {
        this.f = f;
        c();
    }

    public void setFullSize(boolean z) {
        if (this.N != z) {
            this.N = z;
            if (z) {
                if (this.O) {
                    d(getTopActionBarOffsetY() + (-getOffsetY()));
                    return;
                }
                return;
            }
            d(0.0f);
        }
    }

    public void setIsKeyboardVisible(h35 h35Var) {
        this.M = h35Var;
    }

    public void setOffsetY(final float f) {
        final boolean z;
        if (this.n != -2.1474836E9f) {
            this.h = f;
            return;
        }
        j7b j7bVar = this.w;
        if (j7bVar != null) {
            j7bVar.d();
        }
        final float f2 = this.f;
        final float f3 = f - f2;
        if (Math.abs((this.r + f2) - this.e) <= cm.M(1.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (!this.s) {
            j7b j7bVar2 = this.w;
            if (j7bVar2 != null) {
                j7bVar2.d();
            }
            j7b j7bVar3 = new j7b(new ns4(f2));
            j7bVar3.m = fr1.k(f, 1400.0f, 1.0f);
            j7bVar3.b(new ey3() {
                @Override
                public final void a(j7b j7bVar4, float f4, float f5) {
                    float f6;
                    w42 w42Var = w42.this;
                    w42Var.f = f4;
                    float f7 = f3;
                    int i = (f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1));
                    float f8 = f2;
                    if (i == 0) {
                        f6 = 1.0f;
                    } else {
                        f6 = (f4 - f8) / f7;
                    }
                    if (z) {
                        w42Var.r = dff.a(w42Var.r - (Math.max(0.0f, f7) * f6), (-w42Var.f) + w42Var.e, (w42Var.getHeight() - w42Var.f) + w42Var.e);
                    }
                    j7b j7bVar5 = w42Var.K;
                    if (j7bVar5 != null) {
                        k7b k7bVar = j7bVar5.m;
                        float f9 = w42Var.e;
                        if (((float) k7bVar.i) == (-f8) + f9) {
                            k7bVar.i = (-f) + f9;
                        }
                    }
                    w42Var.c();
                }
            });
            j7bVar3.a(new t42(this, f, (byte) 0));
            this.w = j7bVar3;
            j7bVar3.h();
            return;
        }
        this.f = f;
        if (z) {
            this.r = dff.a(this.r - Math.max(0.0f, f3), (-this.f) + this.e, (getHeight() - this.f) + this.e);
        }
        c();
    }

    public void setScrollEndListener(Runnable runnable) {
        this.I = runnable;
    }

    public void setScrollListener(Runnable runnable) {
        this.H = runnable;
    }

    public void setShouldWaitWebViewScroll(boolean z) {
        this.R = z;
    }

    public void setSwipeOffsetAnimationDisallowed(boolean z) {
        this.s = z;
    }

    public void setSwipeOffsetY(float f) {
        this.r = f;
        c();
    }

    public void setTopActionBarOffsetY(float f) {
        this.e = f;
        c();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    public void setWebView(ix0 ix0Var) {
        this.y = ix0Var;
    }
}
