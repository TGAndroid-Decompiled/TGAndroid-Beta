package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
import org.telegram.messenger.Utilities;
public class vv4 extends TextureView implements TextureView.SurfaceTextureListener, tue {
    public volatile int H;
    public int I;
    public int J;
    public volatile boolean K;
    public volatile boolean L;
    public boolean M;
    public volatile uv4 N;
    public final int O;
    public final short P;
    public boolean Q;
    public final byte R;
    public int S;
    public final ArrayList T;
    public boolean U;
    public gya V;
    public final byte W;
    public boolean a;
    public volatile boolean a0;
    public lv4 b;
    public final int[] b0;
    public SurfaceTexture c;
    public final int[] c0;
    public final Object d;
    public volatile boolean d0;
    public lv4 e;
    public volatile Runnable e0;
    public EGLDisplay f;
    public final GestureDetector f0;
    public ValueAnimator g0;
    public EGLSurface h;
    public AnimatorSet h0;
    public final rv4 i0;
    public final nv4 j0;
    public final nv4 k0;
    public final nv4 l0;
    public EGLContext n;
    public EGL10 r;
    public EGLConfig s;
    public GL10 w;
    public long x;
    public volatile int y;

    public vv4(Context context, int i, int i2) {
        super(context);
        byte b;
        long j;
        this.d = new Object();
        this.K = true;
        int i3 = 0;
        this.L = false;
        this.M = false;
        this.Q = true;
        this.T = new ArrayList();
        this.b0 = new int[1];
        this.c0 = new int[1];
        this.h0 = new AnimatorSet();
        this.i0 = new rv4(this, (byte) 0);
        this.j0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final vv4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                vv4 vv4Var = this.b;
                switch (b2) {
                    case 0:
                        vv4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        vv4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        vv4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.k0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final vv4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                vv4 vv4Var = this.b;
                switch (b2) {
                    case 0:
                        vv4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        vv4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        vv4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.l0 = new ValueAnimator.AnimatorUpdateListener(this) {
            public final vv4 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                vv4 vv4Var = this.b;
                switch (b2) {
                    case 0:
                        vv4Var.b.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    case 1:
                        vv4Var.b.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                    default:
                        vv4Var.b.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        return;
                }
            }
        };
        this.W = i2;
        if (i2 != 1 && i2 != 4 && i2 != 3) {
            b = 5;
        } else {
            b = 1;
        }
        this.R = b;
        if (i2 == 4) {
            j = 0;
        } else {
            j = 2000;
        }
        this.P = (int) j;
        setOpaque(false);
        setRenderer(new lv4(context, i, i2));
        this.O = (int) pm.r;
        setSurfaceTextureListener(this);
        GestureDetector gestureDetector = new GestureDetector(context, new qv4(this, i2));
        this.f0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
        while (true) {
            byte b2 = this.R;
            ArrayList arrayList = this.T;
            if (i3 < b2) {
                i3 = zo6.h(i3, i3, 1, arrayList);
            } else {
                Collections.shuffle(arrayList);
                return;
            }
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.g0.cancel();
            this.g0 = null;
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
            this.h0 = null;
        }
    }

    public final void b() {
        if (this.n.equals(this.r.eglGetCurrentContext()) && this.h.equals(this.r.eglGetCurrentSurface(12377))) {
            return;
        }
        c();
        EGL10 egl10 = this.r;
        EGLDisplay eGLDisplay = this.f;
        EGLSurface eGLSurface = this.h;
        if (egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.n)) {
            c();
        } else {
            v8f.l(GLUtils.getEGLErrorString(this.r.eglGetError()), "eglMakeCurrent failed ");
        }
    }

    public final void c() {
        if (this.r.eglGetError() != 12288) {
            qe4.d("cannot swap buffers!");
        }
    }

    public final void d() {
        int glGetError = this.w.glGetError();
        if (glGetError != 0 && this.W == 4) {
            c85.p(Integer.toHexString(glGetError), "Diamond GL error: 0x");
        }
    }

    public final synchronized void e(float f) {
        int i;
        b();
        if (this.b != null) {
            int i2 = this.H;
            int i3 = this.y;
            if (this.a0) {
                this.r.eglQuerySurface(this.f, this.h, 12375, this.b0);
                this.r.eglQuerySurface(this.f, this.h, 12374, this.c0);
                int i4 = this.b0[0];
                if (i4 > 0 && (i = this.c0[0]) > 0 && (i4 != i2 || i != i3)) {
                    this.c.setDefaultBufferSize(i2, i3);
                    i2 = this.b0[0];
                    i3 = this.c0[0];
                }
            }
            if (i2 != this.I || i3 != this.J) {
                this.I = i2;
                this.J = i3;
                this.b.onSurfaceChanged(this.w, i2, i3);
            }
            lv4 lv4Var = this.b;
            lv4Var.G = f;
            lv4Var.onDrawFrame(this.w);
        }
        d();
        if (!this.r.eglSwapBuffers(this.f, this.h) && this.W == 4) {
            throw new IllegalStateException("Diamond buffer swap failed: " + this.r.eglGetError());
        }
    }

    public final synchronized void f(lv4 lv4Var) {
        if (lv4Var != null) {
            this.e = lv4Var;
            lv4Var.onSurfaceCreated(this.w, this.s);
            this.I = this.H;
            int i = this.y;
            this.J = i;
            lv4Var.onSurfaceChanged(this.w, this.I, i);
        }
    }

    public int getMaxFrameRate() {
        if (this.W == 4) {
            if (oia.o() == 2) {
                return 60;
            }
            return 30;
        }
        return this.O;
    }

    public int getMsaaSamples() {
        return 4;
    }

    public float getRenderScale() {
        return 1.0f;
    }

    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vv4.i():void");
    }

    public final void j(long j) {
        rv4 rv4Var = this.i0;
        pm.r(rv4Var);
        if (!this.M && this.Q) {
            pm.i3(rv4Var, j);
        }
    }

    public final void k(SurfaceTexture surfaceTexture, int i, int i2) {
        boolean z;
        float renderScale = getRenderScale();
        int i3 = (renderScale > 1.0f ? 1 : (renderScale == 1.0f ? 0 : -1));
        if (i3 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        if (i3 < 0 && i > 0 && i2 > 0) {
            i = Math.max(1, Math.round(i * renderScale));
            i2 = Math.max(1, Math.round(i2 * renderScale));
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        this.H = i;
        this.y = i2;
    }

    public final void l() {
        a();
        lv4 lv4Var = this.b;
        float f = lv4Var.d;
        float f2 = lv4Var.i;
        float f3 = lv4Var.e;
        float f4 = f + f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ov4(this, f, f3, f2, (byte) 0));
        this.g0.setDuration(600L);
        this.g0.setInterpolator(new OvershootInterpolator());
        this.g0.start();
        gya gyaVar = this.V;
        if (gyaVar != null) {
            gyaVar.b(Math.abs(f4));
        }
        j(this.P);
    }

    public final void m(long j) {
        lv4 lv4Var = this.b;
        if (lv4Var != null) {
            lv4Var.d = -180.0f;
            pm.i3(new rv4(this, (byte) 1), j);
        }
    }

    public void n() {
        int i;
        if (this.U && this.Q) {
            int i2 = this.S;
            ArrayList arrayList = this.T;
            int intValue = ((Integer) arrayList.get(i2)).intValue();
            int i3 = this.S + 1;
            this.S = i3;
            if (i3 >= arrayList.size()) {
                Collections.shuffle(arrayList);
                this.S = 0;
            }
            nv4 nv4Var = this.l0;
            nv4 nv4Var2 = this.k0;
            if (intValue == 0) {
                int abs = Math.abs(Utilities.b.nextInt() % 4);
                this.h0 = new AnimatorSet();
                byte b = this.W;
                if (b == 4) {
                    float f = this.b.d;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 360.0f + f);
                    ofFloat.addUpdateListener(nv4Var2);
                    ofFloat.setDuration(12000L);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    this.h0.playTogether(ofFloat);
                } else if (abs == 0 && b != 1 && b != 3) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b.i, 48.0f);
                    ofFloat2.addUpdateListener(nv4Var);
                    ofFloat2.setDuration(2300L);
                    ofFloat2.setInterpolator(t43.h);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(48.0f, 0.0f);
                    ofFloat3.addUpdateListener(nv4Var);
                    ofFloat3.setDuration(500L);
                    ofFloat3.setStartDelay(2300L);
                    ofFloat3.setInterpolator(pm.H);
                    this.h0.playTogether(ofFloat2, ofFloat3);
                } else {
                    if (b != 1 && b != 3) {
                        i = 485;
                    } else {
                        i = 360;
                    }
                    if (abs == 2) {
                        i = -i;
                    }
                    float f2 = i;
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(this.b.i, f2);
                    ofFloat4.addUpdateListener(nv4Var2);
                    ofFloat4.setDuration(3000L);
                    ofFloat4.setInterpolator(t43.h);
                    ValueAnimator ofFloat5 = ValueAnimator.ofFloat(f2, 0.0f);
                    ofFloat5.addUpdateListener(nv4Var2);
                    ofFloat5.setDuration(1000L);
                    ofFloat5.setStartDelay(3000L);
                    ofFloat5.setInterpolator(pm.H);
                    this.h0.playTogether(ofFloat4, ofFloat5);
                }
                this.h0.addListener(new sv4(this, (byte) 1));
                this.h0.start();
            } else if (intValue == 1) {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat6 = ValueAnimator.ofFloat(this.b.d, 360.0f);
                ofFloat6.addUpdateListener(nv4Var2);
                ofFloat6.setDuration(8000L);
                ofFloat6.setInterpolator(t43.f);
                this.h0.playTogether(ofFloat6);
                this.h0.addListener(new sv4(this, (byte) 0));
                this.h0.start();
            } else if (intValue == 2) {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat7 = ValueAnimator.ofFloat(this.b.d, 184.0f);
                ofFloat7.addUpdateListener(nv4Var2);
                ofFloat7.setDuration(600L);
                t43 t43Var = t43.g;
                ofFloat7.setInterpolator(t43Var);
                ValueAnimator ofFloat8 = ValueAnimator.ofFloat(this.b.i, 50.0f);
                ofFloat8.addUpdateListener(nv4Var);
                ofFloat8.setDuration(600L);
                ofFloat8.setInterpolator(t43Var);
                ValueAnimator ofFloat9 = ValueAnimator.ofFloat(180.0f, 0.0f);
                ofFloat9.addUpdateListener(nv4Var2);
                ofFloat9.setDuration(800L);
                ofFloat9.setStartDelay(10000L);
                OvershootInterpolator overshootInterpolator = pm.H;
                ofFloat9.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat10 = ValueAnimator.ofFloat(60.0f, 0.0f);
                ofFloat10.addUpdateListener(nv4Var);
                ofFloat10.setDuration(800L);
                ofFloat10.setStartDelay(10000L);
                ofFloat10.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat11 = ValueAnimator.ofFloat(0.0f, 2.0f, -3.0f, 2.0f, -1.0f, 2.0f, -3.0f, 2.0f, -1.0f, 0.0f);
                ofFloat11.addUpdateListener(this.j0);
                ofFloat11.setDuration(10000L);
                ofFloat11.setInterpolator(new LinearInterpolator());
                this.h0.playTogether(ofFloat7, ofFloat8, ofFloat9, ofFloat10, ofFloat11);
                this.h0.addListener(new sv4(this, (byte) 3));
                this.h0.start();
            } else {
                this.h0 = new AnimatorSet();
                ValueAnimator ofFloat12 = ValueAnimator.ofFloat(this.b.d, 180.0f);
                ofFloat12.addUpdateListener(nv4Var2);
                ofFloat12.setDuration(600L);
                t43 t43Var2 = t43.f;
                ofFloat12.setInterpolator(t43Var2);
                ValueAnimator ofFloat13 = ValueAnimator.ofFloat(180.0f, 360.0f);
                ofFloat13.addUpdateListener(nv4Var2);
                ofFloat13.setDuration(600L);
                ofFloat13.setStartDelay(2000L);
                ofFloat13.setInterpolator(t43Var2);
                this.h0.playTogether(ofFloat12, ofFloat13);
                this.h0.addListener(new sv4(this, (byte) 2));
                this.h0.start();
            }
        }
    }

    public final void o() {
        uv4 uv4Var = this.N;
        this.N = null;
        this.d0 = false;
        if (uv4Var != null) {
            uv4Var.b = true;
            uv4Var.interrupt();
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        this.L = true;
        j(this.P);
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        lv4 lv4Var = this.b;
        if (lv4Var != null) {
            lv4Var.d = 0.0f;
            lv4Var.i = 0.0f;
            lv4Var.e = 0.0f;
        }
        this.U = false;
    }

    @Override
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        o();
        this.d0 = false;
        this.N = new uv4(this, surfaceTexture);
        k(surfaceTexture, i, i2);
        this.x = 1000000000 / Math.max(1, Math.min(this.O, getMaxFrameRate()));
        this.N.start();
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.d0 = false;
        o();
        return true;
    }

    @Override
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        k(surfaceTexture, i, i2);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.a = false;
            l();
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return this.f0.onTouchEvent(motionEvent);
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        lv4 lv4Var = this.b;
        wo5 wo5Var = lv4Var.c;
        if (wo5Var != null && wo5Var.a == null) {
            wo5Var.Z = bitmap;
        }
        lv4Var.r = bitmap;
    }

    public void setDialogVisible(boolean z) {
        this.M = z;
        if (z) {
            pm.r(this.i0);
            l();
            return;
        }
        j(this.P);
    }

    public void setIdleAnimationEnabled(boolean z) {
        this.Q = z;
        if (z) {
            j(this.P);
            return;
        }
        pm.r(this.i0);
        a();
    }

    public void setPaused(boolean z) {
        boolean z2 = this.K;
        this.K = z;
        if (z2 && !z && this.N != null) {
            this.N.interrupt();
        }
    }

    public synchronized void setRenderer(lv4 lv4Var) {
        this.b = lv4Var;
        this.L = true;
    }

    public void setStarParticlesView(gya gyaVar) {
        this.V = gyaVar;
    }

    @Override
    public final void updateColors() {
        try {
            lv4 lv4Var = this.b;
            if (lv4Var != null) {
                lv4Var.b();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public void g() {
    }

    public void h() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
