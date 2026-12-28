package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class yoa extends ClippingImageView {
    public final roa V;

    public yoa(Context context, roa roaVar) {
        super(context);
        this.V = roaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
