package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
public final class x0b extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(int i, w0b w0bVar) {
        v6f M = v6f.M(x0b.class);
        M.v = 1;
        M.A = i;
        M.H = w0bVar;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        String str;
        y0b y0bVar = (y0b) view;
        w0b w0bVar = (w0b) v6fVar.H;
        int i = v6fVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        y0bVar.s = z2;
        cg0 cg0Var = y0bVar.d;
        TextView textView = y0bVar.e;
        n45 n45Var = y0bVar.c;
        y0bVar.w = w0bVar;
        if (i == 0) {
            n45Var.d(null);
            n45Var.e(null);
            lsc lscVar = w0bVar.c;
            textView.setText(lscVar.name);
            y0bVar.b(80, v6fVar.H, lscVar.document, true);
            cg0Var.setColorFilter(null);
            n45Var.A = yle.xi;
            str = v4b.y1(lscVar.rarity, numArr);
        } else if (i == 1) {
            jsc jscVar = w0bVar.a;
            psc pscVar = w0bVar.b;
            n45Var.d(jscVar);
            n45Var.e(pscVar);
            n45Var.A = yle.X5;
            textView.setText(jscVar.name);
            y0bVar.b(48, v6fVar.H, pscVar.document, false);
            cg0Var.setColorFilter(new PorterDuffColorFilter(so2.p(jscVar.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = v4b.y1(jscVar.rarity, numArr);
        } else if (i == 2) {
            jsc jscVar2 = w0bVar.a;
            psc pscVar2 = w0bVar.b;
            n45Var.d(jscVar2);
            n45Var.e(pscVar2);
            n45Var.A = yle.X5;
            textView.setText(pscVar2.name);
            y0bVar.b(64, v6fVar.H, pscVar2.document, false);
            cg0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = v4b.y1(pscVar2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            ane.X(textView, yle.d5, y0bVar.a);
        } else {
            ane.q(textView);
            textView.setTextColor(-1);
        }
        y0bVar.f.setText(str);
        y0bVar.h = numArr[0];
        y0bVar.a();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new y0b(context, uleVar);
    }
}
