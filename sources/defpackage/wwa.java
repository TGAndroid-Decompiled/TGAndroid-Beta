package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class wwa extends FrameLayout {
    public final swa a;
    public final View b;

    public wwa(Context context, cyb cybVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, l3f.o(-1, -1));
        izb.h(gyb.b5, cybVar, view);
        swa swaVar = new swa(context, cybVar);
        this.a = swaVar;
        addView(swaVar, l3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        izb.Z(this, getContext(), 2131231237, gyb.V6);
    }

    public void setCallBack(rwa rwaVar) {
        this.a.setCallback(rwaVar);
    }
}
