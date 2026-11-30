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
public final class xmc extends jpc {
    private final Path s;
    public final RectF w;
    public uo x;
    public final enc y;

    public xmc(Activity activity, boolean z, enc encVar) {
        super(activity);
        this.y = encVar;
        this.c = new on(null);
        this.a = activity;
        setSystemUiVisibility(1792);
        gl.f2(activity);
        OrientationHelper.cameraRotationDisabled = true;
        if (!z) {
            this.e = true;
        }
        this.s = new Path();
        this.w = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        enc encVar = this.y;
        if (encVar.E0 && getAlpha() != 0.0f) {
            float scaleX = encVar.d0.getScaleX() * encVar.d0.getWidth();
            float scaleY = encVar.d0.getScaleY() * encVar.d0.getHeight();
            float x = encVar.d0.getX() + ((encVar.d0.getWidth() - scaleX) / 2.0f);
            float y = encVar.d0.getY() + ((encVar.d0.getHeight() - scaleY) / 2.0f);
            canvas.save();
            this.s.rewind();
            RectF rectF = this.w;
            rectF.set(x, y, scaleX + x, scaleY + y);
            float M = gl.M(4.0f);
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
        enc encVar = this.y;
        if (!encVar.G0 && !encVar.E0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 4 && keyEvent.getAction() == 1) {
                encVar.g();
                return true;
            } else if ((keyCode == 25 || keyCode == 24) && encVar.p0 == 15 && (sharedState = VoIPService.getSharedState()) != null) {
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
            this.x = t4.j(this, new pmc(this.y, (byte) 14));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        uo uoVar;
        if (Build.VERSION.SDK_INT >= 33 && (uoVar = this.x) != null) {
            t4.l(this, uoVar);
            this.x = null;
        }
        super.onDetachedFromWindow();
    }
}
