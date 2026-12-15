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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements nb4, kv7, vp6, bcd {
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
    public dx2 V;
    public String W;
    public de X;
    public boolean Y;
    public boolean Z;
    public final ob4 a;
    public final ro6 a0;
    public ax2 b;
    public fva b0;
    public tcb c;
    public String c0;
    public ag9 d;
    public boolean d0;
    public h27 e;
    public long e0;
    public lb6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public zw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public fva n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public tt4 s;
    public boolean w;
    public ka1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ob4(0, this, f73.h, 380L, 1.0f);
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
        this.a0 = new ro6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static yua b0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final k55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        ag9 ag9Var = this.d;
        if (ag9Var != null && ag9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.T8));
        hashSet.add(Integer.valueOf(vxb.R8));
        hashSet.add(Integer.valueOf(vxb.j6));
        hashSet.add(Integer.valueOf(vxb.u6));
        hashSet.add(Integer.valueOf(vxb.t9));
        hashSet.add(Integer.valueOf(vxb.u9));
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && wkc.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(dk.v(parentActivity, new uw2(this, (byte) 1)).a);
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
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r19) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        tcb tcbVar = this.c;
        if (tcbVar != null) {
            tcbVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ag9 ag9Var;
        if (i == ov7.N) {
            ax2 ax2Var = this.b;
            if (ax2Var != null) {
                if (!this.r) {
                    ax2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                fg9 adapter = this.d.getAdapter();
                zw2 zw2Var = this.h;
                if (adapter == zw2Var) {
                    zw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ij7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ag9Var = this.d) != null) {
                int childCount = ag9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof tkc) {
                        ((tkc) childAt).i(intValue);
                    }
                }
            }
            int i5 = ij7.w5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                bm.r(p1Var);
                bm.g3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = ov7.c0;
        int i7 = ov7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                ov7.f(this.currentAccount).k(i7, new Object[0]);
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
        tt4 tt4Var = this.s;
        if (tt4Var != null) {
            tt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        ax2 ax2Var;
        boolean z;
        tt4 tt4Var = this.s;
        if (tt4Var != null && (ax2Var = this.b) != null) {
            if (this.w && !this.E && !ax2Var.J) {
                z = true;
            } else {
                z = false;
            }
            tt4Var.e(z, true);
        }
    }

    public final void g0() {
        boolean z;
        int i;
        ax2 ax2Var = this.b;
        if (ax2Var != null && ax2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        fva fvaVar = this.b0;
        if (z) {
            i = 2131745374;
        } else {
            i = 2131745452;
        }
        fvaVar.setSearchFieldHint(fi6.M0(i, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new zyb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        }
        arrayList.add(new zyb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
        arrayList.add(new zyb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f7));
        arrayList.add(new zyb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.g7));
        arrayList.add(new zyb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.h7));
        arrayList.add(new zyb(this.d, 0, new Class[]{tkc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, vxb.h6));
        arrayList.add(new zyb(this.d, 262148, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.i6));
        tt4 tt4Var = this.s;
        if (tt4Var != null) {
            arrayList.add(new zyb(tt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.J9));
            arrayList.add(new zyb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.K9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (z && this.T != null) {
            if (getParentActivity() != null) {
                if (user.bot) {
                    if (user.bot_nochats) {
                        try {
                            m41.b0(this).t(fi6.M0(2131753095, null), null).j();
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = bf2.w(4, M0);
                        de deVar = alertDialog$Builder.a;
                        if (w) {
                            deVar.S = fi6.M0(2131754454, null);
                            deVar.U = fi6.M0(2131754453, null);
                            alertDialog$Builder.j(fi6.M0(2131754459, null), new l92(this, user, str));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        } else {
                            deVar.U = fi6.M0(2131752541, null);
                            alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                        }
                        showDialog(deVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fi6.M0(2131689472, null);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                String b0 = fi6.b0(this.T, klc.r(user));
                if (!user.bot && this.O) {
                    b0 = go4.x(b0, "\n\n", fi6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    xyb.X(editTextBoldCursor, vxb.d5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(vxb.Q(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new cx2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                deVar2.U = b0;
                alertDialog$Builder2.j(fi6.M0(2131747473, null), new ww2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                showDialog(deVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = bm.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = bm.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        dx2 dx2Var = this.V;
        if (dx2Var != null) {
            dx2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    public final void i0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            ro6 ro6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof tkc) {
                    tkc tkcVar = (tkc) childAt;
                    if (ro6Var.h(tkcVar.getDialogId()) >= 0) {
                        tkcVar.c(false, true);
                    }
                } else if (childAt instanceof d49) {
                    d49 d49Var = (d49) childAt;
                    if (ro6Var.h(d49Var.getDialogId()) >= 0) {
                        d49Var.y(false, true);
                    }
                }
                i++;
            } else {
                ro6Var.b();
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(int i) {
        boolean z;
        ij7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        ov7.f(this.currentAccount).k(ov7.U5, new Object[0]);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.Y = z;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        String str;
        fg9 adapter = this.d.getAdapter();
        zw2 zw2Var = this.h;
        ro6 ro6Var = this.a0;
        if (adapter == zw2Var) {
            zw2Var.getClass();
            Object E = this.h.E(i2);
            if (!ro6Var.i() && (view instanceof d49)) {
                d49 d49Var = (d49) view;
                if (d49Var.getUser() != null && d49Var.getUser().contact) {
                    n0(d49Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                zw2 zw2Var2 = this.h;
                int size = zw2Var2.d.size();
                int size2 = zw2Var2.I.size();
                m4a m4aVar = zw2Var2.f;
                int size3 = m4aVar.e.size();
                int size4 = m4aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().k4(arrayList, false);
                    wl7.a0(this.currentAccount).p1(arrayList, null, false, true);
                }
                if (this.J) {
                    h0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != wkc.h(this.currentAccount).e()) {
                        this.L = true;
                        p6a.i(this.currentAccount).A(getParentActivity(), user);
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
                    if (ij7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    bs7 bs7Var = new bs7(this, getParentActivity());
                    bs7Var.C0(str2, true);
                    bs7Var.show();
                    return;
                }
                return;
            } else if (E instanceof yx2) {
                yx2 yx2Var = (yx2) E;
                dk.u(this, yx2Var.i, yx2Var.j, (String) yx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof cy2)) {
                tt4 tt4Var = this.s;
                if (tt4Var != null) {
                    tt4Var.performClick();
                }
            } else if (!ro6Var.i() && (view instanceof tkc)) {
                n0((tkc) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (ij7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new qy5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new wa1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (ij7.s1(this.currentAccount).x2()) {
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
                    if (ij7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new zi5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (ij7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = ij7.e1();
                    boolean z = o21.a;
                    presentFragment(new x8(0));
                    e1.edit().putBoolean("channel_intro", true).commit();
                }
            } else {
                Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
                if (O instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) O;
                    if (this.J) {
                        h0(user2, true, null);
                    } else if (this.K) {
                        this.L = true;
                        p6a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new gw1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof yx2) {
                    ArrayList arrayList2 = ((yx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = fi6.M0(2131748827, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.U = M0;
                        deVar.S = fi6.M0(2131689472, null);
                        alertDialog$Builder.j(fi6.M0(2131747473, null), new l92(this, str, (byte) 11));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        showDialog(deVar);
                    }
                }
            }
        }
    }

    public final void m0() {
        if (ij7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new bs7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof tkc;
        boolean z3 = true;
        ro6 ro6Var = this.a0;
        if (z2) {
            tkc tkcVar = (tkc) viewGroup;
            long dialogId = tkcVar.getDialogId();
            if (ro6Var.h(dialogId) >= 0) {
                ro6Var.l(dialogId);
                tkcVar.c(false, true);
            } else if (tkcVar.getCurrentObject() instanceof TLRPC.User) {
                ro6Var.k(dialogId, (TLRPC.User) tkcVar.getCurrentObject());
                tkcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof d49) {
            d49 d49Var = (d49) viewGroup;
            long dialogId2 = d49Var.getDialogId();
            if (ro6Var.h(dialogId2) >= 0) {
                ro6Var.l(dialogId2);
                d49Var.y(false, true);
            } else if (d49Var.getUser() != null) {
                ro6Var.k(dialogId2, d49Var.getUser());
                d49Var.y(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (ro6Var.i()) {
                i0();
                return;
            }
        } else {
            if (z) {
                bm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(ro6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        }
        this.simpleActionBar.Y(ro6Var.m(), z3);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                i0();
                return false;
            }
        } else {
            yua yuaVar = this.simpleActionBar;
            if (yuaVar.N) {
                if (z) {
                    yuaVar.x(true);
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
                    de deVar = dk.v(parentActivity, new uw2(this, (byte) 0)).a;
                    this.X = deVar;
                    showDialog(deVar);
                    return;
                }
                c0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        de deVar = this.X;
        if (deVar != null && dialog == deVar && getParentActivity() != null && this.Y) {
            c0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        ov7.f(this.currentAccount).b(this, ov7.N);
        ov7.f(this.currentAccount).b(this, 2);
        ov7.f(this.currentAccount).b(this, ov7.c0);
        ov7.f(this.currentAccount).b(this, ov7.s);
        this.d0 = wkc.h(this.currentAccount).V;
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
            this.r = doa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.H) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.i0 = i;
        if (this.H) {
            i2 = bm.M(64.0f);
        }
        this.j0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ov7.f(this.currentAccount).n(this, ov7.N);
        ov7.f(this.currentAccount).n(this, 2);
        ov7.f(this.currentAccount).n(this, ov7.c0);
        ov7.f(this.currentAccount).n(this, ov7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        oh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null) {
            yuaVar.x(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        by2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ij7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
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
        ax2 ax2Var = this.b;
        if (ax2Var != null) {
            ax2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ag9 ag9Var = this.d;
                if (ag9Var != null) {
                    ag9Var.E1();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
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
    public final void p(edd eddVar) {
        this.m0 = eddVar.a.f(8).d;
        d0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.D0(0);
            return;
        }
        h27 h27Var = this.e;
        h27Var.b = 1;
        h27Var.d(0, 0, false, false);
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            ax2 ax2Var = this.b;
            ArrayList arrayList = ax2Var.O;
            ax2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((g96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final void H() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void F(float f, int i) {
    }
}
