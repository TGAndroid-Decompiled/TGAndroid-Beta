package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
public final class zg6 extends TextureView implements vz9, TextureView.SurfaceTextureListener {
    public final mk4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public zg6(Context context, mk4 mk4Var) {
        super(context);
        this.a = mk4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override
    public final void a(int i, int i2) {
        nm.h3(new mu(this, i, i2, (byte) 8));
    }

    @Override
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        boolean z;
        if (isAttachedToWindow() && getWindowVisibility() == 0 && isShown()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    @Override
    public Surface getSurface() {
        return this.b;
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int defaultSize = View.getDefaultSize(Integer.MAX_VALUE, i);
        int defaultSize2 = View.getDefaultSize(Integer.MAX_VALUE, i2);
        int i4 = this.d;
        if (i4 > 0 && (i3 = this.e) > 0 && defaultSize > 0 && defaultSize2 > 0) {
            float f = i4 / i3;
            setMeasuredDimension(Math.min(defaultSize, Math.round(defaultSize2 * f)), Math.min(defaultSize2, Math.round(defaultSize / f)));
            return;
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.b = new Surface(surfaceTexture);
        ty9.I(this, null);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        ty9.I(this, new xg6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        tg6 tg6Var = (tg6) this.a.a;
        if (!tg6Var.y) {
            tg6Var.onFirstFrameRendered();
        }
        zg6 zg6Var = tg6Var.e;
        if (zg6Var != null && zg6Var.isAvailable() && crh.e(512)) {
            int videoWidth = tg6Var.e.getVideoWidth();
            int videoHeight = tg6Var.e.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                if (tg6Var.e.getMeasuredWidth() < tg6Var.getMeasuredWidth() || tg6Var.e.getMeasuredHeight() < tg6Var.getMeasuredHeight()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - tg6Var.n >= 100) {
                        tg6Var.n = elapsedRealtime;
                        int i2 = 48;
                        if (videoWidth >= videoHeight) {
                            i = g59.e(videoHeight * 48, videoWidth, 1);
                        } else {
                            i2 = g59.e(videoWidth * 48, videoHeight, 1);
                            i = 48;
                        }
                        Bitmap bitmap = tg6Var.h;
                        if (bitmap == null || bitmap.getWidth() != i2 || tg6Var.h.getHeight() != i) {
                            tg6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            tg6Var.e.getBitmap(tg6Var.h);
                            Utilities.stackBlurBitmap(tg6Var.h, 3);
                            t91 t91Var = tg6Var.f;
                            t91Var.c = tg6Var.h;
                            t91Var.invalidate();
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        c();
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (isAttachedToWindow() && i == 0 && isShown()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
