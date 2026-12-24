package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class y36 extends FrameLayout {
    public static final int e = 0;
    public t36 a;
    public x36 b;
    public w36 c;
    public boolean d;

    public final void a(boolean z) {
        lu1 lu1Var;
        if (this.d != z) {
            this.d = z;
            w36 w36Var = this.c;
            if (w36Var != null && (lu1Var = ((yx1) ((ew6) w36Var).a).e0) != null) {
                lu1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public abstract View getButtonsLayout();

    public abstract v36 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(t36 t36Var) {
        this.a = t36Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(w36 w36Var) {
        this.c = w36Var;
        if (w36Var != null) {
            boolean z = this.d;
            lu1 lu1Var = ((yx1) ((ew6) w36Var).a).e0;
            if (lu1Var != null) {
                lu1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(x36 x36Var) {
        this.b = x36Var;
    }
}
