package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y59 extends ie9 {
    public final s69 c;

    public y59(s69 s69Var) {
        this.c = s69Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        s69 s69Var = this.c;
        c69 c69Var = (c69) s69Var.n.get(s69Var.f(i));
        if (c69Var.b != null && i == c69Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String str;
        int i2;
        s69 s69Var = this.c;
        c69 c69Var = (c69) s69Var.n.get(s69Var.f(i));
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            b69 b69Var = (b69) view;
            String str2 = c69Var.b;
            if (s69Var.x || c69Var.a != 2) {
                i4 = 0;
            }
            TextView textView = b69Var.b;
            TextView textView2 = b69Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(b69Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = ul.M(15.0f);
            if (i4 != 0) {
                i5 = ul.M(6.0f) + ul.M(20.0f) + ul.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = c69Var.c;
        int i7 = i - c69Var.d;
        if (c69Var.b == null) {
            i4 = 0;
        }
        ((z59) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View z59Var;
        s69 s69Var = this.c;
        if (i == 0) {
            z59Var = new b69(s69Var, viewGroup.getContext());
            z59Var.setLayoutParams(new qe9(-1, ul.M(44.0f)));
        } else {
            z59Var = new z59(viewGroup.getContext(), s69Var.a);
            z59Var.setLayoutParams(new qe9(-1, -2));
        }
        return new ef9(z59Var);
    }
}
