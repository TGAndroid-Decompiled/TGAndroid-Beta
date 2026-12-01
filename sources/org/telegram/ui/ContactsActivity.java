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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements y94, gr7, km6, y6d {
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
    public pv2 V;
    public String W;
    public hd X;
    public boolean Y;
    public boolean Z;
    public final z94 a;
    public final fl6 a0;
    public mv2 b;
    public oqa b0;
    public w7b c;
    public String c0;
    public qb9 d;
    public boolean d0;
    public kz6 e;
    public long e0;
    public a86 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public lv2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public oqa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public xr4 s;
    public boolean w;
    public k91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new z94(0, this, q53.h, 380L, 1.0f);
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
        this.a0 = new fl6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static hqa Z(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    public static hqa a0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final g25 A() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View R() {
        return this.fragmentView;
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        qb9 qb9Var = this.d;
        if (qb9Var != null && qb9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.Z8));
        hashSet.add(Integer.valueOf(zsb.X8));
        hashSet.add(Integer.valueOf(zsb.p6));
        hashSet.add(Integer.valueOf(zsb.A6));
        hashSet.add(Integer.valueOf(zsb.z9));
        hashSet.add(Integer.valueOf(zsb.A9));
        hashSet.add(Integer.valueOf(zsb.e7));
        hashSet.add(Integer.valueOf(zsb.f7));
        hashSet.add(Integer.valueOf(zsb.m6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.y6));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && yfc.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(ij.v(parentActivity, new gv2(this, (byte) 1)).a);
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
                zd4.g(e, true);
            }
        }
    }

    public final void c0() {
        w7b w7bVar = this.c;
        if (w7bVar != null) {
            w7bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        xr4 xr4Var = this.s;
        if (xr4Var != null) {
            xr4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qb9 qb9Var;
        if (i == kr7.N) {
            mv2 mv2Var = this.b;
            if (mv2Var != null) {
                if (!this.r) {
                    mv2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                yb9 adapter = this.d.getAdapter();
                lv2 lv2Var = this.h;
                if (adapter == lv2Var) {
                    lv2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = fg7.s5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (qb9Var = this.d) != null) {
                int childCount = qb9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof vfc) {
                        ((vfc) childAt).i(intValue);
                    }
                }
            }
            int i5 = fg7.s5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                gl.r(p1Var);
                gl.e3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = kr7.a0;
        int i7 = kr7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                kr7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new ov1(bundle), false);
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
        mv2 mv2Var;
        boolean z;
        xr4 xr4Var = this.s;
        if (xr4Var != null && (mv2Var = this.b) != null) {
            if (this.w && !this.E && !mv2Var.J) {
                z = true;
            } else {
                z = false;
            }
            xr4Var.e(z, true);
        }
    }

    public final void f0() {
        boolean z;
        int i;
        mv2 mv2Var = this.b;
        if (mv2Var != null && mv2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        oqa oqaVar = this.b0;
        if (z) {
            i = 2131745454;
        } else {
            i = 2131745532;
        }
        oqaVar.setSearchFieldHint(ue6.M0(i, null));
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
                            p31.b0(this).t(ue6.M0(2131753093, null), null).j();
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = ae2.w(4, M0);
                        hd hdVar = alertDialog$Builder.a;
                        if (w) {
                            hdVar.S = ue6.M0(2131754454, null);
                            hdVar.U = ue6.M0(2131754453, null);
                            alertDialog$Builder.j(ue6.M0(2131754459, null), new r82(this, user, str));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        } else {
                            hdVar.U = ue6.M0(2131752539, null);
                            alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                        }
                        showDialog(hdVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ue6.M0(2131689472, null);
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                String b0 = ue6.b0(this.T, lgc.r(user));
                if (!user.bot && this.O) {
                    b0 = rw6.o(b0, "\n\n", ue6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    xtb.X(editTextBoldCursor, zsb.j5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(zsb.T(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new ov2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                hdVar2.U = b0;
                alertDialog$Builder2.j(ue6.M0(2131747550, null), new iv2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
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
        pv2 pv2Var = this.V;
        if (pv2Var != null) {
            pv2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new ztb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.d6));
        }
        arrayList.add(new ztb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.s8));
        arrayList.add(new ztb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.l7));
        arrayList.add(new ztb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.m7));
        arrayList.add(new ztb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.n7));
        arrayList.add(new ztb(this.d, 0, new Class[]{vfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, zsb.n6));
        arrayList.add(new ztb(this.d, 262148, new Class[]{spb.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, zsb.o6));
        xr4 xr4Var = this.s;
        if (xr4Var != null) {
            arrayList.add(new ztb(xr4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.P9));
            arrayList.add(new ztb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            fl6 fl6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof vfc) {
                    vfc vfcVar = (vfc) childAt;
                    if (fl6Var.h(vfcVar.getDialogId()) >= 0) {
                        vfcVar.c(false, true);
                    }
                } else if (childAt instanceof qz8) {
                    qz8 qz8Var = (qz8) childAt;
                    if (fl6Var.h(qz8Var.getDialogId()) >= 0) {
                        qz8Var.x(false, true);
                    }
                }
                i++;
            } else {
                fl6Var.b();
                return;
            }
        }
    }

    public final void i0(int i) {
        boolean z;
        fg7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        kr7.f(this.currentAccount).k(kr7.S5, new Object[0]);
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
    public final g25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", pw2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        String str;
        yb9 adapter = this.d.getAdapter();
        lv2 lv2Var = this.h;
        fl6 fl6Var = this.a0;
        if (adapter == lv2Var) {
            lv2Var.getClass();
            Object E = this.h.E(i2);
            if (!fl6Var.i() && (view instanceof qz8)) {
                qz8 qz8Var = (qz8) view;
                if (qz8Var.getUser() != null && qz8Var.getUser().contact) {
                    m0(qz8Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                lv2 lv2Var2 = this.h;
                int size = lv2Var2.d.size();
                int size2 = lv2Var2.I.size();
                i0a i0aVar = lv2Var2.f;
                int size3 = i0aVar.e.size();
                int size4 = i0aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().j4(arrayList, false);
                    ui7.a0(this.currentAccount).n1(arrayList, null, false, true);
                }
                if (this.J) {
                    g0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != yfc.h(this.currentAccount).e()) {
                        this.L = true;
                        n2a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new ov1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (fg7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    dp7 dp7Var = new dp7(this, getParentActivity());
                    dp7Var.C0(str2, true);
                    dp7Var.show();
                    return;
                }
                return;
            } else if (E instanceof mw2) {
                mw2 mw2Var = (mw2) E;
                ij.u(this, mw2Var.i, mw2Var.j, (String) mw2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof qw2)) {
                xr4 xr4Var = this.s;
                if (xr4Var != null) {
                    xr4Var.performClick();
                }
            } else if (!fl6Var.i() && (view instanceof vfc)) {
                m0((vfc) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (fg7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new iv5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new w91(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (fg7.s1(this.currentAccount).x2()) {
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
                    if (fg7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new rf5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (fg7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = fg7.e1();
                    boolean z = r11.a;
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
                        n2a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new ov1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof mw2) {
                    ArrayList arrayList2 = ((mw2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ue6.M0(2131748852, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        hdVar.S = ue6.M0(2131689472, null);
                        alertDialog$Builder.j(ue6.M0(2131747550, null), new r82(this, str, (byte) 11));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        showDialog(hdVar);
                    }
                }
            }
        }
    }

    public final void l0() {
        if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new dp7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof vfc;
        boolean z3 = true;
        fl6 fl6Var = this.a0;
        if (z2) {
            vfc vfcVar = (vfc) viewGroup;
            long dialogId = vfcVar.getDialogId();
            if (fl6Var.h(dialogId) >= 0) {
                fl6Var.l(dialogId);
                vfcVar.c(false, true);
            } else if (vfcVar.getCurrentObject() instanceof TLRPC.User) {
                fl6Var.k(dialogId, (TLRPC.User) vfcVar.getCurrentObject());
                vfcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof qz8) {
            qz8 qz8Var = (qz8) viewGroup;
            long dialogId2 = qz8Var.getDialogId();
            if (fl6Var.h(dialogId2) >= 0) {
                fl6Var.l(dialogId2);
                qz8Var.x(false, true);
            } else if (qz8Var.getUser() != null) {
                fl6Var.k(dialogId2, qz8Var.getUser());
                qz8Var.x(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.N()) {
            if (fl6Var.i()) {
                h0();
                return;
            }
        } else {
            if (z) {
                gl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(fl6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        }
        this.simpleActionBar.Z(fl6Var.m(), z3);
    }

    @Override
    public final void o(b8d b8dVar) {
        this.m0 = b8dVar.a.f(8).d;
        c0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                h0();
                return false;
            }
        } else {
            hqa hqaVar = this.simpleActionBar;
            if (hqaVar.N) {
                if (z) {
                    hqaVar.x(true);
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
                    hd hdVar = ij.v(parentActivity, new gv2(this, (byte) 0)).a;
                    this.X = hdVar;
                    showDialog(hdVar);
                    return;
                }
                b0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        hd hdVar = this.X;
        if (hdVar != null && dialog == hdVar && getParentActivity() != null && this.Y) {
            b0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        kr7.f(this.currentAccount).b(this, kr7.N);
        kr7.f(this.currentAccount).b(this, 2);
        kr7.f(this.currentAccount).b(this, kr7.a0);
        kr7.f(this.currentAccount).b(this, kr7.s);
        this.d0 = yfc.h(this.currentAccount).V;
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
            this.r = sja.H0;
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
        kr7.f(this.currentAccount).n(this, kr7.N);
        kr7.f(this.currentAccount).n(this, 2);
        kr7.f(this.currentAccount).n(this, kr7.a0);
        kr7.f(this.currentAccount).n(this, kr7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        pg0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        hqa hqaVar = this.simpleActionBar;
        if (hqaVar != null) {
            hqaVar.x(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        pw2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = fg7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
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
        mv2 mv2Var = this.b;
        if (mv2Var != null) {
            mv2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                qb9 qb9Var = this.d;
                if (qb9Var != null) {
                    qb9Var.D1();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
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
            this.d.C0(0);
            return;
        }
        kz6 kz6Var = this.e;
        kz6Var.b = 1;
        kz6Var.n(0, 0, false, false);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            mv2 mv2Var = this.b;
            ArrayList arrayList = mv2Var.O;
            mv2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((v56) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final void P() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void D(float f, int i) {
    }
}
