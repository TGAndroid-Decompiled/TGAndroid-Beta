package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class ww1 extends FrameLayout {
    public kd a;
    public uw1 b;
    public boolean c;

    public final void a(uw1 uw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = uw1Var;
            uw1Var.setVisibility(8);
            addView(uw1Var, layoutParams);
        }
    }

    public final void b(kd kdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = kdVar;
            addView(kdVar, layoutParams);
        }
    }

    public uw1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        kd kdVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        kdVar.setVisibility(i);
        uw1 uw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        uw1Var.setVisibility(i2);
    }

    public void setEditSuggestionMode(boolean z) {
        setEditMode(z);
        if (z) {
            this.a.setVisibility(0);
        }
        this.b.a[0].setOnlyIconMode(z);
        this.b.a[1].setOnlyIconMode(z);
    }
}
