package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class wi1 extends FrameLayout implements kvb {
    public final aa8 a;
    public final vi1 b;
    public final tta c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final dj1 h;

    public wi1(dj1 dj1Var, Activity activity) {
        super(activity);
        nvb nvbVar;
        int i;
        nvb nvbVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = dj1Var;
        Context context = getContext();
        nvbVar = ((e) dj1Var).resourceProvider;
        aa8 aa8Var = new aa8(context, nvbVar);
        this.a = aa8Var;
        aa8Var.setProgressToGradient(1.0f);
        aa8Var.G = true;
        addView(aa8Var, n0f.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) dj1Var).currentAccount;
        long j = dj1Var.a;
        nvbVar2 = ((e) dj1Var).resourceProvider;
        vi1 vi1Var = new vi1(this, context2, i, j, nvbVar2);
        this.b = vi1Var;
        boolean z = dj1Var.d;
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
        addView(vi1Var, n0f.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (dj1Var instanceof mg5) {
            tta ttaVar = new tta(getContext());
            this.c = ttaVar;
            ttaVar.setGravity(19);
            int i4 = svb.A8;
            ttaVar.setTextColor(dj1Var.getThemedColor(i4));
            ttaVar.setTypeface(ul.o());
            ttaVar.l(fg6.M0(2131752525, null), false);
            ttaVar.setAlpha(0.0f);
            a();
            addView(ttaVar, n0f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(svb.g0(svb.r1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(vi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (dj1Var.d && dj1Var.s == -1) {
                i2 = dj1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = dj1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(ul.U2(fg6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(fg6.M0(2131753339, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, n0f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, n0f.e(-1, -2, 80));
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
        if (!ul.Q1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        tta ttaVar = this.c;
        ttaVar.setTextSize(i);
        if (ul.Q1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        ttaVar.setTranslationY(ul.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.A8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        tta ttaVar = this.c;
        if (ttaVar != null) {
            dj1 dj1Var = this.h;
            int i = -1;
            if (dj1Var.d && dj1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = dj1Var.getThemedColor(svb.A8);
            }
            ttaVar.setTextColor(themedColor);
            if (dj1Var.d && dj1Var.s == -1) {
                i = dj1Var.getThemedColor(svb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
