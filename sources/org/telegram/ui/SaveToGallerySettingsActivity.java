package org.telegram.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public sy9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public py9 n;
    public mc9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void b0(uqb uqbVar, int i) {
        for (int i2 = 0; i2 < uqbVar.getChildCount(); i2++) {
            View childAt = uqbVar.getChildAt(i2);
            if ((childAt instanceof o79) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                qub M = uub.M(i);
                stb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                uub.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final ty9 c0() {
        sy9 sy9Var = this.c;
        if (sy9Var != null) {
            return sy9Var;
        }
        return z4f.a(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            bra braVar = this.simpleActionBar;
            if (z) {
                braVar.setTitle(qf6.M0(2131747609, null));
            } else {
                braVar.setTitle(qf6.M0(2131745639, null));
            }
        } else {
            int i2 = this.a;
            bra braVar2 = this.simpleActionBar;
            if (i2 == 1) {
                braVar2.setTitle(qf6.M0(2131745631, null));
            } else if (i2 == 2) {
                braVar2.setTitle(qf6.M0(2131745638, null));
            } else {
                braVar2.setTitle(qf6.M0(2131745640, null));
            }
        }
        mc9 mc9Var = new mc9(context, null);
        this.r = mc9Var;
        mc9Var.y1();
        this.r.setSectionsDrawBackground(true);
        zd3 zd3Var = new zd3();
        zd3Var.n(400L);
        zd3Var.o(k63.h);
        zd3Var.C = false;
        zd3Var.m = false;
        this.r.setItemAnimator(zd3Var);
        this.r.setLayoutManager(new w86());
        mc9 mc9Var2 = this.r;
        py9 py9Var = new py9(this);
        this.n = py9Var;
        mc9Var2.setAdapter(py9Var);
        this.r.setOnItemClickListener(new oy9(this));
        this.r.setOnItemLongClickListener(new oy9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(otb.f(wtb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745655;
            }
            textView.setText(qf6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(pl.o());
            uub.X(textView, wtb.Ji, null);
            frameLayout2.addView(textView, sye.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new xs8(this, (byte) 11));
            frameLayout.addView(frameLayout2, sye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            sy9 sy9Var = this.c;
            l.put(sy9Var.d, sy9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        z4f.f(this.a);
    }

    public final void e0() {
        ArrayList arrayList;
        String str;
        this.maxVideoSizeRow = -1;
        this.addExceptionRow = -1;
        this.deleteAllExceptionsRow = -1;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.s;
        if (!z && this.n != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        if (this.c != null) {
            arrayList2.add(new qy9(9));
            arrayList2.add(new qy9(3));
        }
        arrayList2.add(new qy9(5, qf6.M0(2131745641, null)));
        this.e = arrayList2.size();
        arrayList2.add(new qy9(6));
        this.f = arrayList2.size();
        arrayList2.add(new qy9(6));
        if (this.c != null) {
            str = qf6.M0(2131745636, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = qf6.M0(2131745634, null);
            } else if (i == 4) {
                str = qf6.M0(2131745637, null);
            } else if (i == 2) {
                str = qf6.M0(2131745635, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new qy9(7, str));
        if (c0().b) {
            arrayList2.add(new qy9(5, qf6.M0(2131748411, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new qy9(8));
            this.h = arrayList2.size();
            arrayList2.add(new qy9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new qy9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new qy9((sy9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new qy9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new qy9(4));
            }
            arrayList2.add(new qy9(10));
        }
        py9 py9Var = this.n;
        if (py9Var != null) {
            if (arrayList != null) {
                py9Var.E(arrayList, arrayList2);
            } else {
                py9Var.f();
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt("type");
        this.w = getUserConfig().l(this.a);
        long j = getArguments().getLong("dialog_id");
        this.b = j;
        if (j != 0) {
            sy9 sy9Var = (sy9) ygc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = sy9Var;
            if (sy9Var == null) {
                this.d = true;
                this.c = new ty9();
                uy9 a = z4f.a(this.a);
                sy9 sy9Var2 = this.c;
                sy9Var2.a = a.a;
                sy9Var2.b = a.b;
                sy9Var2.c = a.c;
                sy9Var2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        e0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
