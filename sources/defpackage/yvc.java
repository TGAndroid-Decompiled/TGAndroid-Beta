package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class yvc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final vvc[] y = new vvc[3];
    public final vvc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public xvc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public yvc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        vvc[] vvcVarArr = y;
        if (vvcVarArr[i] == null) {
            vvcVarArr[i] = new vvc(context.getApplicationContext(), i);
        }
        vvc vvcVar = vvcVarArr[i];
        this.a = vvcVar;
        vvcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        wvc wvcVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                xvc xvcVar = this.e;
                if (z) {
                    wvcVar = new wvc(this.r, this.s, this.w, this.x);
                } else {
                    wvcVar = null;
                }
                xvcVar.e = wvcVar;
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
        xvc xvcVar = new xvc(this, new Surface(surfaceTexture), this.d);
        this.e = xvcVar;
        vvc vvcVar = this.a;
        vvcVar.e.add(xvcVar);
        vvcVar.f = (xvc[]) vvcVar.e.toArray(new xvc[0]);
        vvcVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        xvc xvcVar = this.e;
        this.e = null;
        if (xvcVar != null) {
            vvc vvcVar = this.a;
            vvcVar.getClass();
            xvcVar.c = false;
            vvcVar.e.remove(xvcVar);
            vvcVar.f = (xvc[]) vvcVar.e.toArray(new xvc[0]);
            vvcVar.b.post(new nnc(vvcVar, xvcVar, (byte) 23));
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
        xvc xvcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (xvcVar = this.e) != null && xvcVar.d) {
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
        xvc xvcVar = this.e;
        if (xvcVar != null) {
            xvcVar.e = null;
            this.a.c();
        }
    }
}
