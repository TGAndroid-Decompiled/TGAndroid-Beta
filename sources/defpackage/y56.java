package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class y56 extends no9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final oda e;
    public int f;
    public Runnable h;
    public final c66 n;

    public y56(c66 c66Var) {
        this.n = c66Var;
        oda odaVar = new oda(false);
        this.e = odaVar;
        odaVar.a = new t55(this, (byte) 19);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int size = this.c.size();
        oda odaVar = this.e;
        int size2 = odaVar.d.size();
        int size3 = odaVar.e.size();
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
    public final void t(defpackage.pp9 r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y56.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        Context context = viewGroup.getContext();
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    ?? frameLayout = new FrameLayout(context);
                    qsd.h(ord.Y6, null, frameLayout);
                    Drawable drawable = frameLayout.getResources().getDrawable(2131232755);
                    frameLayout.a = drawable;
                    qsd.x(frameLayout, drawable, ord.Ii, null, PorterDuff.Mode.MULTIPLY);
                    TextView textView = new TextView(frameLayout.getContext());
                    frameLayout.b = textView;
                    sw2.t(textView, 1, 14.0f);
                    qsd.X(textView, ord.Ji, null);
                    int i3 = 3;
                    if (qo6.a0) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    textView.setGravity(i2 | 16);
                    if (qo6.a0) {
                        i3 = 5;
                    }
                    frameLayout.addView(textView, tzg.d(-1, -1.0f, i3 | 48, 16.0f, 0.0f, 16.0f, 0.0f));
                    view = frameLayout;
                } else {
                    view = new View(context);
                }
            } else {
                view = new wb((byte) 18, context, this);
            }
        } else {
            view = new dp5(context, 1, 0, false);
        }
        return new pp9(view);
    }
}
