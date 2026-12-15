package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z99 extends e implements nv7 {
    public static de f;
    public wjc a;
    public final ArrayList b;
    public iva c;
    public int d;
    public boolean e;

    public z99() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int a0(z99 z99Var) {
        return z99Var.currentAccount;
    }

    public static int b0(z99 z99Var) {
        return z99Var.currentAccount;
    }

    public static yxb c0(z99 z99Var) {
        return z99Var.resourceProvider;
    }

    public static void i0(Activity activity, int i, String str, ca9 ca9Var, yxb yxbVar, xmc xmcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof mwa) && ((mwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (ca9Var == null && str == null) {
            i2 = 2131752634;
        } else {
            i2 = 2131752648;
        }
        String M0 = hi6.M0(i2, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        final s52 s52Var = new s52(activity, yxbVar);
        py6.d0(i).O(bm.G0(), true);
        s52Var.setTextSize(1, 18.0f);
        if (ca9Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = ca9Var.b;
        }
        s52Var.setText(str2);
        int i4 = cyb.d5;
        ezb.X(s52Var, i4, yxbVar);
        ezb.l(s52Var, 34, cyb.Gi, yxbVar);
        s52Var.setHintText(hi6.M0(2131752636, null));
        s52Var.setSingleLine(true);
        s52Var.setFocusable(true);
        ezb.F(s52Var, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        s52Var.setImeOptions(6);
        s52Var.setBackgroundDrawable(null);
        s52Var.setPadding(0, 0, bm.M(42.0f), 0);
        s52Var.setFilters(new InputFilter[]{new cj6((byte) 1)});
        LinearLayout k = zu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        ezb.X(textView, i4, yxbVar);
        textView.setTextSize(1, 16.0f);
        if (ca9Var == null && str == null) {
            i3 = 2131752635;
        } else {
            i3 = 2131752649;
        }
        textView.setText(hi6.M0(i3, null));
        frameLayout.addView(textView, h3f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        ezb.X(textView2, cyb.k7, yxbVar);
        zu2.p(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, h3f.e(-1, -2, 83));
        tv0 tv0Var = new tv0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new i49(tv0Var, (byte) 5)};
        s52Var.addTextChangedListener(new b00(textView2, runnableArr, false, (byte) 10));
        k.addView(frameLayout, h3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(s52Var, h3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(k);
        deVar.a = bm.M(292.0f);
        s52Var.setOnEditorActionListener(new w99(s52Var, i, ca9Var, textView2, tv0Var, xmcVar, deVarArr, view));
        alertDialog$Builder2.j(hi6.M0(2131751313, null), new h66(s52Var, tv0Var, i, ca9Var, textView2, xmcVar));
        alertDialog$Builder2.g(hi6.M0(2131752564, null), new id8((byte) 20));
        if (z) {
            f = deVar;
            r10 = 0;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                        default:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            deVar.P = new lb7(s52Var, (byte) 26);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new yi8(s52Var, (byte) 4));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                        default:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[r10].k0 = r10;
        s52Var.setSelection(s52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(hi6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 6));
        hva A = this.simpleActionBar.A();
        iva a = A.a(1, 2131232126);
        this.c = a;
        a.setContentDescription(hi6.M0(2131751294, null));
        A.a(2, 2131232118).setContentDescription(hi6.M0(2131751557, null));
        ya4 ya4Var = new ya4(context, null, (byte) 2);
        wjc wjcVar = new wjc(this, new qmc(this) {
            public final z99 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                z99 z99Var = this.b;
                switch (b) {
                    case 0:
                        z99Var.g0((ArrayList) obj, (rjc) obj2);
                        return;
                    default:
                        z99Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new u99(this), new u99(this));
        this.a = wjcVar;
        wjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        wjc wjcVar2 = this.a;
        wjcVar2.h3.r = false;
        wjcVar2.L1(new qmc(this) {
            public final z99 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                z99 z99Var = this.b;
                switch (b) {
                    case 0:
                        z99Var.g0((ArrayList) obj, (rjc) obj2);
                        return;
                    default:
                        z99Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        ya4Var.addView(this.a, h3f.c(-1.0f, -1));
        this.fragmentView = ya4Var;
        return ya4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wjc wjcVar;
        rjc rjcVar;
        if (i == rv7.H1 && (wjcVar = this.a) != null && (rjcVar = wjcVar.h3) != null) {
            rjcVar.O(true);
        }
    }

    public final void f0() {
        this.b.clear();
        bm.e0(this.a, new jn0((byte) 22));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void g0(ArrayList arrayList, rjc rjcVar) {
        String M0 = hi6.M0(2131752658, null);
        String M02 = hi6.M0(2131752645, null);
        gic gicVar = new gic(2);
        gicVar.m = M0;
        gicVar.p = M02;
        gicVar.n = "RestrictedEmoji";
        gicVar.o = "📝";
        arrayList.add(gicVar);
        rjcVar.V();
        da9 f2 = da9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((ca9) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((ca9) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < lj7.s1(f2.a).n4.j2.f()) {
            gic c = gic.c(1, 2131232432, hi6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = rjcVar.M();
        ArrayList arrayList3 = da9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ca9 ca9Var = (ca9) obj;
            gic gicVar2 = new gic(16);
            gicVar2.H = ca9Var;
            gicVar2.N(this.b.contains(Integer.valueOf(ca9Var.a)));
            arrayList.add(gicVar2);
        }
        rjcVar.L();
        rjcVar.U();
        arrayList.add(gic.E(hi6.M0(2131752656, null)));
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(gic gicVar, View view) {
        if (gicVar.d == 1) {
            i0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new lb7(this, (byte) 25));
        } else if (gicVar.a == 16 && (gicVar.H instanceof ca9)) {
            if (!this.b.isEmpty()) {
                j0(gicVar, view);
                return;
            }
            ca9 ca9Var = (ca9) gicVar.H;
            if (!ca9Var.g) {
                Bundle j = d37.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", ca9Var.b);
                gw1 gw1Var = new gw1(j);
                gw1Var.Kb(ca9Var.a);
                presentFragment(gw1Var);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(gic gicVar, View view) {
        boolean z;
        ca9 ca9Var = (ca9) gicVar.H;
        y99 y99Var = (y99) view;
        Integer valueOf = Integer.valueOf(ca9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = ca9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(ca9Var.a));
        gicVar.e = contains2;
        y99Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            bva bvaVar = this.simpleActionBar;
            if (isEmpty) {
                bvaVar.L();
            } else {
                bvaVar.f0();
            }
        }
        this.simpleActionBar.Y(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ca9 c = da9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !da9.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    public final void k0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((gic) arrayList.get(i2)).H instanceof ca9) {
                    ((ca9) ((gic) arrayList.get(i2)).H).c = i2;
                }
            }
            da9 f2 = da9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = io4.g(((ca9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new ns7((byte) 15));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((ca9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = io4.g(((ca9) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new eh2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rv7.H1);
        da9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rv7.H1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
