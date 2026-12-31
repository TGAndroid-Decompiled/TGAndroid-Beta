package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w39 extends vb9 {
    public final r49 c;

    public w39(r49 r49Var) {
        this.c = r49Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        r49 r49Var = this.c;
        a49 a49Var = (a49) r49Var.n.get(r49Var.f(i));
        if (a49Var.b != null && i == a49Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        String str;
        int i2;
        r49 r49Var = this.c;
        a49 a49Var = (a49) r49Var.n.get(r49Var.f(i));
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            z39 z39Var = (z39) view;
            String str2 = a49Var.b;
            if (r49Var.x || a49Var.a != 2) {
                i4 = 0;
            }
            TextView textView = z39Var.b;
            TextView textView2 = z39Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(z39Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = pm.M(15.0f);
            if (i4 != 0) {
                i5 = pm.M(6.0f) + pm.M(20.0f) + pm.M(12.0f) + ((int) Math.ceil(qp8.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = a49Var.c;
        int i7 = i - a49Var.d;
        if (a49Var.b == null) {
            i4 = 0;
        }
        ((x39) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View x39Var;
        r49 r49Var = this.c;
        if (i == 0) {
            x39Var = new z39(r49Var, viewGroup.getContext());
            x39Var.setLayoutParams(new dc9(-1, pm.M(44.0f)));
        } else {
            x39Var = new x39(viewGroup.getContext(), r49Var.a);
            x39Var.setLayoutParams(new dc9(-1, -2));
        }
        return new rc9(x39Var);
    }
}
