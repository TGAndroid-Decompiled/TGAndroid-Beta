package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class y53 extends r63 {
    public final byte Q;
    public final FrameLayout R;

    public y53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override
    public final int getCurrentHeight() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return b63.a((b63) frameLayout);
            default:
                return g63.a((g63) frameLayout);
        }
    }

    @Override
    public final int getCurrentWidth() {
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                return b63.b((b63) frameLayout);
            default:
                return g63.b((g63) frameLayout);
        }
    }
}
