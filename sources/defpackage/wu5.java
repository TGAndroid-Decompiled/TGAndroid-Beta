package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
public abstract class wu5 extends FrameLayout {
    public static final int e = 0;
    public ru5 a;
    public vu5 b;
    public uu5 c;
    public boolean d;

    public abstract View getButtonsLayout();

    public abstract tu5 getCameraContainer();

    public abstract RectF getCameraRect();

    public abstract View getMuteImageView();

    public abstract Paint getPaint();

    public abstract TextureView getTextureView();

    public final void setAnimationCallback(ru5 ru5Var) {
        this.a = ru5Var;
    }

    public abstract void setInternalPadding(int i);

    public abstract void setIsMessageTransition(boolean z);

    public final void setRecordingUiFrameCallback(uu5 uu5Var) {
        this.c = uu5Var;
        if (uu5Var != null) {
            boolean z = this.d;
            ns1 ns1Var = ((bw1) ((hf9) uu5Var).b).a0;
            if (ns1Var != null) {
                ns1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    public final void setTrimCallback(vu5 vu5Var) {
        this.b = vu5Var;
    }
}
