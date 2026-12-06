package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class xia extends LinearLayout implements kvb {
    public final nvb a;
    public final db6 b;
    public final db6 c;
    public final g61 d;
    public final g61 e;

    public xia(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setOrientation(1);
        int i = svb.G6;
        db6 a = s8f.a(context, 15.0f, i, true, nvbVar);
        this.b = a;
        a.setGravity(17);
        addView(a, n0f.t(-1, -2, 55, 32, 20, 32, 0));
        db6 a2 = s8f.a(context, 13.0f, i, false, nvbVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, n0f.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        g61 i2 = pvb.i(24, nvbVar, context, true);
        this.d = i2;
        g61 i3 = pvb.i(24, nvbVar, context, true);
        this.e = i3;
        linearLayout.addView(i2, n0f.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(i3, n0f.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, n0f.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.b.setTextColor(svb.w0(i, nvbVar));
        this.c.setTextColor(svb.w0(i, nvbVar));
    }
}
