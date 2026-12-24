package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x99 extends gi9 {
    public final qa9 c;

    public x99(qa9 qa9Var) {
        this.c = qa9Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        qa9 qa9Var = this.c;
        ba9 ba9Var = (ba9) qa9Var.n.get(qa9Var.f(i));
        if (ba9Var.b != null && i == ba9Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        String str;
        int i2;
        qa9 qa9Var = this.c;
        ba9 ba9Var = (ba9) qa9Var.n.get(qa9Var.f(i));
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            aa9 aa9Var = (aa9) view;
            String str2 = ba9Var.b;
            if (qa9Var.x || ba9Var.a != 2) {
                i4 = 0;
            }
            TextView textView = aa9Var.b;
            TextView textView2 = aa9Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(aa9Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = bm.M(15.0f);
            if (i4 != 0) {
                i5 = bm.M(6.0f) + bm.M(20.0f) + bm.M(12.0f) + ((int) Math.ceil(vu8.e(textView, textView.getPaint())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = ba9Var.c;
        int i7 = i - ba9Var.d;
        if (ba9Var.b == null) {
            i4 = 0;
        }
        ((y99) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View y99Var;
        qa9 qa9Var = this.c;
        if (i == 0) {
            y99Var = new aa9(qa9Var, viewGroup.getContext());
            y99Var.setLayoutParams(new oi9(-1, bm.M(44.0f)));
        } else {
            y99Var = new y99(viewGroup.getContext(), qa9Var.a);
            y99Var.setLayoutParams(new oi9(-1, -2));
        }
        return new cj9(y99Var);
    }
}
