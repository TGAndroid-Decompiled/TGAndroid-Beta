package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class yxc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final vxc[] y = new vxc[3];
    public final vxc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public xxc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public yxc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        vxc[] vxcVarArr = y;
        if (vxcVarArr[i] == null) {
            vxcVarArr[i] = new vxc(context.getApplicationContext(), i);
        }
        vxc vxcVar = vxcVarArr[i];
        this.a = vxcVar;
        vxcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        wxc wxcVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                xxc xxcVar = this.e;
                if (z) {
                    wxcVar = new wxc(this.r, this.s, this.w, this.x);
                } else {
                    wxcVar = null;
                }
                xxcVar.e = wxcVar;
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
        xxc xxcVar = new xxc(this, new Surface(surfaceTexture), this.d);
        this.e = xxcVar;
        vxc vxcVar = this.a;
        vxcVar.e.add(xxcVar);
        vxcVar.f = (xxc[]) vxcVar.e.toArray(new xxc[0]);
        vxcVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        xxc xxcVar = this.e;
        this.e = null;
        if (xxcVar != null) {
            vxc vxcVar = this.a;
            vxcVar.getClass();
            xxcVar.c = false;
            vxcVar.e.remove(xxcVar);
            vxcVar.f = (xxc[]) vxcVar.e.toArray(new xxc[0]);
            vxcVar.b.post(new jmc(vxcVar, xxcVar, (byte) 24));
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
        xxc xxcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (xxcVar = this.e) != null && xxcVar.d) {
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
        xxc xxcVar = this.e;
        if (xxcVar != null) {
            xxcVar.e = null;
            this.a.c();
        }
    }
}
