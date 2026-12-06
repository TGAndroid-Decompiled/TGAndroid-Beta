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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements wa4, ut7, vn6, w9d {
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
    public nw2 V;
    public String W;
    public wd X;
    public boolean Y;
    public boolean Z;
    public final xa4 a;
    public final qm6 a0;
    public kw2 b;
    public hta b0;
    public pab c;
    public String c0;
    public ce9 d;
    public boolean d0;
    public v07 e;
    public long e0;
    public l96 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public jw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public hta n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public ct4 s;
    public boolean w;
    public ca1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new xa4(0, this, n63.h, 380L, 1.0f);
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
        this.a0 = new qm6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static ata a0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        ce9 ce9Var = this.d;
        if (ce9Var != null && ce9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.p6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && uic.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(xj.v(parentActivity, new ew2(this, (byte) 1)).a);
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
                if4.g(e, true);
            }
        }
    }

    public final void c0() {
        pab pabVar = this.c;
        if (pabVar != null) {
            pabVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        ct4 ct4Var = this.s;
        if (ct4Var != null) {
            ct4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ce9 ce9Var;
        if (i == yt7.N) {
            kw2 kw2Var = this.b;
            if (kw2Var != null) {
                if (!this.r) {
                    kw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                ie9 adapter = this.d.getAdapter();
                jw2 jw2Var = this.h;
                if (adapter == jw2Var) {
                    jw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = qh7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ce9Var = this.d) != null) {
                int childCount = ce9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof ric) {
                        ((ric) childAt).i(intValue);
                    }
                }
            }
            int i5 = qh7.w5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                ul.r(p1Var);
                ul.f3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = yt7.c0;
        int i7 = yt7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                yt7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new gw1(bundle), false);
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
        kw2 kw2Var;
        boolean z;
        ct4 ct4Var = this.s;
        if (ct4Var != null && (kw2Var = this.b) != null) {
            if (this.w && !this.E && !kw2Var.J) {
                z = true;
            } else {
                z = false;
            }
            ct4Var.e(z, true);
        }
    }

    public final void f0() {
        boolean z;
        int i;
        kw2 kw2Var = this.b;
        if (kw2Var != null && kw2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        hta htaVar = this.b0;
        if (z) {
            i = 2131745407;
        } else {
            i = 2131745485;
        }
        htaVar.setSearchFieldHint(fg6.M0(i, null));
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
                            h41.b0(this).t(fg6.M0(2131753094, null), null).j();
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = se2.w(4, M0);
                        wd wdVar = alertDialog$Builder.a;
                        if (w) {
                            wdVar.S = fg6.M0(2131754454, null);
                            wdVar.U = fg6.M0(2131754453, null);
                            alertDialog$Builder.j(fg6.M0(2131754459, null), new j92(this, user, str));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        } else {
                            wdVar.U = fg6.M0(2131752540, null);
                            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        }
                        showDialog(wdVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fg6.M0(2131689472, null);
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.S = M02;
                String b0 = fg6.b0(this.T, ijc.r(user));
                if (!user.bot && this.O) {
                    b0 = xg4.y(b0, "\n\n", fg6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    qwb.X(editTextBoldCursor, svb.j5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(svb.T(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new mw2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                wdVar2.U = b0;
                alertDialog$Builder2.j(fg6.M0(2131747506, null), new gw2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = ul.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = ul.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        nw2 nw2Var = this.V;
        if (nw2Var != null) {
            nw2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new swb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        }
        arrayList.add(new swb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.d, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        arrayList.add(new swb(this.d, 262148, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.o6));
        ct4 ct4Var = this.s;
        if (ct4Var != null) {
            arrayList.add(new swb(ct4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.P9));
            arrayList.add(new swb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            qm6 qm6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof ric) {
                    ric ricVar = (ric) childAt;
                    if (qm6Var.h(ricVar.getDialogId()) >= 0) {
                        ricVar.c(false, true);
                    }
                } else if (childAt instanceof c29) {
                    c29 c29Var = (c29) childAt;
                    if (qm6Var.h(c29Var.getDialogId()) >= 0) {
                        c29Var.x(false, true);
                    }
                }
                i++;
            } else {
                qm6Var.b();
                return;
            }
        }
    }

    public final void i0(int i) {
        boolean z;
        qh7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        yt7.f(this.currentAccount).k(yt7.U5, new Object[0]);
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
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", nx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        String str;
        ie9 adapter = this.d.getAdapter();
        jw2 jw2Var = this.h;
        qm6 qm6Var = this.a0;
        if (adapter == jw2Var) {
            jw2Var.getClass();
            Object E = this.h.E(i2);
            if (!qm6Var.i() && (view instanceof c29)) {
                c29 c29Var = (c29) view;
                if (c29Var.getUser() != null && c29Var.getUser().contact) {
                    m0(c29Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                jw2 jw2Var2 = this.h;
                int size = jw2Var2.d.size();
                int size2 = jw2Var2.I.size();
                u2a u2aVar = jw2Var2.f;
                int size3 = u2aVar.e.size();
                int size4 = u2aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().k4(arrayList, false);
                    gk7.a0(this.currentAccount).o1(arrayList, null, false, true);
                }
                if (this.J) {
                    g0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != uic.h(this.currentAccount).e()) {
                        this.L = true;
                        z4a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new gw1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (qh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    kq7 kq7Var = new kq7(this, getParentActivity());
                    kq7Var.C0(str2, true);
                    kq7Var.show();
                    return;
                }
                return;
            } else if (E instanceof kx2) {
                kx2 kx2Var = (kx2) E;
                xj.u(this, kx2Var.i, kx2Var.j, (String) kx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof ox2)) {
                ct4 ct4Var = this.s;
                if (ct4Var != null) {
                    ct4Var.performClick();
                }
            } else if (!qm6Var.i() && (view instanceof ric)) {
                m0((ric) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (qh7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new rw5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new oa1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (qh7.s1(this.currentAccount).x2()) {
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
                    if (qh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new ah5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (qh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = qh7.e1();
                    boolean z = j21.a;
                    presentFragment(new w8(0));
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
                        z4a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new gw1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof kx2) {
                    ArrayList arrayList2 = ((kx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fg6.M0(2131748853, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.U = M0;
                        wdVar.S = fg6.M0(2131689472, null);
                        alertDialog$Builder.j(fg6.M0(2131747506, null), new j92(this, str, (byte) 11));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        showDialog(wdVar);
                    }
                }
            }
        }
    }

    public final void l0() {
        if (qh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new kq7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof ric;
        boolean z3 = true;
        qm6 qm6Var = this.a0;
        if (z2) {
            ric ricVar = (ric) viewGroup;
            long dialogId = ricVar.getDialogId();
            if (qm6Var.h(dialogId) >= 0) {
                qm6Var.l(dialogId);
                ricVar.c(false, true);
            } else if (ricVar.getCurrentObject() instanceof TLRPC.User) {
                qm6Var.k(dialogId, (TLRPC.User) ricVar.getCurrentObject());
                ricVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof c29) {
            c29 c29Var = (c29) viewGroup;
            long dialogId2 = c29Var.getDialogId();
            if (qm6Var.h(dialogId2) >= 0) {
                qm6Var.l(dialogId2);
                c29Var.x(false, true);
            } else if (c29Var.getUser() != null) {
                qm6Var.k(dialogId2, c29Var.getUser());
                c29Var.x(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (qm6Var.i()) {
                h0();
                return;
            }
        } else {
            if (z) {
                ul.v1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(qm6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        }
        this.simpleActionBar.Z(qm6Var.m(), z3);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                h0();
                return false;
            }
        } else {
            ata ataVar = this.simpleActionBar;
            if (ataVar.N) {
                if (z) {
                    ataVar.x(true);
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
                    wd wdVar = xj.v(parentActivity, new ew2(this, (byte) 0)).a;
                    this.X = wdVar;
                    showDialog(wdVar);
                    return;
                }
                b0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        wd wdVar = this.X;
        if (wdVar != null && dialog == wdVar && getParentActivity() != null && this.Y) {
            b0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        yt7.f(this.currentAccount).b(this, yt7.N);
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.c0);
        yt7.f(this.currentAccount).b(this, yt7.s);
        this.d0 = uic.h(this.currentAccount).V;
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
            this.r = fma.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.H) {
            i = ul.M(72.0f);
        } else {
            i = 0;
        }
        this.i0 = i;
        if (this.H) {
            i2 = ul.M(64.0f);
        }
        this.j0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.N);
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.c0);
        yt7.f(this.currentAccount).n(this, yt7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        hh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.x(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        nx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = qh7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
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
        kw2 kw2Var = this.b;
        if (kw2Var != null) {
            kw2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ce9 ce9Var = this.d;
                if (ce9Var != null) {
                    ce9Var.E1();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        } catch (Exception e2) {
            if4.g(e2, true);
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
    public final void p(zad zadVar) {
        this.m0 = zadVar.a.f(8).d;
        c0();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            kw2 kw2Var = this.b;
            ArrayList arrayList = kw2Var.O;
            kw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((f76) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        v07 v07Var = this.e;
        v07Var.b = 1;
        v07Var.o(0, 0, false, false);
    }

    @Override
    public final void G() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void J(float f, int i) {
    }
}
