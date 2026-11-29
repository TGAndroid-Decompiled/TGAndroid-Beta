package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class w62 extends qc0 {
    public final x62 F;

    public w62(x62 x62Var, Context context) {
        super(context);
        this.F = x62Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.w;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.L0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.L0, 1073741824));
    }
}
