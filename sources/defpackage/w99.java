package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w99 extends e implements as7 {
    public mc9 a;
    public s99 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public hea h;
    public u99 n;

    public w99() {
        super(null);
        this.d = -1;
    }

    public static int c0(w99 w99Var) {
        return w99Var.currentAccount;
    }

    public static int d0(w99 w99Var) {
        return w99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(pf6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((yd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new v86());
        mc9 mc9Var2 = this.a;
        s99 s99Var = new s99(this, context);
        this.b = s99Var;
        mc9Var2.setAdapter(s99Var);
        this.a.setOnItemClickListener(new d99(this, (byte) 1));
        frameLayout.addView(this.a, tye.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        h0();
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == es7.Y4) {
                this.b.f();
            } else if (i == es7.i5) {
                h0();
                this.b.f();
            }
        }
    }

    public final void g0(View view) {
        int i;
        int i2;
        Point point;
        if (view instanceof ub0) {
            ub0 ub0Var = (ub0) view;
            if (ub0Var.n && !getUserConfig().p()) {
                showDialog(new dq8((e) this, 4, true));
                return;
            }
            hw6.d0(this.currentAccount).d2(ub0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof v99) {
            v99 v99Var = (v99) view;
            if (this.n == null) {
                o6a[] o6aVarArr = new o6a[1];
                bm bmVar = v99Var.a;
                if (bmVar != null) {
                    bmVar.f();
                    v99Var.b();
                    Rect rect = ol.Q;
                    rect.set(bmVar.getBounds());
                    i2 = (-(v99Var.getHeight() - rect.centerY())) - ol.M(16.0f);
                    i = rect.centerX() - ((ol.q.x - ol.M(12.0f)) - ((int) Math.min(ol.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                t99 t99Var = new t99(this, this, getParentActivity(), Integer.valueOf(i), v99Var, o6aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        t99Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ?? obj = new Object();
                    obj.f = ((TLRPC.TL_availableReaction) arrayList.get(i3)).reaction;
                    arrayList2.add(obj);
                }
                t99Var.setRecentReactions(arrayList2);
                t99Var.setSaveState(3);
                t99Var.y(bmVar, v99Var);
                u99 u99Var = new u99(this, t99Var);
                this.n = u99Var;
                o6aVarArr[0] = u99Var;
                u99Var.showAsDropDown(v99Var, 0, i2, 53);
                o6aVarArr[0].a();
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return v5f.a(new r10(this, (byte) 16), xtb.d6, xtb.G6, xtb.z6, xtb.i6, xtb.a7, xtb.B6, xtb.p7, xtb.f6, xtb.g6, xtb.O6, xtb.P6, xtb.Q6, xtb.R6);
    }

    public final void h0() {
        this.f = 2;
        this.c = true;
        if (ygc.h(this.currentAccount).p()) {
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        hea heaVar = this.h;
        if (heaVar != null) {
            heaVar.a();
            this.h = null;
        }
        es7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar2 = new hea(notificationCenter, this);
        heaVar2.b(es7.Y4);
        heaVar2.b(es7.i5);
        this.h = heaVar2;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hea heaVar = this.h;
        if (heaVar != null) {
            heaVar.a();
            this.h = null;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
