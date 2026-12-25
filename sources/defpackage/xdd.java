package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
public abstract class xdd extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final udd[] y = new udd[3];
    public final udd a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public wdd e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public xdd(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        udd[] uddVarArr = y;
        if (uddVarArr[i] == null) {
            uddVarArr[i] = new udd(context.getApplicationContext(), i);
        }
        udd uddVar = uddVarArr[i];
        this.a = uddVar;
        uddVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override
    public final void doFrame(long j) {
        boolean z;
        vdd vddVar;
        if (this.f && !this.h) {
            this.c.run();
            if (this.e != null) {
                if (isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b)) {
                    z = true;
                } else {
                    z = false;
                }
                wdd wddVar = this.e;
                if (z) {
                    vddVar = new vdd(this.r, this.s, this.w, this.x);
                } else {
                    vddVar = null;
                }
                wddVar.e = vddVar;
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
        wdd wddVar = new wdd(this, new Surface(surfaceTexture), this.d);
        this.e = wddVar;
        udd uddVar = this.a;
        uddVar.e.add(wddVar);
        uddVar.f = (wdd[]) uddVar.e.toArray(new wdd[0]);
        uddVar.c();
        setPaused(this.h);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        wdd wddVar = this.e;
        this.e = null;
        if (wddVar != null) {
            udd uddVar = this.a;
            uddVar.getClass();
            wddVar.c = false;
            uddVar.e.remove(wddVar);
            uddVar.f = (wdd[]) uddVar.e.toArray(new wdd[0]);
            uddVar.b.post(new l9d(uddVar, wddVar, (byte) 16));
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
        wdd wddVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (!this.n && (wddVar = this.e) != null && wddVar.d) {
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
        wdd wddVar = this.e;
        if (wddVar != null) {
            wddVar.e = null;
            this.a.c();
        }
    }
}
