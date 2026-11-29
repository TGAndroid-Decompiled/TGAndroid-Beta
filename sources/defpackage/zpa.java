package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class zpa extends FrameLayout {
    public final upa a;
    public final View b;

    public zpa(Context context, wqb wqbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, dve.o(-1, -1));
        asb.h(brb.h5, wqbVar, view);
        upa upaVar = new upa(context, wqbVar);
        this.a = upaVar;
        addView(upaVar, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        asb.Z(this, getContext(), 2131231235, brb.b7);
    }

    public void setCallBack(tpa tpaVar) {
        this.a.setCallback(tpaVar);
    }
}
