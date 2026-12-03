package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class wsa extends FrameLayout {
    public final ssa a;
    public final View b;

    public wsa(Context context, stb stbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, sye.o(-1, -1));
        uub.h(wtb.h5, stbVar, view);
        ssa ssaVar = new ssa(context, stbVar);
        this.a = ssaVar;
        addView(ssaVar, sye.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        uub.Z(this, getContext(), 2131231237, wtb.b7);
    }

    public void setCallBack(rsa rsaVar) {
        this.a.setCallback(rsaVar);
    }
}
