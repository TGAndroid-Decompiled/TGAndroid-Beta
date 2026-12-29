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
    public f3a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public wa3 n;
    public ch9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 15));
        if (this.c != null) {
            boolean z = this.d;
            gva gvaVar = this.simpleActionBar;
            if (z) {
                gvaVar.setTitle(fj6.M0(2131747427, null));
            } else {
                gvaVar.setTitle(fj6.M0(2131745456, null));
            }
        } else {
            int i2 = this.a;
            gva gvaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                gvaVar2.setTitle(fj6.M0(2131745448, null));
            } else if (i2 == 2) {
                gvaVar2.setTitle(fj6.M0(2131745455, null));
            } else {
                gvaVar2.setTitle(fj6.M0(2131745457, null));
            }
        }
        ch9 ch9Var = new ch9(context, null);
        this.r = ch9Var;
        ch9Var.z1();
        this.r.setSectionsDrawBackground(true);
        re3 re3Var = new re3();
        re3Var.n(400L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.r.setItemAnimator(re3Var);
        this.r.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.r;
        wa3 wa3Var = new wa3(this, (byte) 5);
        this.n = wa3Var;
        ch9Var2.setAdapter(wa3Var);
        this.r.setOnItemClickListener(new c3a(this));
        this.r.setOnItemLongClickListener(new c3a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(qle.f(yle.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745472;
            }
            textView.setText(fj6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(nm.o());
            ane.X(textView, yle.Bi, null);
            frameLayout2.addView(textView, euh.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new xs8(this, (byte) 17));
            frameLayout.addView(frameLayout2, euh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        m0();
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(tie tieVar, int i) {
        for (int i2 = 0; i2 < tieVar.getChildCount(); i2++) {
            View childAt = tieVar.getChildAt(i2);
            if ((childAt instanceof lc9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                wme M = ane.M(i);
                ule resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                ane.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final g3a k0() {
        f3a f3aVar = this.c;
        if (f3aVar != null) {
            return f3aVar;
        }
        return q0i.a(this.a);
    }

    public final void l0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            f3a f3aVar = this.c;
            l.put(f3aVar.d, f3aVar);
            getUserConfig().z(this.a, l);
            return;
        }
        q0i.f(this.a);
    }

    public final void m0() {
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
            arrayList2.add(new d3a(9));
            arrayList2.add(new d3a(3));
        }
        arrayList2.add(new d3a(5, fj6.M0(2131745458, null)));
        this.e = arrayList2.size();
        arrayList2.add(new d3a(6));
        this.f = arrayList2.size();
        arrayList2.add(new d3a(6));
        if (this.c != null) {
            str = fj6.M0(2131745453, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = fj6.M0(2131745451, null);
            } else if (i == 4) {
                str = fj6.M0(2131745454, null);
            } else if (i == 2) {
                str = fj6.M0(2131745452, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new d3a(7, str));
        if (k0().b) {
            arrayList2.add(new d3a(5, fj6.M0(2131748274, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new d3a(8));
            this.h = arrayList2.size();
            arrayList2.add(new d3a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new d3a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new d3a((f3a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new d3a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new d3a(4));
            }
            arrayList2.add(new d3a(10));
        }
        wa3 wa3Var = this.n;
        if (wa3Var != null) {
            if (arrayList != null) {
                wa3Var.E(arrayList, arrayList2);
            } else {
                wa3Var.f();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt("type");
        this.w = getUserConfig().l(this.a);
        long j = getArguments().getLong("dialog_id");
        this.b = j;
        if (j != 0) {
            f3a f3aVar = (f3a) t9f.h(this.currentAccount).l(this.a).get(this.b);
            this.c = f3aVar;
            if (f3aVar == null) {
                this.d = true;
                this.c = new g3a();
                h3a a = q0i.a(this.a);
                f3a f3aVar2 = this.c;
                f3aVar2.a = a.a;
                f3aVar2.b = a.b;
                f3aVar2.c = a.c;
                f3aVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        m0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
