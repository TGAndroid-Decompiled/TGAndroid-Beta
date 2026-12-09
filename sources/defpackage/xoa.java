package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;
public final class xoa extends ClippingImageView {
    public final ooa S;

    public xoa(Context context, ooa ooaVar) {
        super(context);
        this.S = ooaVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
