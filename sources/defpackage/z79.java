package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z79 extends ig9 {
    public final t89 c;

    public z79(t89 t89Var) {
        this.c = t89Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        t89 t89Var = this.c;
        d89 d89Var = (d89) t89Var.n.get(t89Var.f(i));
        if (d89Var.b != null && i == d89Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String str;
        int i2;
        t89 t89Var = this.c;
        d89 d89Var = (d89) t89Var.n.get(t89Var.f(i));
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            c89 c89Var = (c89) view;
            String str2 = d89Var.b;
            if (t89Var.x || d89Var.a != 2) {
                i4 = 0;
            }
            TextView textView = c89Var.b;
            TextView textView2 = c89Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(c89Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = bm.M(15.0f);
            if (i4 != 0) {
                i5 = bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = d89Var.c;
        int i7 = i - d89Var.d;
        if (d89Var.b == null) {
            i4 = 0;
        }
        ((a89) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View a89Var;
        t89 t89Var = this.c;
        if (i == 0) {
            a89Var = new c89(t89Var, viewGroup.getContext());
            a89Var.setLayoutParams(new qg9(-1, bm.M(44.0f)));
        } else {
            a89Var = new a89(viewGroup.getContext(), t89Var.a);
            a89Var.setLayoutParams(new qg9(-1, -2));
        }
        return new eh9(a89Var);
    }
}
