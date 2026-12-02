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
    public cy9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public zx9 n;
    public ub9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void b0(bqb bqbVar, int i) {
        for (int i2 = 0; i2 < bqbVar.getChildCount(); i2++) {
            View childAt = bqbVar.getChildAt(i2);
            if ((childAt instanceof w69) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                ytb M = cub.M(i);
                atb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                cub.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final dy9 c0() {
        cy9 cy9Var = this.c;
        if (cy9Var != null) {
            return cy9Var;
        }
        return c4f.a(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            lqa lqaVar = this.simpleActionBar;
            if (z) {
                lqaVar.setTitle(ue6.M0(2131747609, null));
            } else {
                lqaVar.setTitle(ue6.M0(2131745642, null));
            }
        } else {
            int i2 = this.a;
            lqa lqaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                lqaVar2.setTitle(ue6.M0(2131745634, null));
            } else if (i2 == 2) {
                lqaVar2.setTitle(ue6.M0(2131745641, null));
            } else {
                lqaVar2.setTitle(ue6.M0(2131745643, null));
            }
        }
        ub9 ub9Var = new ub9(context, null);
        this.r = ub9Var;
        ub9Var.x1();
        this.r.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.n(400L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.r.setItemAnimator(fd3Var);
        this.r.setLayoutManager(new a86());
        ub9 ub9Var2 = this.r;
        zx9 zx9Var = new zx9(this);
        this.n = zx9Var;
        ub9Var2.setAdapter(zx9Var);
        this.r.setOnItemClickListener(new yx9(this));
        this.r.setOnItemLongClickListener(new yx9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(wsb.f(etb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745658;
            }
            textView.setText(ue6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(gl.o());
            cub.X(textView, etb.Ji, null);
            frameLayout2.addView(textView, vxe.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new is8(this, (byte) 11));
            frameLayout.addView(frameLayout2, vxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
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
            cy9 cy9Var = this.c;
            l.put(cy9Var.d, cy9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        c4f.f(this.a);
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
            arrayList2.add(new ay9(9));
            arrayList2.add(new ay9(3));
        }
        arrayList2.add(new ay9(5, ue6.M0(2131745644, null)));
        this.e = arrayList2.size();
        arrayList2.add(new ay9(6));
        this.f = arrayList2.size();
        arrayList2.add(new ay9(6));
        if (this.c != null) {
            str = ue6.M0(2131745639, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = ue6.M0(2131745637, null);
            } else if (i == 4) {
                str = ue6.M0(2131745640, null);
            } else if (i == 2) {
                str = ue6.M0(2131745638, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new ay9(7, str));
        if (c0().b) {
            arrayList2.add(new ay9(5, ue6.M0(2131748411, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new ay9(8));
            this.h = arrayList2.size();
            arrayList2.add(new ay9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new ay9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new ay9((cy9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new ay9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new ay9(4));
            }
            arrayList2.add(new ay9(10));
        }
        zx9 zx9Var = this.n;
        if (zx9Var != null) {
            if (arrayList != null) {
                zx9Var.E(arrayList, arrayList2);
            } else {
                zx9Var.f();
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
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
            cy9 cy9Var = (cy9) dgc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = cy9Var;
            if (cy9Var == null) {
                this.d = true;
                this.c = new dy9();
                ey9 a = c4f.a(this.a);
                cy9 cy9Var2 = this.c;
                cy9Var2.a = a.a;
                cy9Var2.b = a.b;
                cy9Var2.c = a.c;
                cy9Var2.d = this.b;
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
