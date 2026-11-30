package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements b94, ap7, jk6, f4d {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public long S;
    public String T;
    public boolean U;
    public uu2 V;
    public String W;
    public hd X;
    public boolean Y;
    public boolean Z;
    public final c94 a;
    public final ej6 a0;
    public ru2 b;
    public doa b0;
    public o5b c;
    public String c0;
    public l99 d;
    public boolean d0;
    public lx6 e;
    public long e0;
    public a66 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public qu2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public doa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public wq4 s;
    public boolean w;
    public y81 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new c94(0, this, t43.h, 380L, 1.0f);
        this.phonebookRow = 0;
        this.w = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.T = null;
        this.U = true;
        this.Y = true;
        this.a0 = new ej6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 19);
    }

    public static vna Y(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    public static vna Z(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        l99 l99Var = this.d;
        if (l99Var != null && l99Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void a0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && pdc.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(ij.v(parentActivity, new mu2(this, (byte) 1)).a);
                return;
            }
            this.e0 = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            arrayList.add("android.permission.READ_CONTACTS");
            arrayList.add("android.permission.WRITE_CONTACTS");
            arrayList.add("android.permission.GET_ACCOUNTS");
            try {
                parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.p6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0() {
        o5b o5bVar = this.c;
        if (o5bVar != null) {
            o5bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    public final void c0() {
        wq4 wq4Var = this.s;
        if (wq4Var != null) {
            wq4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        ru2 ru2Var;
        boolean z;
        wq4 wq4Var = this.s;
        if (wq4Var != null && (ru2Var = this.b) != null) {
            if (this.w && !this.E && !ru2Var.J) {
                z = true;
            } else {
                z = false;
            }
            wq4Var.e(z, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l99 l99Var;
        if (i == ep7.N) {
            ru2 ru2Var = this.b;
            if (ru2Var != null) {
                if (!this.r) {
                    ru2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                r99 adapter = this.d.getAdapter();
                qu2 qu2Var = this.h;
                if (adapter == qu2Var) {
                    qu2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ce7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (l99Var = this.d) != null) {
                int childCount = l99Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof mdc) {
                        ((mdc) childAt).i(intValue);
                    }
                }
            }
            int i5 = ce7.s5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                gl.r(p1Var);
                gl.e3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = ep7.a0;
        int i7 = ep7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                ep7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new cv1(bundle), false);
            }
        } else if (i == i7 && !this.L) {
            removeSelfFromStack(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        boolean z;
        int i;
        ru2 ru2Var = this.b;
        if (ru2Var != null && ru2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        doa doaVar = this.b0;
        if (z) {
            i = 2131745454;
        } else {
            i = 2131745532;
        }
        doaVar.setSearchFieldHint(sc6.M0(i, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void f0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.T != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            e31.b0(this).t(sc6.M0(2131753093, null), null).j();
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = fd2.w(4, M0);
                        hd hdVar = alertDialog$Builder.a;
                        if (w) {
                            hdVar.S = sc6.M0(2131754454, null);
                            hdVar.U = sc6.M0(2131754453, null);
                            alertDialog$Builder.j(sc6.M0(2131754459, null), new w72(this, user, str));
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        } else {
                            hdVar.U = sc6.M0(2131752539, null);
                            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        }
                        showDialog(hdVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = sc6.M0(2131689472, null);
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                String b0 = sc6.b0(this.T, cec.r(user));
                if (!user.bot && this.O) {
                    b0 = me4.y(b0, "\n\n", sc6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    nrb.X(editTextBoldCursor, pqb.j5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(pqb.T(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new tu2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                hdVar2.U = b0;
                alertDialog$Builder2.j(sc6.M0(2131747550, null), new ou2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = gl.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = gl.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        uu2 uu2Var = this.V;
        if (uu2Var != null) {
            uu2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    public final void g0() {
        this.simpleActionBar.y();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            ej6 ej6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof mdc) {
                    mdc mdcVar = (mdc) childAt;
                    if (ej6Var.h(mdcVar.getDialogId()) >= 0) {
                        mdcVar.c(false, true);
                    }
                } else if (childAt instanceof hx8) {
                    hx8 hx8Var = (hx8) childAt;
                    if (ej6Var.h(hx8Var.getDialogId()) >= 0) {
                        hx8Var.A(false, true);
                    }
                }
                i++;
            } else {
                ej6Var.b();
                return;
            }
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new prb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        }
        arrayList.add(new prb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.d, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        arrayList.add(new prb(this.d, 262148, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.o6));
        wq4 wq4Var = this.s;
        if (wq4Var != null) {
            arrayList.add(new prb(wq4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.P9));
            arrayList.add(new prb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q9));
        }
        return arrayList;
    }

    public final void h0(int i) {
        boolean z;
        ce7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        ep7.f(this.currentAccount).k(ep7.S5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (i == 0) {
            return;
        }
        a0(false);
    }

    public final void i0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(View view, int i, int i2) {
        String str;
        r99 adapter = this.d.getAdapter();
        qu2 qu2Var = this.h;
        ej6 ej6Var = this.a0;
        if (adapter == qu2Var) {
            qu2Var.getClass();
            Object E = this.h.E(i2);
            if (!ej6Var.i() && (view instanceof hx8)) {
                hx8 hx8Var = (hx8) view;
                if (hx8Var.getUser() != null && hx8Var.getUser().contact) {
                    l0(hx8Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                qu2 qu2Var2 = this.h;
                int size = qu2Var2.d.size();
                int size2 = qu2Var2.I.size();
                cy9 cy9Var = qu2Var2.f;
                int size3 = cy9Var.e.size();
                int size4 = cy9Var.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().j4(arrayList, false);
                    rg7.a0(this.currentAccount).n1(arrayList, null, false, true);
                }
                if (this.J) {
                    f0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != pdc.h(this.currentAccount).e()) {
                        this.L = true;
                        h0a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new cv1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (ce7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    cn7 cn7Var = new cn7(this, getParentActivity());
                    cn7Var.I0(str2, true);
                    cn7Var.show();
                    return;
                }
                return;
            } else if (E instanceof rv2) {
                rv2 rv2Var = (rv2) E;
                ij.u(this, rv2Var.i, rv2Var.j, (String) rv2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof vv2)) {
                wq4 wq4Var = this.s;
                if (wq4Var != null) {
                    wq4Var.performClick();
                }
            } else if (!ej6Var.i() && (view instanceof mdc)) {
                l0((mdc) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (ce7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new ht5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new k91(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (ce7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                            return;
                        }
                        long j = this.S;
                        if (j == 0) {
                            j = this.R;
                        }
                        ?? eVar = new org.telegram.ui.ActionBar.e(null);
                        eVar.d = j;
                        presentFragment((org.telegram.ui.ActionBar.e) eVar);
                    }
                } else if (Q == 0) {
                    if (ce7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new pd5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (ce7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = ce7.e1();
                    boolean z = g11.a;
                    presentFragment(new u8(0));
                    e1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.J) {
                        f0(user2, true, null);
                    } else if (this.K) {
                        this.L = true;
                        h0a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new cv1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof rv2) {
                    ArrayList arrayList2 = ((rv2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = sc6.M0(2131748852, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        hdVar.S = sc6.M0(2131689472, null);
                        alertDialog$Builder.j(sc6.M0(2131747550, null), new w72(this, str, (byte) 11));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        showDialog(hdVar);
                    }
                }
            }
        }
    }

    public final void k0() {
        if (ce7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new cn7(this, getParentActivity()).show();
        }
    }

    public final void l0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof mdc;
        boolean z3 = true;
        ej6 ej6Var = this.a0;
        if (z2) {
            mdc mdcVar = (mdc) viewGroup;
            long dialogId = mdcVar.getDialogId();
            if (ej6Var.h(dialogId) >= 0) {
                ej6Var.l(dialogId);
                mdcVar.c(false, true);
            } else if (mdcVar.getCurrentObject() instanceof TLRPC.User) {
                ej6Var.k(dialogId, (TLRPC.User) mdcVar.getCurrentObject());
                mdcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof hx8) {
            hx8 hx8Var = (hx8) viewGroup;
            long dialogId2 = hx8Var.getDialogId();
            if (ej6Var.h(dialogId2) >= 0) {
                ej6Var.l(dialogId2);
                hx8Var.A(false, true);
            } else if (hx8Var.getUser() != null) {
                ej6Var.k(dialogId2, hx8Var.getUser());
                hx8Var.A(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.z()) {
            if (ej6Var.i()) {
                g0();
                return;
            }
        } else {
            if (z) {
                gl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.H(ej6Var.m(), false);
                this.simpleActionBar.L();
            }
            z3 = false;
        }
        this.simpleActionBar.H(ej6Var.m(), z3);
    }

    @Override
    public final void o(i5d i5dVar) {
        this.m0 = i5dVar.a.f(8).d;
        b0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.z()) {
            if (z) {
                g0();
                return false;
            }
        } else {
            vna vnaVar = this.simpleActionBar;
            if (vnaVar.L) {
                if (z) {
                    vnaVar.o(true);
                }
            } else {
                return super.onBackPressed(z);
            }
        }
        return false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        Activity parentActivity;
        super.onBecomeFullyVisible();
        if (this.d0 && (parentActivity = getParentActivity()) != null) {
            this.d0 = false;
            if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                if (parentActivity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                    hd hdVar = ij.v(parentActivity, new mu2(this, (byte) 0)).a;
                    this.X = hdVar;
                    showDialog(hdVar);
                    return;
                }
                a0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        hd hdVar = this.X;
        if (hdVar != null && dialog == hdVar && getParentActivity() != null && this.Y) {
            a0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        ep7.f(this.currentAccount).b(this, ep7.N);
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.a0);
        ep7.f(this.currentAccount).b(this, ep7.s);
        this.d0 = pdc.h(this.currentAccount).V;
        Bundle bundle = this.arguments;
        int i2 = 0;
        if (bundle != null) {
            this.F = bundle.getBoolean("onlyUsers", false);
            this.I = this.arguments.getBoolean("destroyAfterSelect", false);
            this.J = this.arguments.getBoolean("returnAsResult", false);
            this.K = this.arguments.getBoolean("createSecretChat", false);
            this.T = this.arguments.getString("selectAlertString");
            this.U = this.arguments.getBoolean("allowUsernameSearch", true);
            this.O = this.arguments.getBoolean("needForwardCount", true);
            this.N = this.arguments.getBoolean("allowBots", true);
            this.M = this.arguments.getBoolean("allowSelf", true);
            this.R = this.arguments.getLong("channelId", 0L);
            this.P = this.arguments.getBoolean("needFinishFragment", true);
            this.S = this.arguments.getLong("chat_id", 0L);
            this.Z = this.arguments.getBoolean("disableSections", false);
            this.Q = this.arguments.getBoolean("resetDelegate", false);
            this.G = this.arguments.getBoolean("needPhonebook", false);
            this.H = this.arguments.getBoolean("hasMainTabs", false);
        } else {
            this.G = true;
        }
        if (!this.K && !this.J) {
            this.r = kha.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.H) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.i0 = i;
        if (this.H) {
            i2 = gl.M(64.0f);
        }
        this.j0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.N);
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.a0);
        ep7.f(this.currentAccount).n(this, ep7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        eg0.g(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        c0();
        b0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.o(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        uv2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ce7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ru2 ru2Var = this.b;
        if (ru2Var != null) {
            ru2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                l99 l99Var = this.d;
                if (l99Var != null) {
                    l99Var.A1();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            ru2 ru2Var = this.b;
            ArrayList arrayList = ru2Var.O;
            ru2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((v36) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.B0(0);
            return;
        }
        lx6 lx6Var = this.e;
        lx6Var.b = 1;
        lx6Var.k(0, 0, false, false);
    }

    @Override
    public final void O() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
