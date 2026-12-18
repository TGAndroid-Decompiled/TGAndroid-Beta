package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class we9 extends gn9 {
    public final rf9 c;

    public we9(rf9 rf9Var) {
        this.c = rf9Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        rf9 rf9Var = this.c;
        af9 af9Var = (af9) rf9Var.n.get(rf9Var.f(i));
        if (af9Var.b != null && i == af9Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        String str;
        int i2;
        rf9 rf9Var = this.c;
        af9 af9Var = (af9) rf9Var.n.get(rf9Var.f(i));
        int i3 = co9Var.f;
        View view = co9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            ze9 ze9Var = (ze9) view;
            String str2 = af9Var.b;
            if (rf9Var.x || af9Var.a != 2) {
                i4 = 0;
            }
            TextView textView = ze9Var.b;
            TextView textView2 = ze9Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(ze9Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = cm.M(15.0f);
            if (i4 != 0) {
                i5 = cm.M(6.0f) + cm.M(20.0f) + cm.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = af9Var.c;
        int i7 = i - af9Var.d;
        if (af9Var.b == null) {
            i4 = 0;
        }
        ((xe9) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View xe9Var;
        rf9 rf9Var = this.c;
        if (i == 0) {
            xe9Var = new ze9(rf9Var, viewGroup.getContext());
            xe9Var.setLayoutParams(new on9(-1, cm.M(44.0f)));
        } else {
            xe9Var = new xe9(viewGroup.getContext(), rf9Var.a);
            xe9Var.setLayoutParams(new on9(-1, -2));
        }
        return new co9(xe9Var);
    }
}
