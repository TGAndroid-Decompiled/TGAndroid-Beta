package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class xuc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final uuc[] y = new uuc[3];
    public final uuc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public wuc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public xuc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        uuc[] uucVarArr = y;
        if (uucVarArr[i] == null) {
            uucVarArr[i] = new uuc(context.getApplicationContext(), i);
        }
        uuc uucVar = uucVarArr[i];
        this.a = uucVar;
        uucVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        vuc vucVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                wuc wucVar = this.e;
                if (z) {
                    vucVar = new vuc(this.r, this.s, this.w, this.x);
                } else {
                    vucVar = null;
                }
                wucVar.e = vucVar;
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
        wuc wucVar = new wuc(this, new Surface(surfaceTexture), this.d);
        this.e = wucVar;
        uuc uucVar = this.a;
        uucVar.e.add(wucVar);
        uucVar.f = (wuc[]) uucVar.e.toArray(new wuc[0]);
        uucVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        wuc wucVar = this.e;
        this.e = null;
        if (wucVar != null) {
            uuc uucVar = this.a;
            uucVar.getClass();
            wucVar.c = false;
            uucVar.e.remove(wucVar);
            uucVar.f = (wuc[]) uucVar.e.toArray(new wuc[0]);
            uucVar.b.post(new xmc(uucVar, wucVar, (byte) 20));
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
        wuc wucVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (wucVar = this.e) != null && wucVar.d) {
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
        wuc wucVar = this.e;
        if (wucVar != null) {
            wucVar.e = null;
            this.a.c();
        }
    }
}
