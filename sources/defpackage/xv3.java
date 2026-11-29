package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xv3 extends e {
    public uh2 E;
    public uv3 a;
    public u99 b;
    public hw5 c;
    public ImageView d;
    public final ArrayList e;
    public wv3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public xv3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().k4(arrayList2, true);
        getMessagesController().d4(arrayList3, true);
        e0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        hm.d3(new ke3(this, (byte) 22), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setAllowOverlayTitle(false);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(nd6.M0(2131742476, null));
        } else {
            aVar.setTitle(nd6.M0(2131742467, null));
        }
        this.actionBar.u().e(1, nd6.M0(2131751287, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 14));
        this.a = new uv3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        asb.h(brb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.setLayoutManager(new v66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((hd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        hw5 hw5Var = new hw5(new vv3(this));
        this.c = hw5Var;
        hw5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new si2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        fv5 fv5Var;
        boolean z;
        int i2;
        int d;
        Object Y1;
        if (i == this.h) {
            gv5 gv5Var = new gv5(context, this.currentAccount, null, 0L, this, null);
            gv5Var.g2 = new ks3(this, (byte) 3);
            op7.f(gv5Var.a).b(gv5Var, op7.r);
            gv5Var.h2 = new ArrayList(ye7.t1(gv5Var.a).F);
            gv5Var.P0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                fv5Var = gv5Var.O1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = fh3.y(longValue);
                int i5 = gv5Var.a;
                if (y) {
                    Y1 = ye7.t1(i5).N0(Long.valueOf(-longValue));
                } else {
                    Y1 = ye7.t1(i5).Y1(l);
                }
                te5 te5Var = new te5(fv5Var.getContext(), Y1);
                fv5Var.a(te5Var, false);
                te5Var.setOnClickListener(gv5Var.l2);
                i4++;
            }
            gv5Var.O0(false);
            int childCount = fv5Var.getChildCount();
            Point point = hm.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!hm.O1() && !z) {
                gv5Var.m2 = hm.L(56.0f);
            } else {
                gv5Var.m2 = hm.L(144.0f);
            }
            boolean O1 = hm.O1();
            int i6 = point.x;
            if (O1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(hm.L(480.0f), point.x));
                }
                i2 = i6;
            }
            int L = i2 - hm.L(26.0f);
            int L2 = hm.L(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = fv5Var.getChildAt(i8);
                if (childAt instanceof te5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > L) {
                        L2 = mk9.w(8.0f, childAt.getMeasuredHeight(), L2);
                        i7 = 0;
                    }
                    i7 = mk9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int L3 = hm.L(42.0f) + L2;
            if (gv5Var.g2 != null) {
                if (gv5Var.a2) {
                    d = Math.min(gv5Var.m2, L3);
                } else {
                    d = 0;
                }
            } else {
                d = b10.d(52.0f, Math.min(gv5Var.m2, L3), 0);
            }
            int i9 = gv5Var.o2;
            if (gv5Var.Z1.m() > 0) {
                i3 = hm.L(56.0f);
            }
            gv5Var.o2 = i3;
            if (d != gv5Var.i2 || i9 != i3) {
                gv5Var.i2 = d;
            }
            showDialog(gv5Var);
        }
    }

    public final void e0() {
        this.w = 2;
        this.h = true;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i = this.w;
            this.n = i;
            int size = arrayList.size() + i;
            this.w = size;
            this.r = size;
        }
        int i2 = this.w;
        this.w = i2 + 1;
        this.s = i2;
        uv3 uv3Var = this.a;
        if (uv3Var != null) {
            uv3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        int i = brb.q6;
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.E == null) {
            if (z) {
                c0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        bl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}
