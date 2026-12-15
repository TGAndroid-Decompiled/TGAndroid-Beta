package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class zka extends LinearLayout implements xxb {
    public final ayb a;
    public final gd6 b;
    public final gd6 c;
    public final o61 d;
    public final o61 e;

    public zka(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        setOrientation(1);
        int i = eyb.A6;
        gd6 a = mbf.a(context, 15.0f, i, true, aybVar);
        this.b = a;
        a.setGravity(17);
        addView(a, j3f.t(-1, -2, 55, 32, 20, 32, 0));
        gd6 a2 = mbf.a(context, 13.0f, i, false, aybVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, j3f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        o61 i2 = l4c.i(24, aybVar, context, true);
        this.d = i2;
        o61 i3 = l4c.i(24, aybVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, j3f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, j3f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, j3f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
    }

    @Override
    public final void updateColors() {
        int i = eyb.A6;
        ayb aybVar = this.a;
        this.b.setTextColor(eyb.u0(i, aybVar));
        this.c.setTextColor(eyb.u0(i, aybVar));
    }
}
