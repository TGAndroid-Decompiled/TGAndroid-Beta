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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements ta4, as7, fn6, a8d {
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
    public jw2 V;
    public String W;
    public qd X;
    public boolean Y;
    public boolean Z;
    public final ua4 a;
    public final bm6 a0;
    public gw2 b;
    public ira b0;
    public t8b c;
    public String c0;
    public mc9 d;
    public boolean d0;
    public e07 e;
    public long e0;
    public w86 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public fw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public ira n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public ss4 s;
    public boolean w;
    public x91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ua4(0, this, k63.h, 380L, 1.0f);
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
        this.a0 = new bm6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static bra a0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    public static bra b0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final c35 A() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            gw2 gw2Var = this.b;
            ArrayList arrayList = gw2Var.O;
            gw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((r66) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        mc9 mc9Var = this.d;
        if (mc9Var != null && mc9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.p6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && ygc.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(rj.v(parentActivity, new aw2(this, (byte) 1)).a);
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
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        t8b t8bVar = this.c;
        if (t8bVar != null) {
            t8bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mc9 mc9Var;
        if (i == es7.N) {
            gw2 gw2Var = this.b;
            if (gw2Var != null) {
                if (!this.r) {
                    gw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                sc9 adapter = this.d.getAdapter();
                fw2 fw2Var = this.h;
                if (adapter == fw2Var) {
                    fw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ah7.u5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (mc9Var = this.d) != null) {
                int childCount = mc9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof vgc) {
                        ((vgc) childAt).i(intValue);
                    }
                }
            }
            int i5 = ah7.u5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                pl.r(p1Var);
                pl.f3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = es7.a0;
        int i7 = es7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                es7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new cw1(bundle), false);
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
        ss4 ss4Var = this.s;
        if (ss4Var != null) {
            ss4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        gw2 gw2Var;
        boolean z;
        ss4 ss4Var = this.s;
        if (ss4Var != null && (gw2Var = this.b) != null) {
            if (this.w && !this.E && !gw2Var.J) {
                z = true;
            } else {
                z = false;
            }
            ss4Var.e(z, true);
        }
    }

    public final void g0() {
        boolean z;
        int i;
        gw2 gw2Var = this.b;
        if (gw2Var != null && gw2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        ira iraVar = this.b0;
        if (z) {
            i = 2131745447;
        } else {
            i = 2131745525;
        }
        iraVar.setSearchFieldHint(qf6.M0(i, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tb2 tb2Var = new tb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new wub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        }
        arrayList.add(new wub(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.d, 0, new Class[]{vgc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, tb2Var, wtb.n6));
        arrayList.add(new wub(this.d, 262148, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.o6));
        ss4 ss4Var = this.s;
        if (ss4Var != null) {
            arrayList.add(new wub(ss4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.P9));
            arrayList.add(new wub(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q9));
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
                            c41.b0(this).t(qf6.M0(2131753093, null), null).j();
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = oe2.w(4, M0);
                        qd qdVar = alertDialog$Builder.a;
                        if (w) {
                            qdVar.S = qf6.M0(2131754454, null);
                            qdVar.U = qf6.M0(2131754453, null);
                            alertDialog$Builder.j(qf6.M0(2131754459, null), new f92(this, user, str));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        } else {
                            qdVar.U = qf6.M0(2131752539, null);
                            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        }
                        showDialog(qdVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = qf6.M0(2131689472, null);
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                String b0 = qf6.b0(this.T, mhc.r(user));
                if (!user.bot && this.O) {
                    b0 = en4.x(b0, "\n\n", qf6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    uub.X(editTextBoldCursor, wtb.j5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(wtb.T(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new iw2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                qdVar2.U = b0;
                alertDialog$Builder2.j(qf6.M0(2131747545, null), new cw2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                showDialog(qdVar2);
                if (editTextBoldCursor != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                        }
                        int M = pl.M(24.0f);
                        marginLayoutParams.leftMargin = M;
                        marginLayoutParams.rightMargin = M;
                        marginLayoutParams.height = pl.M(36.0f);
                        editTextBoldCursor.setLayoutParams(marginLayoutParams);
                    }
                    editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                    return;
                }
                return;
            }
            return;
        }
        jw2 jw2Var = this.V;
        if (jw2Var != null) {
            jw2Var.b(user);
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
            bm6 bm6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof vgc) {
                    vgc vgcVar = (vgc) childAt;
                    if (bm6Var.h(vgcVar.getDialogId()) >= 0) {
                        vgcVar.c(false, true);
                    }
                } else if (childAt instanceof m09) {
                    m09 m09Var = (m09) childAt;
                    if (bm6Var.h(m09Var.getDialogId()) >= 0) {
                        m09Var.x(false, true);
                    }
                }
                i++;
            } else {
                bm6Var.b();
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final c35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(int i) {
        boolean z;
        ah7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        es7.f(this.currentAccount).k(es7.S5, new Object[0]);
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
            intent.putExtra("sms_body", jx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        String str;
        sc9 adapter = this.d.getAdapter();
        fw2 fw2Var = this.h;
        bm6 bm6Var = this.a0;
        if (adapter == fw2Var) {
            fw2Var.getClass();
            Object E = this.h.E(i2);
            if (!bm6Var.i() && (view instanceof m09)) {
                m09 m09Var = (m09) view;
                if (m09Var.getUser() != null && m09Var.getUser().contact) {
                    n0(m09Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                fw2 fw2Var2 = this.h;
                int size = fw2Var2.d.size();
                int size2 = fw2Var2.I.size();
                c1a c1aVar = fw2Var2.f;
                int size3 = c1aVar.e.size();
                int size4 = c1aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().k4(arrayList, false);
                    pj7.a0(this.currentAccount).o1(arrayList, null, false, true);
                }
                if (this.J) {
                    h0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != ygc.h(this.currentAccount).e()) {
                        this.L = true;
                        h3a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new cw1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (ah7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    up7 up7Var = new up7(this, getParentActivity());
                    up7Var.C0(str2, true);
                    up7Var.show();
                    return;
                }
                return;
            } else if (E instanceof gx2) {
                gx2 gx2Var = (gx2) E;
                rj.u(this, gx2Var.i, gx2Var.j, (String) gx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof kx2)) {
                ss4 ss4Var = this.s;
                if (ss4Var != null) {
                    ss4Var.performClick();
                }
            } else if (!bm6Var.i() && (view instanceof vgc)) {
                n0((vgc) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (ah7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new ew5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new ja1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (ah7.s1(this.currentAccount).x2()) {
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
                    if (ah7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new ng5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (ah7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = ah7.e1();
                    boolean z = e21.a;
                    presentFragment(new u8(0));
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
                        h3a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new cw1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof gx2) {
                    ArrayList arrayList2 = ((gx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = qf6.M0(2131748852, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.U = M0;
                        qdVar.S = qf6.M0(2131689472, null);
                        alertDialog$Builder.j(qf6.M0(2131747545, null), new f92(this, str, (byte) 11));
                        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                        showDialog(qdVar);
                    }
                }
            }
        }
    }

    public final void m0() {
        if (ah7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new up7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof vgc;
        boolean z3 = true;
        bm6 bm6Var = this.a0;
        if (z2) {
            vgc vgcVar = (vgc) viewGroup;
            long dialogId = vgcVar.getDialogId();
            if (bm6Var.h(dialogId) >= 0) {
                bm6Var.l(dialogId);
                vgcVar.c(false, true);
            } else if (vgcVar.getCurrentObject() instanceof TLRPC.User) {
                bm6Var.k(dialogId, (TLRPC.User) vgcVar.getCurrentObject());
                vgcVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof m09) {
            m09 m09Var = (m09) viewGroup;
            long dialogId2 = m09Var.getDialogId();
            if (bm6Var.h(dialogId2) >= 0) {
                bm6Var.l(dialogId2);
                m09Var.x(false, true);
            } else if (m09Var.getUser() != null) {
                bm6Var.k(dialogId2, m09Var.getUser());
                m09Var.x(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (bm6Var.i()) {
                i0();
                return;
            }
        } else {
            if (z) {
                pl.v1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(bm6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        }
        this.simpleActionBar.Y(bm6Var.m(), z3);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                i0();
                return false;
            }
        } else {
            bra braVar = this.simpleActionBar;
            if (braVar.N) {
                if (z) {
                    braVar.w(true);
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
                    qd qdVar = rj.v(parentActivity, new aw2(this, (byte) 0)).a;
                    this.X = qdVar;
                    showDialog(qdVar);
                    return;
                }
                c0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        qd qdVar = this.X;
        if (qdVar != null && dialog == qdVar && getParentActivity() != null && this.Y) {
            c0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        es7.f(this.currentAccount).b(this, es7.N);
        es7.f(this.currentAccount).b(this, 2);
        es7.f(this.currentAccount).b(this, es7.a0);
        es7.f(this.currentAccount).b(this, es7.s);
        this.d0 = ygc.h(this.currentAccount).V;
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
            this.r = mka.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        if (this.H) {
            i = pl.M(72.0f);
        } else {
            i = 0;
        }
        this.i0 = i;
        if (this.H) {
            i2 = pl.M(64.0f);
        }
        this.j0 = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.N);
        es7.f(this.currentAccount).n(this, 2);
        es7.f(this.currentAccount).n(this, es7.a0);
        es7.f(this.currentAccount).n(this, es7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        dh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.w(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        jx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ah7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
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
        gw2 gw2Var = this.b;
        if (gw2Var != null) {
            gw2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                mc9 mc9Var = this.d;
                if (mc9Var != null) {
                    mc9Var.E1();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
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
    public final void p(d9d d9dVar) {
        this.m0 = d9dVar.a.f(8).d;
        d0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        e07 e07Var = this.e;
        e07Var.b = 1;
        e07Var.o(0, 0, false, false);
    }

    @Override
    public final void H() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void G(float f, int i) {
    }
}
