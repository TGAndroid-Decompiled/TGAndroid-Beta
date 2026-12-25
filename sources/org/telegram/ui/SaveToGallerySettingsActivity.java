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
    public kaa c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public haa n;
    public un9 r;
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
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            v3b v3bVar = this.simpleActionBar;
            if (z) {
                v3bVar.setTitle(uo6.M0(2131747460, null));
            } else {
                v3bVar.setTitle(uo6.M0(2131745489, null));
            }
        } else {
            int i2 = this.a;
            v3b v3bVar2 = this.simpleActionBar;
            if (i2 == 1) {
                v3bVar2.setTitle(uo6.M0(2131745481, null));
            } else if (i2 == 2) {
                v3bVar2.setTitle(uo6.M0(2131745488, null));
            } else {
                v3bVar2.setTitle(uo6.M0(2131745490, null));
            }
        }
        un9 un9Var = new un9(context, null);
        this.r = un9Var;
        un9Var.z1();
        this.r.setSectionsDrawBackground(true);
        rh3 rh3Var = new rh3();
        rh3Var.n(400L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.r.setItemAnimator(rh3Var);
        this.r.setLayoutManager(new bi6());
        un9 un9Var2 = this.r;
        haa haaVar = new haa(this);
        this.n = haaVar;
        un9Var2.setAdapter(haaVar);
        this.r.setOnItemClickListener(new gaa(this));
        this.r.setOnItemLongClickListener(new gaa(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(v6c.f(d7c.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745505;
            }
            textView.setText(uo6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(cn.o());
            f8c.X(textView, d7c.Bi, null);
            frameLayout2.addView(textView, eff.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new uy8(this, (byte) 17));
            frameLayout.addView(frameLayout2, eff.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.r;
    }

    public final void i0(a4c a4cVar, int i) {
        for (int i2 = 0; i2 < a4cVar.getChildCount(); i2++) {
            View childAt = a4cVar.getChildAt(i2);
            if ((childAt instanceof yi9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                b8c M = f8c.M(i);
                z6c resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                f8c.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final laa j0() {
        kaa kaaVar = this.c;
        if (kaaVar != null) {
            return kaaVar;
        }
        return plf.a(this.a);
    }

    public final void k0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            kaa kaaVar = this.c;
            l.put(kaaVar.d, kaaVar);
            getUserConfig().z(this.a, l);
            return;
        }
        plf.f(this.a);
    }

    public final void l0() {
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
            arrayList2.add(new iaa(9));
            arrayList2.add(new iaa(3));
        }
        arrayList2.add(new iaa(5, uo6.M0(2131745491, null)));
        this.e = arrayList2.size();
        arrayList2.add(new iaa(6));
        this.f = arrayList2.size();
        arrayList2.add(new iaa(6));
        if (this.c != null) {
            str = uo6.M0(2131745486, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = uo6.M0(2131745484, null);
            } else if (i == 4) {
                str = uo6.M0(2131745487, null);
            } else if (i == 2) {
                str = uo6.M0(2131745485, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new iaa(7, str));
        if (j0().b) {
            arrayList2.add(new iaa(5, uo6.M0(2131748307, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new iaa(8));
            this.h = arrayList2.size();
            arrayList2.add(new iaa(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new iaa(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new iaa((kaa) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new iaa(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new iaa(4));
            }
            arrayList2.add(new iaa(10));
        }
        haa haaVar = this.n;
        if (haaVar != null) {
            if (arrayList != null) {
                haaVar.E(arrayList, arrayList2);
            } else {
                haaVar.f();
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
            kaa kaaVar = (kaa) yuc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = kaaVar;
            if (kaaVar == null) {
                this.d = true;
                this.c = new laa();
                maa a = plf.a(this.a);
                kaa kaaVar2 = this.c;
                kaaVar2.a = a.a;
                kaaVar2.b = a.b;
                kaaVar2.c = a.c;
                kaaVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        l0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
