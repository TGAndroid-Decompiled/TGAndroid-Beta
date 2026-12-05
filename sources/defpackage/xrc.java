package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.KeyEvent;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
public final class xrc extends iuc {
    private final Path s;
    public final RectF w;
    public hp x;
    public final esc y;

    public xrc(Activity activity, boolean z, esc escVar) {
        super(activity);
        this.y = escVar;
        this.c = new co((int[]) null);
        this.a = activity;
        setSystemUiVisibility(1792);
        pl.g2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        esc escVar = this.y;
        if (escVar.E0 && getAlpha() != 0.0f) {
            float scaleX = escVar.d0.getScaleX() * escVar.d0.getWidth();
            float scaleY = escVar.d0.getScaleY() * escVar.d0.getHeight();
            float x = escVar.d0.getX() + ((escVar.d0.getWidth() - scaleX) / 2.0f);
            float y = escVar.d0.getY() + ((escVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = pl.M(4.0f);
            this.s.addRoundRect(rectF, M, M, Path.Direction.CW);
            this.s.close();
            canvas.clipPath(this.s);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        VoIPServiceState sharedState;
        esc escVar = this.y;
        if (!escVar.G0 && !escVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                escVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && escVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
                sharedState.stopRinging();
                return true;
            } else {
                return super.dispatchKeyEvent(keyEvent);
            }
        }
        return false;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.y.l1) {
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 33 && this.x == null) {
            this.x = t4.j(this, new prc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        hp hpVar;
        if (Build.VERSION.SDK_INT >= 33 && (hpVar = this.x) != null) {
            t4.l(this, hpVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
