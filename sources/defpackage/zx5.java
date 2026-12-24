package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class zx5 extends FrameLayout {
    public static final int e = 0;
    public ux5 a;
    public yx5 b;
    public xx5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract wx5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(ux5 ux5Var) {
        this.a = ux5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(xx5 xx5Var) {
        this.c = xx5Var;
        if (xx5Var != null) {
            boolean z = this.d;
            ps1 ps1Var = ((zv1) ((cq6) xx5Var).b).b0;
            if (ps1Var != null) {
                ps1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(yx5 yx5Var) {
        this.b = yx5Var;
    }
}
