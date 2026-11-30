package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class yqa extends FrameLayout {
    public final uqa a;
    public final View b;

    public yqa(Context context, trb trbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, rwe.o(-1, -1));
        vsb.h(xrb.h5, trbVar, view);
        uqa uqaVar = new uqa(context, trbVar);
        this.a = uqaVar;
        addView(uqaVar, rwe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        vsb.Z(this, getContext(), 2131231237, xrb.b7);
    }

    public void setCallBack(tqa tqaVar) {
        this.a.setCallback(tqaVar);
    }
}
