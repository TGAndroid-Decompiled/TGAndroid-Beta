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
public final class vx3 extends e {
    public rx3 E;
    public sx3 a;
    public bi9 b;
    public m16 c;
    public ImageView d;
    public final ArrayList e;
    public ux3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public vx3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().m4(arrayList2, true);
        getMessagesController().f4(arrayList3, true);
        e0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        bm.h3(new uf3(this, (byte) 20), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(false);
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(wi6.M0(2131742251, null));
        } else {
            aVar.setTitle(wi6.M0(2131742242, null));
        }
        this.actionBar.w().d(1, wi6.M0(2131751310, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 14));
        this.a = new sx3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        r1c.h(p0c.U6, null, frameLayout);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.setLayoutManager(new cc6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((qe3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, o6f.c(-1.0f, -1));
        m16 m16Var = new m16(new tx3(this));
        this.c = m16Var;
        m16Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new a57(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        j06 j06Var;
        boolean z;
        int i2;
        int d;
        Object Z1;
        if (i == this.h) {
            k06 k06Var = new k06(context, this.currentAccount, null, 0L, this, null);
            k06Var.c2 = new dx3(this, (byte) 2);
            xw7.f(k06Var.a).b(k06Var, xw7.r);
            k06Var.d2 = new ArrayList(pk7.u1(k06Var.a).F);
            k06Var.K0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                j06Var = k06Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = qi3.y(longValue);
                int i5 = k06Var.a;
                if (y) {
                    Z1 = pk7.u1(i5).M0(Long.valueOf(-longValue));
                } else {
                    Z1 = pk7.u1(i5).Z1(l);
                }
                wj5 wj5Var = new wj5(j06Var.getContext(), Z1);
                j06Var.a(wj5Var, false);
                wj5Var.setOnClickListener(k06Var.h2);
                i4++;
            }
            k06Var.J0(false);
            int childCount = j06Var.getChildCount();
            Point point = bm.q;
            if (point.x < point.y) {
                z = true;
            } else {
                z = false;
            }
            if (!bm.S1() && !z) {
                k06Var.i2 = bm.M(56.0f);
            } else {
                k06Var.i2 = bm.M(144.0f);
            }
            boolean S1 = bm.S1();
            int i6 = point.x;
            if (S1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(bm.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - bm.M(26.0f);
            int M2 = bm.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = j06Var.getChildAt(i8);
                if (childAt instanceof wj5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = nu9.w(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = nu9.w(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = bm.M(42.0f) + M2;
            if (k06Var.c2 != null) {
                if (k06Var.W1) {
                    d = Math.min(k06Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = o40.d(52.0f, Math.min(k06Var.i2, M3), 0);
            }
            int i9 = k06Var.k2;
            if (k06Var.V1.m() > 0) {
                i3 = bm.M(56.0f);
            }
            k06Var.k2 = i3;
            if (d != k06Var.e2 || i9 != i3) {
                k06Var.e2 = d;
            }
            showDialog(k06Var);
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
        sx3 sx3Var = this.a;
        if (sx3Var != null) {
            sx3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A8));
        arrayList.add(new t1c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.z8));
        int i = p0c.k6;
        arrayList.add(new t1c(this.b, 0, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, i));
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
        om3.y4(k5.a(this.currentAccount));
        getMediaDataController().Q0(true);
        return super.onFragmentCreate();
    }
}
