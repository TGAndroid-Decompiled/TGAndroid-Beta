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
public final class xx8 extends e implements ax7 {
    public final boolean H;
    public ch9 a;
    public xb6 b;
    public n82 c;
    public h64 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public xx8() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        gva gvaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.H;
        if (z) {
            gvaVar.setTitle(fj6.M0(2131753635, null));
        } else if (z) {
            gvaVar.setTitle(fj6.M0(2131750652, null));
        } else {
            gvaVar.setTitle(fj6.M0(2131747891, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 3));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.d = h64Var;
        if (z) {
            h64Var.setText(fj6.M0(2131747775, null));
        } else {
            h64Var.setText(fj6.M0(2131747759, null));
        }
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.z1();
        this.a.setItemSelectorColorProvider(new wx8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        ch9 ch9Var2 = this.a;
        xb6 xb6Var = new xb6(1, false);
        this.b = xb6Var;
        ch9Var2.setLayoutManager(xb6Var);
        this.a.setVerticalScrollBarEnabled(false);
        ch9 ch9Var3 = this.a;
        n82 n82Var = new n82(this, context, (byte) 20);
        this.c = n82Var;
        ch9Var3.setAdapter(n82Var);
        ch9 ch9Var4 = this.a;
        if (fj6.a0) {
            i = 1;
        }
        ch9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        this.a.setOnItemClickListener(new el4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new wx8(this));
        if (z) {
            this.a.setOnScrollListener(new xd7(this, (byte) 11));
            int i2 = getMessagesController().D0;
            h64 h64Var2 = this.d;
            if (i2 < 0) {
                h64Var2.b();
            } else {
                h64Var2.c();
            }
        }
        i0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ch9 ch9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mk7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (ch9Var = this.a) != null) {
                int childCount = ch9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof fr6) {
                        ((fr6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == ex7.i0) {
            this.d.c();
            i0();
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 6);
        arrayList.add(new cne(this.a, 16, new Class[]{fr6.class, br6.class, bm5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.a, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, zb2Var, yle.s6));
        arrayList.add(new cne(this.a, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        return arrayList;
    }

    public final void h0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        h16 K = h16.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(yle.v0(null, yle.X5, false)));
        boolean z3 = this.H;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, fj6.M0(2131743326, null), new zw8(this, l, (byte) 5), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232430;
        }
        K.m(i, new ln6(this, l), fj6.M0(2131745852, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    public final void i0() {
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
        n82 n82Var = this.c;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ex7.f(this.currentAccount).b(this, 2);
        if (this.H) {
            ex7.f(this.currentAccount).b(this, ex7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, 2);
        if (this.H) {
            ex7.f(this.currentAccount).n(this, ex7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.c;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            h64 h64Var = this.d;
            if (h64Var != null) {
                h64Var.setProgressBarColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
