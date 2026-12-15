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
public final class w99 extends e implements kv7 {
    public static de f;
    public pjc a;
    public final ArrayList b;
    public fva c;
    public int d;
    public boolean e;

    public w99() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int a0(w99 w99Var) {
        return w99Var.currentAccount;
    }

    public static int b0(w99 w99Var) {
        return w99Var.currentAccount;
    }

    public static rxb c0(w99 w99Var) {
        return w99Var.resourceProvider;
    }

    public static void i0(Activity activity, int i, String str, z99 z99Var, rxb rxbVar, qmc qmcVar) {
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
        if (Q != null && (Q.getFragmentView() instanceof jwa) && ((jwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (z99Var == null && str == null) {
            i2 = 2131752634;
        } else {
            i2 = 2131752648;
        }
        String M0 = fi6.M0(i2, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        final s52 s52Var = new s52(activity, rxbVar);
        my6.d0(i).O(bm.G0(), true);
        s52Var.setTextSize(1, 18.0f);
        if (z99Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = z99Var.b;
        }
        s52Var.setText(str2);
        int i4 = vxb.d5;
        xyb.X(s52Var, i4, rxbVar);
        xyb.l(s52Var, 34, vxb.Gi, rxbVar);
        s52Var.setHintText(fi6.M0(2131752636, null));
        s52Var.setSingleLine(true);
        s52Var.setFocusable(true);
        xyb.F(s52Var, vxb.e6, vxb.f6, vxb.j7, rxbVar);
        s52Var.setImeOptions(6);
        s52Var.setBackgroundDrawable(null);
        s52Var.setPadding(0, 0, bm.M(42.0f), 0);
        s52Var.setFilters(new InputFilter[]{new aj6((byte) 1)});
        LinearLayout k = zu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        xyb.X(textView, i4, rxbVar);
        textView.setTextSize(1, 16.0f);
        if (z99Var == null && str == null) {
            i3 = 2131752635;
        } else {
            i3 = 2131752649;
        }
        textView.setText(fi6.M0(i3, null));
        frameLayout.addView(textView, x2f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        xyb.X(textView2, vxb.k7, rxbVar);
        zu2.p(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, x2f.e(-1, -2, 83));
        tv0 tv0Var = new tv0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new f49(tv0Var, (byte) 5)};
        s52Var.addTextChangedListener(new b00(textView2, runnableArr, false, (byte) 10));
        k.addView(frameLayout, x2f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(s52Var, x2f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(k);
        deVar.a = bm.M(292.0f);
        s52Var.setOnEditorActionListener(new t99(s52Var, i, z99Var, textView2, tv0Var, qmcVar, deVarArr, view));
        alertDialog$Builder2.j(fi6.M0(2131751313, null), new f66(s52Var, tv0Var, i, z99Var, textView2, qmcVar));
        alertDialog$Builder2.g(fi6.M0(2131752564, null), new fd8((byte) 20));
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
            deVar.P = new lc7(s52Var, (byte) 25);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new vi8(s52Var, (byte) 4));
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
        this.simpleActionBar.setTitle(fi6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 6));
        eva A = this.simpleActionBar.A();
        fva a = A.a(1, 2131232126);
        this.c = a;
        a.setContentDescription(fi6.M0(2131751294, null));
        A.a(2, 2131232118).setContentDescription(fi6.M0(2131751557, null));
        wa4 wa4Var = new wa4(context, null, (byte) 2);
        pjc pjcVar = new pjc(this, new jmc(this) {
            public final w99 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                w99 w99Var = this.b;
                switch (b) {
                    case 0:
                        w99Var.g0((ArrayList) obj, (kjc) obj2);
                        return;
                    default:
                        w99Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new r99(this), new r99(this));
        this.a = pjcVar;
        pjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        pjc pjcVar2 = this.a;
        pjcVar2.h3.r = false;
        pjcVar2.L1(new jmc(this) {
            public final w99 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                w99 w99Var = this.b;
                switch (b) {
                    case 0:
                        w99Var.g0((ArrayList) obj, (kjc) obj2);
                        return;
                    default:
                        w99Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        wa4Var.addView(this.a, x2f.c(-1.0f, -1));
        this.fragmentView = wa4Var;
        return wa4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pjc pjcVar;
        kjc kjcVar;
        if (i == ov7.H1 && (pjcVar = this.a) != null && (kjcVar = pjcVar.h3) != null) {
            kjcVar.O(true);
        }
    }

    public final void f0() {
        this.b.clear();
        bm.e0(this.a, new jn0((byte) 22));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void g0(ArrayList arrayList, kjc kjcVar) {
        String M0 = fi6.M0(2131752658, null);
        String M02 = fi6.M0(2131752645, null);
        zhc zhcVar = new zhc(2);
        zhcVar.m = M0;
        zhcVar.p = M02;
        zhcVar.n = "RestrictedEmoji";
        zhcVar.o = "📝";
        arrayList.add(zhcVar);
        kjcVar.V();
        aa9 f2 = aa9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((z99) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((z99) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ij7.s1(f2.a).n4.j2.f()) {
            zhc c = zhc.c(1, 2131232432, fi6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kjcVar.M();
        ArrayList arrayList3 = aa9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            z99 z99Var = (z99) obj;
            zhc zhcVar2 = new zhc(16);
            zhcVar2.H = z99Var;
            zhcVar2.N(this.b.contains(Integer.valueOf(z99Var.a)));
            arrayList.add(zhcVar2);
        }
        kjcVar.L();
        kjcVar.U();
        arrayList.add(zhc.E(fi6.M0(2131752656, null)));
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(zhc zhcVar, View view) {
        if (zhcVar.d == 1) {
            i0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new lc7(this, (byte) 24));
        } else if (zhcVar.a == 16 && (zhcVar.H instanceof z99)) {
            if (!this.b.isEmpty()) {
                j0(zhcVar, view);
                return;
            }
            z99 z99Var = (z99) zhcVar.H;
            if (!z99Var.g) {
                Bundle j = a37.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", z99Var.b);
                gw1 gw1Var = new gw1(j);
                gw1Var.Kb(z99Var.a);
                presentFragment(gw1Var);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(zhc zhcVar, View view) {
        boolean z;
        z99 z99Var = (z99) zhcVar.H;
        v99 v99Var = (v99) view;
        Integer valueOf = Integer.valueOf(z99Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = z99Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(z99Var.a));
        zhcVar.e = contains2;
        v99Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            yua yuaVar = this.simpleActionBar;
            if (isEmpty) {
                yuaVar.L();
            } else {
                yuaVar.f0();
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
            z99 c = aa9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !aa9.g(c.b)) {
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
                if (((zhc) arrayList.get(i2)).H instanceof z99) {
                    ((z99) ((zhc) arrayList.get(i2)).H).c = i2;
                }
            }
            aa9 f2 = aa9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = go4.g(((z99) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new ks7((byte) 15));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((z99) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = go4.g(((z99) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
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
        getNotificationCenter().b(this, ov7.H1);
        aa9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.H1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
