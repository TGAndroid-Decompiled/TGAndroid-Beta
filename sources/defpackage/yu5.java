package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class yu5 extends FrameLayout {
    public static final int e = 0;
    public tu5 a;
    public xu5 b;
    public wu5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract vu5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(tu5 tu5Var) {
        this.a = tu5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(wu5 wu5Var) {
        this.c = wu5Var;
        if (wu5Var != null) {
            boolean z = this.d;
            os1 os1Var = ((cw1) ((if9) wu5Var).b).a0;
            if (os1Var != null) {
                os1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(xu5 xu5Var) {
        this.b = xu5Var;
    }
}
