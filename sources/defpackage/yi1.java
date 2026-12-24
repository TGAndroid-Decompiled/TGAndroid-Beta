package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class yi1 extends FrameLayout implements h0c {
    public final td8 a;
    public final xi1 b;
    public final xxa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final fj1 h;

    public yi1(fj1 fj1Var, Activity activity) {
        super(activity);
        k0c k0cVar;
        int i;
        k0c k0cVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = fj1Var;
        Context context = getContext();
        k0cVar = ((e) fj1Var).resourceProvider;
        td8 td8Var = new td8(context, k0cVar);
        this.a = td8Var;
        td8Var.setProgressToGradient(1.0f);
        td8Var.G = true;
        addView(td8Var, o6f.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) fj1Var).currentAccount;
        long j = fj1Var.a;
        k0cVar2 = ((e) fj1Var).resourceProvider;
        xi1 xi1Var = new xi1(this, context2, i, j, k0cVar2);
        this.b = xi1Var;
        boolean z = fj1Var.d;
        if (z) {
            f = 230.0f;
        } else {
            f = 190.0f;
        }
        float f3 = f;
        if (z) {
            f2 = 24.0f;
        } else {
            f2 = 0.0f;
        }
        addView(xi1Var, o6f.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (fj1Var instanceof bj5) {
            xxa xxaVar = new xxa(getContext());
            this.c = xxaVar;
            xxaVar.setGravity(19);
            int i4 = p0c.u8;
            xxaVar.setTextColor(fj1Var.getThemedColor(i4));
            xxaVar.setTypeface(bm.o());
            xxaVar.l(wi6.M0(2131752526, null), false);
            xxaVar.setAlpha(0.0f);
            a();
            addView(xxaVar, o6f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(p0c.e0(p0c.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(xi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (fj1Var.d && fj1Var.s == -1) {
                i2 = fj1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = fj1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(bm.W2(wi6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(wi6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, o6f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, o6f.e(-1, -2, 80));
        }
    }

    public final void a() {
        boolean z;
        int i;
        float f;
        int i2 = 0;
        if (getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!bm.S1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        xxa xxaVar = this.c;
        xxaVar.setTextSize(i);
        if (bm.S1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        xxaVar.setTranslationY(bm.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            fj1 fj1Var = this.h;
            int i = -1;
            if (fj1Var.d && fj1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = fj1Var.getThemedColor(p0c.u8);
            }
            xxaVar.setTextColor(themedColor);
            if (fj1Var.d && fj1Var.s == -1) {
                i = fj1Var.getThemedColor(p0c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
