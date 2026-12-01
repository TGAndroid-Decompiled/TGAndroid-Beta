package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class ywc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final vwc[] y = new vwc[3];
    public final vwc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public xwc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public ywc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        vwc[] vwcVarArr = y;
        if (vwcVarArr[i] == null) {
            vwcVarArr[i] = new vwc(context.getApplicationContext(), i);
        }
        vwc vwcVar = vwcVarArr[i];
        this.a = vwcVar;
        vwcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        wwc wwcVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                xwc xwcVar = this.e;
                if (z) {
                    wwcVar = new wwc(this.r, this.s, this.w, this.x);
                } else {
                    wwcVar = null;
                }
                xwcVar.e = wwcVar;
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
        xwc xwcVar = new xwc(this, new Surface(surfaceTexture), this.d);
        this.e = xwcVar;
        vwc vwcVar = this.a;
        vwcVar.e.add(xwcVar);
        vwcVar.f = (xwc[]) vwcVar.e.toArray(new xwc[0]);
        vwcVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        xwc xwcVar = this.e;
        this.e = null;
        if (xwcVar != null) {
            vwc vwcVar = this.a;
            vwcVar.getClass();
            xwcVar.c = false;
            vwcVar.e.remove(xwcVar);
            vwcVar.f = (xwc[]) vwcVar.e.toArray(new xwc[0]);
            vwcVar.b.post(new ooc(vwcVar, xwcVar, (byte) 23));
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
        xwc xwcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (xwcVar = this.e) != null && xwcVar.d) {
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
        xwc xwcVar = this.e;
        if (xwcVar != null) {
            xwcVar.e = null;
            this.a.c();
        }
    }
}
