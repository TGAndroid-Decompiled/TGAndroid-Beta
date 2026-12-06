package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
public final class wg implements DialogInterface.OnShowListener {
    public final byte a;
    public final View b;

    public wg(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                bj bjVar = (bj) view;
                bjVar.requestFocus();
                ul.G3(bjVar);
                return;
            case 1:
                uz uzVar = (uz) view;
                uzVar.requestFocus();
                ul.G3(uzVar);
                return;
            case 2:
                o51 o51Var = (o51) view;
                o51Var.requestFocus();
                ul.G3(o51Var);
                return;
            case 3:
                s52 s52Var = (s52) view;
                s52Var.requestFocus();
                ul.G3(s52Var);
                return;
            case 4:
                DatePicker datePicker = (DatePicker) view;
                int childCount = datePicker.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = datePicker.getChildAt(i);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = -1;
                    childAt.setLayoutParams(layoutParams);
                }
                return;
            default:
                s52 s52Var2 = (s52) view;
                s52Var2.requestFocus();
                ul.G3(s52Var2);
                return;
        }
    }
}
