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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y59 extends e implements ss7 {
    public static bf f;
    public pgf a;
    public final ArrayList b;
    public woa c;
    public int d;
    public boolean e;

    public y59() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int e0(y59 y59Var) {
        return y59Var.currentAccount;
    }

    public static int f0(y59 y59Var) {
        return y59Var.currentAccount;
    }

    public static wue i0(y59 y59Var) {
        return y59Var.resourceProvider;
    }

    public static int k0(y59 y59Var) {
        return y59Var.currentAccount;
    }

    public static void o0(Activity activity, int i, String str, b69 b69Var, wue wueVar, yjf yjfVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof cqa) && ((cqa) R.getFragmentView()).J() > pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        bf[] bfVarArr = new bf[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (b69Var == null && str == null) {
            i2 = 2131752602;
        } else {
            i2 = 2131752616;
        }
        String M0 = rf6.M0(i2, null);
        bf bfVar = alertDialog$Builder2.a;
        bfVar.V = M0;
        final q51 q51Var = new q51(activity, wueVar, (byte) 1);
        cw6.e0(i).P(pm.H0(), true);
        q51Var.setTextSize(1, 18.0f);
        if (b69Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = b69Var.b;
        }
        q51Var.setText(str2);
        int i4 = ave.d5;
        bwe.X(q51Var, i4, wueVar);
        bwe.l(q51Var, 34, ave.Gi, wueVar);
        q51Var.setHintText(rf6.M0(2131752604, null));
        q51Var.setSingleLine(true);
        q51Var.setFocusable(true);
        bwe.F(q51Var, ave.e6, ave.f6, ave.j7, wueVar);
        q51Var.setImeOptions(6);
        q51Var.setBackgroundDrawable(null);
        q51Var.setPadding(0, 0, pm.M(42.0f), 0);
        q51Var.setFilters(new InputFilter[]{new mg6((byte) 1)});
        LinearLayout n = of4.n(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        bwe.X(textView, i4, wueVar);
        textView.setTextSize(1, 16.0f);
        if (b69Var == null && str == null) {
            i3 = 2131752603;
        } else {
            i3 = 2131752617;
        }
        textView.setText(rf6.M0(i3, null));
        frameLayout.addView(textView, g2i.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        bwe.X(textView2, ave.k7, wueVar);
        os2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, g2i.e(-1, -2, 83));
        qv0 qv0Var = new qv0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new nv8(qv0Var, (byte) 13)};
        q51Var.addTextChangedListener(new m00(textView2, runnableArr, false, (byte) 10));
        n.addView(frameLayout, g2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        n.addView(q51Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(n);
        bfVar.a = pm.M(292.0f);
        q51Var.setOnEditorActionListener(new v59(q51Var, i, b69Var, textView2, qv0Var, yjfVar, bfVarArr, view));
        alertDialog$Builder2.j(rf6.M0(2131751277, null), new o36(q51Var, qv0Var, i, b69Var, textView2, yjfVar));
        alertDialog$Builder2.g(rf6.M0(2131752532, null), new h58((byte) 24));
        if (z) {
            f = bfVar;
            r10 = 0;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new o51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    q51 q51Var2 = q51Var;
                    switch (b) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            bfVar.S = new i87(q51Var, (byte) 26);
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new of8(q51Var, (byte) 4));
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    q51 q51Var2 = q51Var;
                    switch (b) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            return;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bfVarArr[r10].n0 = r10;
        q51Var.setSelection(q51Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setTitle(rf6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 11));
        voa B = this.simpleActionBar.B();
        woa a = B.a(1, 2131232131);
        this.c = a;
        a.setContentDescription(rf6.M0(2131751258, null));
        B.a(2, 2131232123).setContentDescription(rf6.M0(2131751521, null));
        pt0 pt0Var = new pt0(context, null, (byte) 3);
        pgf pgfVar = new pgf(this, new rjf(this) {
            public final y59 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                y59 y59Var = this.b;
                switch (b) {
                    case 0:
                        y59Var.m0((ArrayList) obj, (kgf) obj2);
                        return;
                    default:
                        y59Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new t59(this), new t59(this));
        this.a = pgfVar;
        pgfVar.z1();
        this.a.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.a;
        pgfVar2.j3.r = false;
        pgfVar2.N1(new rjf(this) {
            public final y59 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                y59 y59Var = this.b;
                switch (b) {
                    case 0:
                        y59Var.m0((ArrayList) obj, (kgf) obj2);
                        return;
                    default:
                        y59Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        pt0Var.addView(this.a, g2i.c(-1.0f, -1));
        this.fragmentView = pt0Var;
        return pt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pgf pgfVar;
        kgf kgfVar;
        if (i == ws7.H1 && (pgfVar = this.a) != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(true);
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        this.b.clear();
        pm.e0(this.a, new un0((byte) 23));
        this.simpleActionBar.L();
        this.a.I1(false);
    }

    public final void m0(ArrayList arrayList, kgf kgfVar) {
        String M0 = rf6.M0(2131752626, null);
        String M02 = rf6.M0(2131752613, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.p = M02;
        affVar.n = "RestrictedEmoji";
        affVar.o = "📝";
        arrayList.add(affVar);
        kgfVar.V();
        c69 f2 = c69.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((b69) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((b69) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < gg7.w1(f2.a).r4.s2.f()) {
            aff c = aff.c(1, 2131232437, rf6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kgfVar.M();
        ArrayList arrayList3 = c69.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            b69 b69Var = (b69) obj;
            aff affVar2 = new aff(16);
            affVar2.H = b69Var;
            affVar2.N(this.b.contains(Integer.valueOf(b69Var.a)));
            arrayList.add(affVar2);
        }
        kgfVar.L();
        kgfVar.U();
        arrayList.add(aff.E(rf6.M0(2131752624, null)));
    }

    public final void n0(aff affVar, View view) {
        if (affVar.d == 1) {
            o0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new i87(this, (byte) 25));
        } else if (affVar.a == 16 && (affVar.H instanceof b69)) {
            if (!this.b.isEmpty()) {
                p0(affVar, view);
                return;
            }
            b69 b69Var = (b69) affVar.H;
            if (!b69Var.g) {
                Bundle h = dd8.h(5, "chatMode");
                h.putLong("user_id", getUserConfig().e());
                h.putString("quick_reply", b69Var.b);
                wu1 wu1Var = new wu1(h);
                wu1Var.Zb(b69Var.a);
                presentFragment(wu1Var);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.H1);
        c69.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.H1);
        super.onFragmentDestroy();
    }

    public final void p0(aff affVar, View view) {
        boolean z;
        b69 b69Var = (b69) affVar.H;
        x59 x59Var = (x59) view;
        Integer valueOf = Integer.valueOf(b69Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = b69Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(b69Var.a));
        affVar.e = contains2;
        x59Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            poa poaVar = this.simpleActionBar;
            if (isEmpty) {
                poaVar.L();
            } else {
                poaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            b69 c = c69.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !c69.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Z(z, true);
        }
    }

    public final void q0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((aff) arrayList.get(i2)).H instanceof b69) {
                    ((b69) ((aff) arrayList.get(i2)).H).c = i2;
                }
            }
            c69 f2 = c69.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = zo6.h(((b69) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new eh7((byte) 22));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((b69) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = zo6.h(((b69) arrayList2.get(i5)).a, i5, 1, tLMethod.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tLMethod, new mf1((byte) 7));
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
