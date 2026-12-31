package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
public final class yw2 extends LinearLayout {
    public final wf0 a;
    public final kpa b;
    public final wue c;
    public szc d;

    public yw2(Context context, wue wueVar) {
        super(context);
        this.c = wueVar;
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setTextColor(-1);
        setOrientation(0);
        addView(wf0Var, g2i.t(24, 24, 17, 17, 0, 17, 0));
        addView(kpaVar, g2i.t(-2, -2, 17, 0, 0, 12, 0));
    }
}
