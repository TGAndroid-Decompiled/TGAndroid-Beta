package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zra extends FrameLayout {
    public final vra a;
    public final View b;

    public zra(Context context, vsb vsbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, rxe.o(-1, -1));
        xtb.h(zsb.h5, vsbVar, view);
        vra vraVar = new vra(context, vsbVar);
        this.a = vraVar;
        addView(vraVar, rxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        xtb.Z(this, getContext(), 2131231237, zsb.b7);
    }

    public void setCallBack(ura uraVar) {
        this.a.setCallback(uraVar);
    }
}
