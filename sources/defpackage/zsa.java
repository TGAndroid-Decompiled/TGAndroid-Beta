package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class zsa extends LinearLayout implements c6c {
    public final f6c a;
    public final mi6 b;
    public final mi6 c;
    public final f71 d;
    public final f71 e;

    public zsa(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        setOrientation(1);
        int i = j6c.A6;
        mi6 a = ymf.a(context, 15.0f, i, true, f6cVar);
        this.b = a;
        a.setGravity(17);
        addView(a, zdf.t(-1, -2, 55, 32, 20, 32, 0));
        mi6 a2 = ymf.a(context, 13.0f, i, false, f6cVar);
        this.c = a2;
        a2.setGravity(17);
        addView(a2, zdf.s(-1, -2, 55, 32.0f, 9.33f, 32.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        f71 f = cyb.f(24, f6cVar, context, true);
        this.d = f;
        f71 f2 = cyb.f(24, f6cVar, context, true);
        this.e = f2;
        linearLayout.addView(f, zdf.q(0, 42, 1.0f, 112, 0, 0, 12, 0));
        linearLayout.addView(f2, zdf.q(0, 42, 1.0f, 112, 0, 0, 0, 0));
        addView(linearLayout, zdf.t(-1, -2, 55, 24, 18, 24, 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.b.setTextColor(j6c.u0(i, f6cVar));
        this.c.setTextColor(j6c.u0(i, f6cVar));
    }
}
