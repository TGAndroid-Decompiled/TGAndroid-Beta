package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class y46 extends an9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final ica e;
    public int f;
    public Runnable h;
    public final c56 n;

    public y46(c56 c56Var) {
        this.n = c56Var;
        ica icaVar = new ica(false);
        this.e = icaVar;
        icaVar.a = new qa5(this, (byte) 15);
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        ica icaVar = this.e;
        int size2 = icaVar.d.size();
        int size3 = icaVar.e.size();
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
    public final void t(defpackage.co9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y46.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    m7c.h(j6c.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232754);
                    frameLayout.a = drawable;
                    m7c.x(frameLayout, drawable, j6c.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    xv2.t(textView, 1, 14.0f);
                    m7c.X(textView, j6c.Ji, null);
                    int i3 = 3;
                    if (on6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (on6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, zdf.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new fo5(context, 1, 0, false);
        }
        return new co9(view);
    }
}
