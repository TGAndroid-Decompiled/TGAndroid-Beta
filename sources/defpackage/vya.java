package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class vya extends FrameLayout {
    public final rya a;
    public final View b;

    public vya(Context context, k0c k0cVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, o6f.o(-1, -1));
        r1c.h(p0c.b5, k0cVar, view);
        rya ryaVar = new rya(context, k0cVar);
        this.a = ryaVar;
        addView(ryaVar, o6f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        r1c.Z(this, getContext(), 2131231239, p0c.V6);
    }

    public void setCallBack(qya qyaVar) {
        this.a.setCallback(qyaVar);
    }
}
