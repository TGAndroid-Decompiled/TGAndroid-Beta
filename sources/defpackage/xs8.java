package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class xs8 extends e implements ss7 {
    public final boolean H;
    public rb9 a;
    public l86 b;
    public st c;
    public j44 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public xs8() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.p6));
        hashSet.add(Integer.valueOf(ave.o6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.H;
        if (z) {
            poaVar.setTitle(rf6.M0(2131753635, null));
        } else if (z) {
            poaVar.setTitle(rf6.M0(2131750652, null));
        } else {
            poaVar.setTitle(rf6.M0(2131747891, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.d = j44Var;
        if (z) {
            j44Var.setText(rf6.M0(2131747775, null));
        } else {
            j44Var.setText(rf6.M0(2131747759, null));
        }
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.z1();
        this.a.setItemSelectorColorProvider(new ws8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        rb9 rb9Var2 = this.a;
        l86 l86Var = new l86(1, false);
        this.b = l86Var;
        rb9Var2.setLayoutManager(l86Var);
        this.a.setVerticalScrollBarEnabled(false);
        rb9 rb9Var3 = this.a;
        st stVar = new st((byte) 25, context, this);
        this.c = stVar;
        rb9Var3.setAdapter(stVar);
        rb9 rb9Var4 = this.a;
        if (rf6.a0) {
            i = 1;
        }
        rb9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        this.a.setOnItemClickListener(new si4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new ws8(this));
        if (z) {
            this.a.setOnScrollListener(new q87(this, (byte) 12));
            int i2 = getMessagesController().D0;
            j44 j44Var2 = this.d;
            if (i2 < 0) {
                j44Var2.b();
            } else {
                j44Var2.c();
            }
        }
        f0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rb9 rb9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gg7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (rb9Var = this.a) != null) {
                int childCount = rb9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof nn6) {
                        ((nn6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == ws7.i0) {
            this.d.c();
            f0();
        }
    }

    public final void e0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        wx5 K = wx5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(ave.v0(null, ave.X5, false)));
        boolean z3 = this.H;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, rf6.M0(2131743324, null), new as8(this, l, (byte) 5), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232430;
        }
        K.m(i, new uj6(this, l), rf6.M0(2131745852, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    public final void f0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().D0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.H;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().C0.size();
                if (size != 0) {
                    if (z) {
                        int i3 = this.e;
                        this.e = i3 + 1;
                        this.n = i3;
                    }
                    int i4 = this.e;
                    this.r = i4;
                    int i5 = i4 + size;
                    this.s = i5;
                    int i6 = i5 + 1;
                    this.e = i6;
                    this.w = i5;
                    if (!z) {
                        this.e = i5 + 2;
                        this.x = i6;
                    }
                } else {
                    this.n = -1;
                    this.r = -1;
                    this.s = -1;
                    this.w = -1;
                    this.x = -1;
                }
            } else {
                throw null;
            }
        }
        st stVar = this.c;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 6);
        arrayList.add(new dwe(this.a, 16, new Class[]{nn6.class, kn6.class, xi5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.a, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, ra2Var, ave.s6));
        arrayList.add(new dwe(this.a, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ws7.f(this.currentAccount).b(this, 2);
        if (this.H) {
            ws7.f(this.currentAccount).b(this, ws7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, 2);
        if (this.H) {
            ws7.f(this.currentAccount).n(this, ws7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.c;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j44 j44Var = this.d;
            if (j44Var != null) {
                j44Var.setProgressBarColor(ave.v0(null, ave.b6, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
