package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x99 extends e implements as7 {
    public mc9 a;
    public t99 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public hea h;
    public v99 n;

    public x99() {
        super(null);
        this.d = -1;
    }

    public static int c0(x99 x99Var) {
        return x99Var.currentAccount;
    }

    public static int d0(x99 x99Var) {
        return x99Var.currentAccount;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(qf6.M0(2131746101, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((zd3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new w86());
        mc9 mc9Var2 = this.a;
        t99 t99Var = new t99(this, context);
        this.b = t99Var;
        mc9Var2.setAdapter(t99Var);
        this.a.setOnItemClickListener(new d99(this, (byte) 1));
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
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
        if (view instanceof vb0) {
            vb0 vb0Var = (vb0) view;
            if (vb0Var.n && !getUserConfig().p()) {
                showDialog(new dq8((e) this, 4, true));
                return;
            }
            iw6.d0(this.currentAccount).d2(vb0Var.f.reaction);
            this.a.getAdapter().m(0, this.a.getAdapter().b());
        } else if (view instanceof w99) {
            w99 w99Var = (w99) view;
            if (this.n == null) {
                o6a[] o6aVarArr = new o6a[1];
                cm cmVar = w99Var.a;
                if (cmVar != null) {
                    cmVar.f();
                    w99Var.b();
                    Rect rect = pl.Q;
                    rect.set(cmVar.getBounds());
                    i2 = (-(w99Var.getHeight() - rect.centerY())) - pl.M(16.0f);
                    i = rect.centerX() - ((pl.q.x - pl.M(12.0f)) - ((int) Math.min(pl.M(324.0f), point.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                u99 u99Var = new u99(this, this, getParentActivity(), Integer.valueOf(i), w99Var, o6aVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        u99Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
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
                u99Var.setRecentReactions(arrayList2);
                u99Var.setSaveState(3);
                u99Var.y(cmVar, w99Var);
                v99 v99Var = new v99(this, u99Var);
                this.n = v99Var;
                o6aVarArr[0] = v99Var;
                v99Var.showAsDropDown(w99Var, 0, i2, 53);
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
        return u5f.a(new s10(this, (byte) 16), wtb.d6, wtb.G6, wtb.z6, wtb.i6, wtb.a7, wtb.B6, wtb.p7, wtb.f6, wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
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
