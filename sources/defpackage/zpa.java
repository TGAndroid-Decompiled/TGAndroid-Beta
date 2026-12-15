package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class zpa extends ClippingImageView {
    public final qpa S;

    public zpa(Context context, qpa qpaVar) {
        super(context);
        this.S = qpaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
