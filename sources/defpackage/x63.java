package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
public final class x63 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        m5c m5cVar = (m5c) view;
        m5cVar.c(htcVar.m, htcVar.o, !htcVar.j);
        e9b e9bVar = m5cVar.a;
        if (htcVar.m instanceof SpannableStringBuilder) {
            e9bVar.setTextSize(1, 13.0f);
            e9bVar.setTranslationY(cn.M(2.0f));
            e9bVar.setTypeface(cn.r1("fonts/rmono.ttf"));
        }
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        m5c m5cVar = new m5c(h8cVar, context, true);
        n9c.h(l8c.X5, h8cVar, m5cVar);
        Drawable mutate = context.getDrawable(2131232118).mutate();
        n9c.x(m5cVar, mutate, l8c.F6, h8cVar, PorterDuff.Mode.MULTIPLY);
        m5cVar.setImage(mutate);
        m5cVar.setImageClickListener(new ve1(this, context, m5cVar));
        return m5cVar;
    }
}
