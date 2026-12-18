package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class y88 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public p88 f;
    public j18 h;
    public qsc n;
    public boolean r;

    public y88(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
        super(null);
        this.a = charSequence;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.r = !arrayList.isEmpty();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 16));
        FrameLayout frameLayout = new FrameLayout(context);
        qsc qscVar = new qsc(this, new k25(this, (byte) 26), new vw6(this, (byte) 26), null);
        this.n = qscVar;
        qscVar.y1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, zdf.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final boolean g0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((v88) arrayList.get(0)).a != 0 || ((v88) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.n;
    }

    public final boolean h0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !g0() && ((v88) y40.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        j18 j18Var = this.h;
        if (j18Var != null) {
            j18Var.run();
        }
        super.onBecomeFullyHidden();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.r) {
            ArrayList arrayList = this.b;
            if (!arrayList.isEmpty()) {
                arrayList.clear();
                p88 p88Var = this.f;
                if (p88Var != null) {
                    p88Var.run();
                }
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        super.onThemeColorsChanged();
        try {
            if (this.n != null) {
                for (int i2 = 0; i2 < this.n.getChildCount(); i2++) {
                    View childAt = this.n.getChildAt(i2);
                    if ((childAt instanceof f3c) && ((f3c) childAt).b == -1) {
                        if (this.r) {
                            i = j6c.Z5;
                        } else {
                            i = j6c.Y5;
                        }
                        m7c.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
