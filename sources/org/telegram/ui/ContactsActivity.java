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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements d94, hq7, nl6, x5d {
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
    public wu2 V;
    public String W;
    public id X;
    public boolean Y;
    public boolean Z;
    public final e94 a;
    public final ik6 a0;
    public tu2 b;
    public kpa b0;
    public u6b c;
    public String c0;
    public ra9 d;
    public boolean d0;
    public my6 e;
    public long e0;
    public e76 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public su2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public kpa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public br4 s;
    public boolean w;
    public y81 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new e94(0, this, v43.h, 380L, 1.0f);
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
        this.a0 = new ik6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 19);
    }

    public static cpa Z(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    public static cpa a0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            tu2 tu2Var = this.b;
            ArrayList arrayList = tu2Var.O;
            tu2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((y46) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final View Q() {
        return this.fragmentView;
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        ra9 ra9Var = this.d;
        if (ra9Var != null && ra9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.p6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && wec.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(jj.v(parentActivity, new nu2(this, (byte) 1)).a);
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
                ed4.g(e, true);
            }
        }
    }

    public final void c0() {
        u6b u6bVar = this.c;
        if (u6bVar != null) {
            u6bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        br4 br4Var = this.s;
        if (br4Var != null) {
            br4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ra9 ra9Var;
        if (i == lq7.N) {
            tu2 tu2Var = this.b;
            if (tu2Var != null) {
                if (!this.r) {
                    tu2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                xa9 adapter = this.d.getAdapter();
                su2 su2Var = this.h;
                if (adapter == su2Var) {
                    su2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ef7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ra9Var = this.d) != null) {
                int childCount = ra9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof tec) {
                        ((tec) childAt).i(intValue);
                    }
                }
            }
            int i5 = ef7.s5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                hl.r(p1Var);
                hl.e3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = lq7.a0;
        int i7 = lq7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                lq7.f(this.currentAccount).k(i7, new Object[0]);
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
        tu2 tu2Var;
        boolean z;
        br4 br4Var = this.s;
        if (br4Var != null && (tu2Var = this.b) != null) {
            if (this.w && !this.E && !tu2Var.J) {
                z = true;
            } else {
                z = false;
            }
            br4Var.e(z, true);
        }
    }

    public final void f0() {
        boolean z;
        int i;
        tu2 tu2Var = this.b;
        if (tu2Var != null && tu2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        kpa kpaVar = this.b0;
        if (z) {
            i = 2131745454;
        } else {
            i = 2131745532;
        }
        kpaVar.setSearchFieldHint(xd6.M0(i, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.T != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            e31.b0(this).t(xd6.M0(2131753093, null), null).j();
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = gd2.w(4, M0);
                        id idVar = alertDialog$Builder.a;
                        if (w) {
                            idVar.S = xd6.M0(2131754454, null);
                            idVar.U = xd6.M0(2131754453, null);
                            alertDialog$Builder.j(xd6.M0(2131754459, null), new x72(this, user, str));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        } else {
                            idVar.U = xd6.M0(2131752539, null);
                            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        }
                        showDialog(idVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = xd6.M0(2131689472, null);
                id idVar2 = alertDialog$Builder2.a;
                idVar2.S = M02;
                String b0 = xd6.b0(this.T, jfc.r(user));
                if (!user.bot && this.O) {
                    b0 = uv6.o(b0, "\n\n", xd6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    vsb.X(editTextBoldCursor, xrb.j5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(xrb.T(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new vu2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                idVar2.U = b0;
                alertDialog$Builder2.j(xd6.M0(2131747550, null), new pu2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                showDialog(idVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = hl.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = hl.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        wu2 wu2Var = this.V;
        if (wu2Var != null) {
            wu2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new xsb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        }
        arrayList.add(new xsb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.d, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        arrayList.add(new xsb(this.d, 262148, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.o6));
        br4 br4Var = this.s;
        if (br4Var != null) {
            arrayList.add(new xsb(br4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.P9));
            arrayList.add(new xsb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.x();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            ik6 ik6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof tec) {
                    tec tecVar = (tec) childAt;
                    if (ik6Var.h(tecVar.getDialogId()) >= 0) {
                        tecVar.c(false, true);
                    }
                } else if (childAt instanceof qy8) {
                    qy8 qy8Var = (qy8) childAt;
                    if (ik6Var.h(qy8Var.getDialogId()) >= 0) {
                        qy8Var.y(false, true);
                    }
                }
                i++;
            } else {
                ik6Var.b();
                return;
            }
        }
    }

    public final void i0(int i) {
        boolean z;
        ef7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        lq7.f(this.currentAccount).k(lq7.S5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (i == 0) {
            return;
        }
        b0(false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final j15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", wv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        String str;
        xa9 adapter = this.d.getAdapter();
        su2 su2Var = this.h;
        ik6 ik6Var = this.a0;
        if (adapter == su2Var) {
            su2Var.getClass();
            Object E = this.h.E(i2);
            if (!ik6Var.i() && (view instanceof qy8)) {
                qy8 qy8Var = (qy8) view;
                if (qy8Var.getUser() != null && qy8Var.getUser().contact) {
                    m0(qy8Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                su2 su2Var2 = this.h;
                int size = su2Var2.d.size();
                int size2 = su2Var2.I.size();
                jz9 jz9Var = su2Var2.f;
                int size3 = jz9Var.e.size();
                int size4 = jz9Var.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().j4(arrayList, false);
                    uh7.a0(this.currentAccount).n1(arrayList, null, false, true);
                }
                if (this.J) {
                    g0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != wec.h(this.currentAccount).e()) {
                        this.L = true;
                        o1a.i(this.currentAccount).A(getParentActivity(), user);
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
                    if (ef7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    eo7 eo7Var = new eo7(this, getParentActivity());
                    eo7Var.I0(str2, true);
                    eo7Var.show();
                    return;
                }
                return;
            } else if (E instanceof tv2) {
                tv2 tv2Var = (tv2) E;
                jj.u(this, tv2Var.i, tv2Var.j, (String) tv2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof xv2)) {
                br4 br4Var = this.s;
                if (br4Var != null) {
                    br4Var.performClick();
                }
            } else if (!ik6Var.i() && (view instanceof tec)) {
                m0((tec) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (ef7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new ku5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new k91(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (ef7.s1(this.currentAccount).x2()) {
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
                    if (ef7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new te5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (ef7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = ef7.e1();
                    boolean z = g11.a;
                    presentFragment(new u8(0));
                    e1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.J) {
                        g0(user2, true, null);
                    } else if (this.K) {
                        this.L = true;
                        o1a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new cv1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof tv2) {
                    ArrayList arrayList2 = ((tv2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = xd6.M0(2131748852, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.U = M0;
                        idVar.S = xd6.M0(2131689472, null);
                        alertDialog$Builder.j(xd6.M0(2131747550, null), new x72(this, str, (byte) 11));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        showDialog(idVar);
                    }
                }
            }
        }
    }

    public final void l0() {
        if (ef7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new eo7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof tec;
        boolean z3 = true;
        ik6 ik6Var = this.a0;
        if (z2) {
            tec tecVar = (tec) viewGroup;
            long dialogId = tecVar.getDialogId();
            if (ik6Var.h(dialogId) >= 0) {
                ik6Var.l(dialogId);
                tecVar.c(false, true);
            } else if (tecVar.getCurrentObject() instanceof TLRPC.User) {
                ik6Var.k(dialogId, (TLRPC.User) tecVar.getCurrentObject());
                tecVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof qy8) {
            qy8 qy8Var = (qy8) viewGroup;
            long dialogId2 = qy8Var.getDialogId();
            if (ik6Var.h(dialogId2) >= 0) {
                ik6Var.l(dialogId2);
                qy8Var.y(false, true);
            } else if (qy8Var.getUser() != null) {
                ik6Var.k(dialogId2, qy8Var.getUser());
                qy8Var.y(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.y()) {
            if (ik6Var.i()) {
                h0();
                return;
            }
        } else {
            if (z) {
                hl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.H(ik6Var.m(), false);
                this.simpleActionBar.L();
            }
            z3 = false;
        }
        this.simpleActionBar.H(ik6Var.m(), z3);
    }

    @Override
    public final void o(a7d a7dVar) {
        this.m0 = a7dVar.a.f(8).d;
        c0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.y()) {
            if (z) {
                h0();
                return false;
            }
        } else {
            cpa cpaVar = this.simpleActionBar;
            if (cpaVar.L) {
                if (z) {
                    cpaVar.o(true);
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
                    id idVar = jj.v(parentActivity, new nu2(this, (byte) 0)).a;
                    this.X = idVar;
                    showDialog(idVar);
                    return;
                }
                b0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        id idVar = this.X;
        if (idVar != null && dialog == idVar && getParentActivity() != null && this.Y) {
            b0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        lq7.f(this.currentAccount).b(this, lq7.N);
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.a0);
        lq7.f(this.currentAccount).b(this, lq7.s);
        this.d0 = wec.h(this.currentAccount).V;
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
            this.r = qia.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.H) {
            i = hl.M(72.0f);
        } else {
            i = 0;
        }
        this.i0 = i;
        if (this.H) {
            i2 = hl.M(64.0f);
        }
        this.j0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.N);
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.a0);
        lq7.f(this.currentAccount).n(this, lq7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        eg0.g(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.o(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        wv2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ef7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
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
        tu2 tu2Var = this.b;
        if (tu2Var != null) {
            tu2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ra9 ra9Var = this.d;
                if (ra9Var != null) {
                    ra9Var.A1();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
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
    public final void u() {
        if (this.f.K0() < 15) {
            this.d.B0(0);
            return;
        }
        my6 my6Var = this.e;
        my6Var.b = 1;
        my6Var.k(0, 0, false, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final j15 z() {
        return getBaseSimpleGlass().d();
    }

    @Override
    public final void O() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void X(float f, int i) {
    }
}
