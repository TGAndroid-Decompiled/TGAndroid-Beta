package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class wzc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final tzc[] y = new tzc[3];
    public final tzc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public vzc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public wzc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        tzc[] tzcVarArr = y;
        if (tzcVarArr[i] == null) {
            tzcVarArr[i] = new tzc(context.getApplicationContext(), i);
        }
        tzc tzcVar = tzcVarArr[i];
        this.a = tzcVar;
        tzcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        uzc uzcVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                vzc vzcVar = this.e;
                if (z) {
                    uzcVar = new uzc(this.r, this.s, this.w, this.x);
                } else {
                    uzcVar = null;
                }
                vzcVar.e = uzcVar;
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
        vzc vzcVar = new vzc(this, new Surface(surfaceTexture), this.d);
        this.e = vzcVar;
        tzc tzcVar = this.a;
        tzcVar.e.add(vzcVar);
        tzcVar.f = (vzc[]) tzcVar.e.toArray(new vzc[0]);
        tzcVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        vzc vzcVar = this.e;
        this.e = null;
        if (vzcVar != null) {
            tzc tzcVar = this.a;
            tzcVar.getClass();
            vzcVar.c = false;
            tzcVar.e.remove(vzcVar);
            tzcVar.f = (vzc[]) tzcVar.e.toArray(new vzc[0]);
            tzcVar.b.post(new pxc(tzcVar, vzcVar, (byte) 5));
            return true;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        vzc vzcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (vzcVar = this.e) != null && vzcVar.d) {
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
        vzc vzcVar = this.e;
        if (vzcVar != null) {
            vzcVar.e = null;
            this.a.c();
        }
    }
}
