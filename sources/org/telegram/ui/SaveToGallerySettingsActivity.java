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
    public cba c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public zaa n;
    public oo9 r;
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
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            n4b n4bVar = this.simpleActionBar;
            if (z) {
                n4bVar.setTitle(qo6.M0(2131747460, null));
            } else {
                n4bVar.setTitle(qo6.M0(2131745489, null));
            }
        } else {
            int i2 = this.a;
            n4b n4bVar2 = this.simpleActionBar;
            if (i2 == 1) {
                n4bVar2.setTitle(qo6.M0(2131745481, null));
            } else if (i2 == 2) {
                n4bVar2.setTitle(qo6.M0(2131745488, null));
            } else {
                n4bVar2.setTitle(qo6.M0(2131745490, null));
            }
        }
        oo9 oo9Var = new oo9(context, null);
        this.r = oo9Var;
        oo9Var.z1();
        this.r.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.n(400L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.r.setItemAnimator(lh3Var);
        this.r.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.r;
        zaa zaaVar = new zaa(this);
        this.n = zaaVar;
        oo9Var2.setAdapter(zaaVar);
        this.r.setOnItemClickListener(new yaa(this));
        this.r.setOnItemLongClickListener(new yaa(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(grd.f(ord.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745505;
            }
            textView.setText(qo6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(an.o());
            qsd.X(textView, ord.Bi, null);
            frameLayout2.addView(textView, tzg.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new pz8(this, (byte) 17));
            frameLayout.addView(frameLayout2, tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        m0();
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(lod lodVar, int i) {
        for (int i2 = 0; i2 < lodVar.getChildCount(); i2++) {
            View childAt = lodVar.getChildAt(i2);
            if ((childAt instanceof tj9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                msd M = qsd.M(i);
                krd resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                qsd.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final dba k0() {
        cba cbaVar = this.c;
        if (cbaVar != null) {
            return cbaVar;
        }
        return i6h.a(this.a);
    }

    public final void l0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            cba cbaVar = this.c;
            l.put(cbaVar.d, cbaVar);
            getUserConfig().z(this.a, l);
            return;
        }
        i6h.f(this.a);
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
            arrayList2.add(new aba(9));
            arrayList2.add(new aba(3));
        }
        arrayList2.add(new aba(5, qo6.M0(2131745491, null)));
        this.e = arrayList2.size();
        arrayList2.add(new aba(6));
        this.f = arrayList2.size();
        arrayList2.add(new aba(6));
        if (this.c != null) {
            str = qo6.M0(2131745486, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = qo6.M0(2131745484, null);
            } else if (i == 4) {
                str = qo6.M0(2131745487, null);
            } else if (i == 2) {
                str = qo6.M0(2131745485, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new aba(7, str));
        if (k0().b) {
            arrayList2.add(new aba(5, qo6.M0(2131748307, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new aba(8));
            this.h = arrayList2.size();
            arrayList2.add(new aba(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new aba(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new aba((cba) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new aba(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new aba(4));
            }
            arrayList2.add(new aba(10));
        }
        zaa zaaVar = this.n;
        if (zaaVar != null) {
            if (arrayList != null) {
                zaaVar.E(arrayList, arrayList2);
            } else {
                zaaVar.f();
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
            cba cbaVar = (cba) mfe.h(this.currentAccount).l(this.a).get(this.b);
            this.c = cbaVar;
            if (cbaVar == null) {
                this.d = true;
                this.c = new dba();
                eba a = i6h.a(this.a);
                cba cbaVar2 = this.c;
                cbaVar2.a = a.a;
                cbaVar2.b = a.b;
                cbaVar2.c = a.c;
                cbaVar2.d = this.b;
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
