package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z52 extends qb0 {
    public final a62 F;

    public z52(a62 a62Var, Context context) {
        super(context);
        this.F = a62Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.w;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.L0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.L0, 1073741824));
    }
}
