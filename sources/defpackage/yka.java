package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class yka extends LinearLayout implements vxb {
    public final yxb a;
    public final fd6 b;
    public final fd6 c;
    public final o61 d;
    public final o61 e;

    public yka(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        setOrientation(1);
        int i = cyb.A6;
        fd6 a = kbf.a(context, 15.0f, i, true, yxbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, h3f.t(-1, -2, 55, 32, 20, 32, 0));
        fd6 a2 = kbf.a(context, 13.0f, i, false, yxbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, h3f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o61 i2 = j4c.i(24, yxbVar, context, true);
        this.d = i2;
        o61 i3 = j4c.i(24, yxbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, h3f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, h3f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, h3f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.b.setTextColor(cyb.u0(i, yxbVar));
        this.c.setTextColor(cyb.u0(i, yxbVar));
    }
}
