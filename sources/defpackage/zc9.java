package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zc9 extends e implements uv7 {
    public kf9 a;
    public m82 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public fha h;
    public xc9 n;

    public zc9() {
        super(null);
        this.d = -1;
    }

    public static jr5 h0(zc9 zc9Var) {
        return zc9Var.parentLayout;
    }

    public static int i0(zc9 zc9Var) {
        return zc9Var.currentAccount;
    }

    public static int j0(zc9 zc9Var) {
        return zc9Var.currentAccount;
    }

    public static int k0(zc9 zc9Var) {
        return zc9Var.currentAccount;
    }

    public static int l0(zc9 zc9Var) {
        return zc9Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 9));
        FrameLayout frameLayout = new FrameLayout(context);
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((qe3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.a;
        m82 m82Var = new m82(this, context, false, (byte) 22);
        this.b = m82Var;
        kf9Var2.setAdapter(m82Var);
        this.a.setOnItemClickListener(new i79(this, (byte) 3));
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        p0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == yv7.e5) {
                this.b.f();
            } else if (i == yv7.o5) {
                p0();
                this.b.f();
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 16), aje.X5, aje.A6, aje.t6, aje.c6, aje.U6, aje.v6, aje.j7, aje.Z5, aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof zc0) {
            zc0 zc0Var = (zc0) view;
            if (zc0Var.n && !getUserConfig().p()) {
                showDialog(new lt8((e) this, 4, true));
                return;
            }
            sy6.e0(this.currentAccount).e2(zc0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof yc9) {
            yc9 yc9Var = (yc9) view;
            if (this.n == null) {
                m9a[] m9aVarArr = new m9a[1];
                an anVar = yc9Var.a;
                if (anVar != null) {
                    anVar.f();
                    yc9Var.b();
                    Rect rect = nm.Q;
                    rect.set(anVar.getBounds());
                    i2 = (-(yc9Var.getHeight() - rect.centerY())) - nm.M(16.0f);
                    i = rect.centerX() - ((nm.q.x - nm.M(12.0f)) - ((int) Math.min(nm.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                wc9 wc9Var = new wc9(this, this, getParentActivity(), Integer.valueOf(i), yc9Var, m9aVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        wc9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ?? obj = new Object();
                    obj.f = ((dqb) arrayList.get(i3)).reaction;
                    arrayList2.add(obj);
                }
                wc9Var.setRecentReactions(arrayList2);
                wc9Var.setSaveState(3);
                wc9Var.x(anVar, yc9Var);
                xc9 xc9Var = new xc9(this, wc9Var);
                this.n = xc9Var;
                m9aVarArr[0] = xc9Var;
                xc9Var.showAsDropDown(yc9Var, 0, i2, 53);
                m9aVarArr[0].a();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        fha fhaVar = this.h;
        if (fhaVar != null) {
            fhaVar.a();
            this.h = null;
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar2 = new fha(notificationCenter, this);
        fhaVar2.b(yv7.e5);
        fhaVar2.b(yv7.o5);
        this.h = fhaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fha fhaVar = this.h;
        if (fhaVar != null) {
            fhaVar.a();
            this.h = null;
        }
    }

    public final void p0() {
        this.f = 2;
        this.c = true;
        if (b6f.h(this.currentAccount).p()) {
            this.d = -1;
            int i = this.f;
            this.f = i + 1;
            this.e = i;
            return;
        }
        this.e = -1;
        this.d = this.f;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
