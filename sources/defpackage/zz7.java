package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zz7 extends e {
    public final CharSequence a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final int e;
    public sr7 f;
    public dr7 h;
    public pgf n;
    public boolean r;

    public zz7(CharSequence charSequence, ArrayList arrayList, int i, int i2, int i3) {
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
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(this.a);
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        pgf pgfVar = new pgf(this, new tw4(this, (byte) 26), new kv7(this, (byte) 4), null);
        this.n = pgfVar;
        pgfVar.z1();
        this.n.setSectionsDrawBackground(true);
        frameLayout.addView(this.n, g2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final boolean e0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() != 1 || ((wz7) arrayList.get(0)).a != 0 || ((wz7) arrayList.get(0)).b != 1439) {
            return false;
        }
        return true;
    }

    public final boolean f0() {
        ArrayList arrayList = this.b;
        if (arrayList.size() >= this.e) {
            return false;
        }
        if (!arrayList.isEmpty() && !e0() && ((wz7) c50.g(1, arrayList)).b >= Math.min(1438, this.d - 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.n;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        dr7 dr7Var = this.h;
        if (dr7Var != null) {
            dr7Var.run();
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
                sr7 sr7Var = this.f;
                if (sr7Var != null) {
                    sr7Var.run();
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
                    if ((childAt instanceof vre) && ((vre) childAt).b == -1) {
                        if (this.r) {
                            i = ave.Z5;
                        } else {
                            i = ave.Y5;
                        }
                        bwe.h(i, null, childAt);
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
