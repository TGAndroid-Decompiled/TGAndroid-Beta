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
    public hx9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public i93 n;
    public rb9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public static int e0(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        return saveToGallerySettingsActivity.currentAccount;
    }

    public static int f0(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        return saveToGallerySettingsActivity.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 17));
        if (this.c != null) {
            boolean z = this.d;
            poa poaVar = this.simpleActionBar;
            if (z) {
                poaVar.setTitle(rf6.M0(2131747427, null));
            } else {
                poaVar.setTitle(rf6.M0(2131745456, null));
            }
        } else {
            int i2 = this.a;
            poa poaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                poaVar2.setTitle(rf6.M0(2131745448, null));
            } else if (i2 == 2) {
                poaVar2.setTitle(rf6.M0(2131745455, null));
            } else {
                poaVar2.setTitle(rf6.M0(2131745457, null));
            }
        }
        rb9 rb9Var = new rb9(context, null);
        this.r = rb9Var;
        rb9Var.z1();
        this.r.setSectionsDrawBackground(true);
        ad3 ad3Var = new ad3();
        ad3Var.n(400L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.r.setItemAnimator(ad3Var);
        this.r.setLayoutManager(new l86());
        rb9 rb9Var2 = this.r;
        i93 i93Var = new i93(this, (byte) 7);
        this.n = i93Var;
        rb9Var2.setAdapter(i93Var);
        this.r.setOnItemClickListener(new ex9(this));
        this.r.setOnItemLongClickListener(new ex9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(sue.f(ave.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745472;
            }
            textView.setText(rf6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(pm.o());
            bwe.X(textView, ave.Bi, null);
            frameLayout2.addView(textView, g2i.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new bo8(this, (byte) 17));
            frameLayout.addView(frameLayout2, g2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.r;
    }

    public final void i0(vre vreVar, int i) {
        for (int i2 = 0; i2 < vreVar.getChildCount(); i2++) {
            View childAt = vreVar.getChildAt(i2);
            if ((childAt instanceof d79) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                xve M = bwe.M(i);
                wue resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                bwe.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final ix9 j0() {
        hx9 hx9Var = this.c;
        if (hx9Var != null) {
            return hx9Var;
        }
        return r8i.a(this.a);
    }

    public final void k0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            hx9 hx9Var = this.c;
            l.put(hx9Var.d, hx9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        r8i.f(this.a);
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
            arrayList2.add(new fx9(9));
            arrayList2.add(new fx9(3));
        }
        arrayList2.add(new fx9(5, rf6.M0(2131745458, null)));
        this.e = arrayList2.size();
        arrayList2.add(new fx9(6));
        this.f = arrayList2.size();
        arrayList2.add(new fx9(6));
        if (this.c != null) {
            str = rf6.M0(2131745453, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = rf6.M0(2131745451, null);
            } else if (i == 4) {
                str = rf6.M0(2131745454, null);
            } else if (i == 2) {
                str = rf6.M0(2131745452, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new fx9(7, str));
        if (j0().b) {
            arrayList2.add(new fx9(5, rf6.M0(2131748274, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new fx9(8));
            this.h = arrayList2.size();
            arrayList2.add(new fx9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new fx9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new fx9((hx9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new fx9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new fx9(4));
            }
            arrayList2.add(new fx9(10));
        }
        i93 i93Var = this.n;
        if (i93Var != null) {
            if (arrayList != null) {
                i93Var.E(arrayList, arrayList2);
            } else {
                i93Var.f();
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
            hx9 hx9Var = (hx9) zhf.h(this.currentAccount).l(this.a).get(this.b);
            this.c = hx9Var;
            if (hx9Var == null) {
                this.d = true;
                this.c = new ix9();
                jx9 a = r8i.a(this.a);
                hx9 hx9Var2 = this.c;
                hx9Var2.a = a.a;
                hx9Var2.b = a.b;
                hx9Var2.c = a.c;
                hx9Var2.d = this.b;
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
