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
    public yx9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public vx9 n;
    public qb9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void a0(wpb wpbVar, int i) {
        for (int i2 = 0; i2 < wpbVar.getChildCount(); i2++) {
            View childAt = wpbVar.getChildAt(i2);
            if ((childAt instanceof r69) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                ttb M = xtb.M(i);
                vsb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                xtb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final zx9 b0() {
        yx9 yx9Var = this.c;
        if (yx9Var != null) {
            return yx9Var;
        }
        return y3f.a(this.a);
    }

    public final void c0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            yx9 yx9Var = this.c;
            l.put(yx9Var.d, yx9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        y3f.f(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            hqa hqaVar = this.simpleActionBar;
            if (z) {
                hqaVar.setTitle(ue6.M0(2131747614, null));
            } else {
                hqaVar.setTitle(ue6.M0(2131745647, null));
            }
        } else {
            int i2 = this.a;
            hqa hqaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                hqaVar2.setTitle(ue6.M0(2131745639, null));
            } else if (i2 == 2) {
                hqaVar2.setTitle(ue6.M0(2131745646, null));
            } else {
                hqaVar2.setTitle(ue6.M0(2131745648, null));
            }
        }
        qb9 qb9Var = new qb9(context, null);
        this.r = qb9Var;
        qb9Var.x1();
        this.r.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.n(400L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.r.setItemAnimator(fd3Var);
        this.r.setLayoutManager(new a86());
        qb9 qb9Var2 = this.r;
        vx9 vx9Var = new vx9(this);
        this.n = vx9Var;
        qb9Var2.setAdapter(vx9Var);
        this.r.setOnItemClickListener(new ux9(this));
        this.r.setOnItemLongClickListener(new ux9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(rsb.f(zsb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745663;
            }
            textView.setText(ue6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(gl.o());
            xtb.X(textView, zsb.Ji, null);
            frameLayout2.addView(textView, rxe.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new ds8(this, (byte) 11));
            frameLayout.addView(frameLayout2, rxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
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
            arrayList2.add(new wx9(9));
            arrayList2.add(new wx9(3));
        }
        arrayList2.add(new wx9(5, ue6.M0(2131745649, null)));
        this.e = arrayList2.size();
        arrayList2.add(new wx9(6));
        this.f = arrayList2.size();
        arrayList2.add(new wx9(6));
        if (this.c != null) {
            str = ue6.M0(2131745644, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = ue6.M0(2131745642, null);
            } else if (i == 4) {
                str = ue6.M0(2131745645, null);
            } else if (i == 2) {
                str = ue6.M0(2131745643, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new wx9(7, str));
        if (b0().b) {
            arrayList2.add(new wx9(5, ue6.M0(2131748414, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new wx9(8));
            this.h = arrayList2.size();
            arrayList2.add(new wx9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new wx9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new wx9((yx9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new wx9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new wx9(4));
            }
            arrayList2.add(new wx9(10));
        }
        vx9 vx9Var = this.n;
        if (vx9Var != null) {
            if (arrayList != null) {
                vx9Var.E(arrayList, arrayList2);
            } else {
                vx9Var.f();
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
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
            yx9 yx9Var = (yx9) yfc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = yx9Var;
            if (yx9Var == null) {
                this.d = true;
                this.c = new zx9();
                ay9 a = y3f.a(this.a);
                yx9 yx9Var2 = this.c;
                yx9Var2.a = a.a;
                yx9Var2.b = a.b;
                yx9Var2.c = a.c;
                yx9Var2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        d0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
