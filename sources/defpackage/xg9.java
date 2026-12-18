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
public final class xg9 extends e implements r18 {
    public static ee f;
    public qsc a;
    public final ArrayList b;
    public g3b c;
    public int d;
    public boolean e;

    public xg9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int g0(xg9 xg9Var) {
        return xg9Var.currentAccount;
    }

    public static int h0(xg9 xg9Var) {
        return xg9Var.currentAccount;
    }

    public static f6c i0(xg9 xg9Var) {
        return xg9Var.resourceProvider;
    }

    public static void o0(Activity activity, int i, String str, ah9 ah9Var, f6c f6cVar, yvc yvcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = cm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof l4b) && ((l4b) Q.getFragmentView()).J() > cm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ee[] eeVarArr = new ee[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (ah9Var == null && str == null) {
            i2 = 2131752634;
        } else {
            i2 = 2131752648;
        }
        String M0 = on6.M0(i2, null);
        ee eeVar = alertDialog$Builder2.a;
        eeVar.V = M0;
        final u62 u62Var = new u62(activity, f6cVar);
        l47.d0(i).O(cm.G0(), true);
        u62Var.setTextSize(1, 18.0f);
        if (ah9Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = ah9Var.b;
        }
        u62Var.setText(str2);
        int i4 = j6c.d5;
        m7c.X(u62Var, i4, f6cVar);
        m7c.l(u62Var, 34, j6c.Gi, f6cVar);
        u62Var.setHintText(on6.M0(2131752636, null));
        u62Var.setSingleLine(true);
        u62Var.setFocusable(true);
        m7c.F(u62Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        u62Var.setImeOptions(6);
        u62Var.setBackgroundDrawable(null);
        u62Var.setPadding(0, 0, cm.M(42.0f), 0);
        u62Var.setFilters(new InputFilter[]{new ko6((byte) 1)});
        LinearLayout m = nk4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        m7c.X(textView, i4, f6cVar);
        textView.setTextSize(1, 16.0f);
        if (ah9Var == null && str == null) {
            i3 = 2131752635;
        } else {
            i3 = 2131752649;
        }
        textView.setText(on6.M0(i3, null));
        frameLayout.addView(textView, zdf.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        m7c.X(textView2, j6c.k7, f6cVar);
        xv2.q(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, zdf.e(-1, -2, 83));
        hw0 hw0Var = new hw0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new bb9(hw0Var, (byte) 6)};
        u62Var.addTextChangedListener(new h00(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, zdf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(u62Var, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        eeVar.a = cm.M(292.0f);
        u62Var.setOnEditorActionListener(new ug9(u62Var, i, ah9Var, textView2, hw0Var, yvcVar, eeVarArr, view));
        alertDialog$Builder2.j(on6.M0(2131751313, null), new pb6(u62Var, hw0Var, i, ah9Var, textView2, yvcVar));
        alertDialog$Builder2.g(on6.M0(2131752564, null), new ce8((byte) 25));
        if (z) {
            f = eeVar;
            r10 = 0;
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new i61(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    u62 u62Var2 = u62Var;
                    switch (b) {
                        case 0:
                            u62Var2.requestFocus();
                            cm.H3(u62Var2);
                            return;
                        default:
                            u62Var2.requestFocus();
                            cm.H3(u62Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            eeVar.S = new hi7(u62Var, (byte) 25);
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new rp8(u62Var, (byte) 4));
            eeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    u62 u62Var2 = u62Var;
                    switch (b) {
                        case 0:
                            u62Var2.requestFocus();
                            cm.H3(u62Var2);
                            return;
                        default:
                            u62Var2.requestFocus();
                            cm.H3(u62Var2);
                            return;
                    }
                }
            });
            eeVarArr[0].show();
        }
        eeVarArr[r10].n0 = r10;
        u62Var.setSelection(u62Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setTitle(on6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 7));
        f3b z = this.simpleActionBar.z();
        g3b a = z.a(1, 2131232130);
        this.c = a;
        a.setContentDescription(on6.M0(2131751294, null));
        z.a(2, 2131232122).setContentDescription(on6.M0(2131751557, null));
        je4 je4Var = new je4(context, null, (byte) 2);
        qsc qscVar = new qsc(this, new rvc(this) {
            public final xg9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                xg9 xg9Var = this.b;
                switch (b) {
                    case 0:
                        xg9Var.m0((ArrayList) obj, (ksc) obj2);
                        return;
                    default:
                        xg9Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new sg9(this), new sg9(this));
        this.a = qscVar;
        qscVar.y1();
        this.a.setSectionsDrawBackground(true);
        qsc qscVar2 = this.a;
        qscVar2.k3.r = false;
        qscVar2.L1(new rvc(this) {
            public final xg9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                xg9 xg9Var = this.b;
                switch (b) {
                    case 0:
                        xg9Var.m0((ArrayList) obj, (ksc) obj2);
                        return;
                    default:
                        xg9Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        je4Var.addView(this.a, zdf.c(-1.0f, -1));
        this.fragmentView = je4Var;
        return je4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qsc qscVar;
        ksc kscVar;
        if (i == v18.H1 && (qscVar = this.a) != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        this.b.clear();
        cm.e0(this.a, new ao0((byte) 22));
        this.simpleActionBar.J();
        this.a.G1(false);
    }

    public final void m0(ArrayList arrayList, ksc kscVar) {
        String M0 = on6.M0(2131752658, null);
        String M02 = on6.M0(2131752645, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.p = M02;
        zqcVar.n = "RestrictedEmoji";
        zqcVar.o = "📝";
        arrayList.add(zqcVar);
        kscVar.V();
        bh9 f2 = bh9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((ah9) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((ah9) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ep7.s1(f2.a).q4.k2.f()) {
            zqc c = zqc.c(1, 2131232436, on6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kscVar.M();
        ArrayList arrayList3 = bh9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ah9 ah9Var = (ah9) obj;
            zqc zqcVar2 = new zqc(16);
            zqcVar2.H = ah9Var;
            zqcVar2.N(this.b.contains(Integer.valueOf(ah9Var.a)));
            arrayList.add(zqcVar2);
        }
        kscVar.L();
        kscVar.U();
        arrayList.add(zqc.E(on6.M0(2131752656, null)));
    }

    public final void n0(zqc zqcVar, View view) {
        if (zqcVar.d == 1) {
            o0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new hi7(this, (byte) 24));
        } else if (zqcVar.a == 16 && (zqcVar.H instanceof ah9)) {
            if (!this.b.isEmpty()) {
                p0(zqcVar, view);
                return;
            }
            ah9 ah9Var = (ah9) zqcVar.H;
            if (!ah9Var.g) {
                Bundle j = le9.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", ah9Var.b);
                zw1 zw1Var = new zw1(j);
                zw1Var.Sb(ah9Var.a);
                presentFragment(zw1Var);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.H1);
        bh9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.H1);
        super.onFragmentDestroy();
    }

    public final void p0(zqc zqcVar, View view) {
        boolean z;
        ah9 ah9Var = (ah9) zqcVar.H;
        wg9 wg9Var = (wg9) view;
        Integer valueOf = Integer.valueOf(ah9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = ah9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(ah9Var.a));
        zqcVar.e = contains2;
        wg9Var.d.a(contains2, true);
        if (this.simpleActionBar.K() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            z2b z2bVar = this.simpleActionBar;
            if (isEmpty) {
                z2bVar.J();
            } else {
                z2bVar.e0();
            }
        }
        this.simpleActionBar.X(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ah9 c = bh9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !bh9.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    public final void q0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((zqc) arrayList.get(i2)).H instanceof ah9) {
                    ((ah9) ((zqc) arrayList.get(i2)).H).c = i2;
                }
            }
            bh9 f2 = bh9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = ny6.e(((ah9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new ku7((byte) 16));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((ah9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = ny6.e(((ah9) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new hi2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
