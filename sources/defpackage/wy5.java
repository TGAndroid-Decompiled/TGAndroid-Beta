package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class wy5 extends gf9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final p3a e;
    public int f;
    public Runnable h;
    public final az5 n;

    public wy5(az5 az5Var) {
        this.n = az5Var;
        p3a p3aVar = new p3a(false);
        this.e = p3aVar;
        p3aVar.a = new c35(this, (byte) 16);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        p3a p3aVar = this.e;
        int size2 = p3aVar.d.size();
        int size3 = p3aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.f - 1) {
            return 4;
        }
        if (i - 1 != this.e.d.size() + this.c.size()) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.ig9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wy5.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    lxb.h(nwb.e7, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232750);
                    frameLayout.a = drawable;
                    lxb.x(frameLayout, drawable, nwb.Oi, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    lu2.s(textView, 1, 14.0f);
                    lxb.X(textView, nwb.Pi, null);
                    int i3 = 3;
                    if (kh6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (kh6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, k1f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new ni5(context, 1, 0, false);
        }
        return new ig9(view);
    }
}
