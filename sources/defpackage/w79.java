package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w79 extends fg9 {
    public final q89 c;

    public w79(q89 q89Var) {
        this.c = q89Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        q89 q89Var = this.c;
        a89 a89Var = (a89) q89Var.n.get(q89Var.f(i));
        if (a89Var.b != null && i == a89Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String str;
        int i2;
        q89 q89Var = this.c;
        a89 a89Var = (a89) q89Var.n.get(q89Var.f(i));
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            z79 z79Var = (z79) view;
            String str2 = a89Var.b;
            if (q89Var.x || a89Var.a != 2) {
                i4 = 0;
            }
            TextView textView = z79Var.b;
            TextView textView2 = z79Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(z79Var.c.y);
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
        ArrayList arrayList = a89Var.c;
        int i7 = i - a89Var.d;
        if (a89Var.b == null) {
            i4 = 0;
        }
        ((x79) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View x79Var;
        q89 q89Var = this.c;
        if (i == 0) {
            x79Var = new z79(q89Var, viewGroup.getContext());
            x79Var.setLayoutParams(new ng9(-1, bm.M(44.0f)));
        } else {
            x79Var = new x79(viewGroup.getContext(), q89Var.a);
            x79Var.setLayoutParams(new ng9(-1, -2));
        }
        return new bh9(x79Var);
    }
}
