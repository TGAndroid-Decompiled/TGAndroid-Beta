package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class vz5 extends fg9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final s4a e;
    public int f;
    public Runnable h;
    public final zz5 n;

    public vz5(zz5 zz5Var) {
        this.n = zz5Var;
        s4a s4aVar = new s4a(false);
        this.e = s4aVar;
        s4aVar.a = new c65(this, (byte) 15);
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        s4a s4aVar = this.e;
        int size2 = s4aVar.d.size();
        int size3 = s4aVar.e.size();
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
    public final void t(defpackage.hh9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz5.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    izb.h(gyb.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232750);
                    frameLayout.a = drawable;
                    izb.x(frameLayout, drawable, gyb.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    zu2.r(textView, 1, 14.0f);
                    izb.X(textView, gyb.Ji, null);
                    int i3 = 3;
                    if (ki6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (ki6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, l3f.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new mj5(context, 1, 0, false);
        }
        return new hh9(view);
    }
}
