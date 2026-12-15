package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class y1d extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final v1d[] y = new v1d[3];
    public final v1d a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public x1d e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public y1d(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        v1d[] v1dVarArr = y;
        if (v1dVarArr[i] == null) {
            v1dVarArr[i] = new v1d(context.getApplicationContext(), i);
        }
        v1d v1dVar = v1dVarArr[i];
        this.a = v1dVar;
        v1dVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        w1d w1dVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                x1d x1dVar = this.e;
                if (z) {
                    w1dVar = new w1d(this.r, this.s, this.w, this.x);
                } else {
                    w1dVar = null;
                }
                x1dVar.e = w1dVar;
                this.a.c();
            }
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        setPaused(this.h);
    }

    @Override
    public final void onDetachedFromWindow() {
        this.n = false;
        this.f = false;
        Choreographer.getInstance().removeFrameCallback(this);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.n = false;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        x1d x1dVar = new x1d(this, new Surface(surfaceTexture), this.d);
        this.e = x1dVar;
        v1d v1dVar = this.a;
        v1dVar.e.add(x1dVar);
        v1dVar.f = (x1d[]) v1dVar.e.toArray(new x1d[0]);
        v1dVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        x1d x1dVar = this.e;
        this.e = null;
        if (x1dVar != null) {
            v1d v1dVar = this.a;
            v1dVar.getClass();
            x1dVar.c = false;
            v1dVar.e.remove(x1dVar);
            v1dVar.f = (x1d[]) v1dVar.e.toArray(new x1d[0]);
            v1dVar.b.post(new qxc(v1dVar, x1dVar, (byte) 15));
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        x1d x1dVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (x1dVar = this.e) != null && x1dVar.d) {
            this.n = true;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setPaused(boolean z) {
        this.h = z;
        Choreographer.getInstance().removeFrameCallback(this);
        if (this.f && !z) {
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        x1d x1dVar = this.e;
        if (x1dVar != null) {
            x1dVar.e = null;
            this.a.c();
        }
    }
}
