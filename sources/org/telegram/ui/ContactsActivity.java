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
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements sa4, nt7, pn6, q9d {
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
    public iw2 V;
    public String W;
    public qd X;
    public boolean Y;
    public boolean Z;
    public final ta4 a;
    public final lm6 a0;
    public fw2 b;
    public usa b0;
    public gab c;
    public String c0;
    public td9 d;
    public boolean d0;
    public p07 e;
    public long e0;
    public g96 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public ew2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public usa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public at4 s;
    public boolean w;
    public x91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ta4(0, this, j63.h, 380L, 1.0f);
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
        this.a0 = new lm6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    public static nsa a0(ContactsActivity contactsActivity) {
        return contactsActivity.simpleActionBar;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            fw2 fw2Var = this.b;
            ArrayList arrayList = fw2Var.O;
            fw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((a76) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        td9 td9Var = this.d;
        if (td9Var != null && td9Var.getFastScroll() != null && this.d.getFastScroll().n) {
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.p6));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.A9));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && nic.h(this.currentAccount).V && parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (z && this.Y) {
                showDialog(rj.v(parentActivity, new zv2(this, (byte) 1)).a);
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
                ef4.g(e, true);
            }
        }
    }

    public final void c0() {
        gab gabVar = this.c;
        if (gabVar != null) {
            gabVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ContactsActivity.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        at4 at4Var = this.s;
        if (at4Var != null) {
            at4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        td9 td9Var;
        if (i == rt7.N) {
            fw2 fw2Var = this.b;
            if (fw2Var != null) {
                if (!this.r) {
                    fw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                yd9 adapter = this.d.getAdapter();
                ew2 ew2Var = this.h;
                if (adapter == ew2Var) {
                    ew2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kh7.u5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (td9Var = this.d) != null) {
                int childCount = td9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.d.getChildAt(i4);
                    if (childAt instanceof kic) {
                        ((kic) childAt).i(intValue);
                    }
                }
            }
            int i5 = kh7.u5;
            if ((intValue & 4) != 0 && !this.r && this.b != null && !this.g0) {
                this.g0 = true;
                p1 p1Var = this.h0;
                pl.r(p1Var);
                pl.f3(p1Var, 5000L);
                return;
            }
            return;
        }
        int i6 = rt7.c0;
        int i7 = rt7.s;
        if (i == i6) {
            if (this.K && this.L) {
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", ((TLRPC.EncryptedChat) objArr[0]).id);
                rt7.f(this.currentAccount).k(i7, new Object[0]);
                presentFragment(new bw1(bundle), false);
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
        fw2 fw2Var;
        boolean z;
        at4 at4Var = this.s;
        if (at4Var != null && (fw2Var = this.b) != null) {
            if (this.w && !this.E && !fw2Var.J) {
                z = true;
            } else {
                z = false;
            }
            at4Var.e(z, true);
        }
    }

    public final void f0() {
        boolean z;
        int i;
        fw2 fw2Var = this.b;
        if (fw2Var != null && fw2Var.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.n0 == z && this.o0) {
            return;
        }
        usa usaVar = this.b0;
        if (z) {
            i = 2131745406;
        } else {
            i = 2131745484;
        }
        usaVar.setSearchFieldHint(ag6.M0(i, null));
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
                            c41.b0(this).t(ag6.M0(2131753093, null), null).j();
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    } else if (this.R != 0) {
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        boolean w = ne2.w(4, M0);
                        qd qdVar = alertDialog$Builder.a;
                        if (w) {
                            qdVar.S = ag6.M0(2131754454, null);
                            qdVar.U = ag6.M0(2131754453, null);
                            alertDialog$Builder.j(ag6.M0(2131754459, null), new e92(this, user, str));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        } else {
                            qdVar.U = ag6.M0(2131752539, null);
                            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                        }
                        showDialog(qdVar);
                        return;
                    }
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ag6.M0(2131689472, null);
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                String b0 = ag6.b0(this.T, bjc.r(user));
                if (!user.bot && this.O) {
                    b0 = wx6.o(b0, "\n\n", ag6.M0(2131754358, null));
                    editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                    editTextBoldCursor.setTextSize(1, 18.0f);
                    editTextBoldCursor.setText("50");
                    jwb.X(editTextBoldCursor, lvb.j5, getResourceProvider());
                    editTextBoldCursor.setGravity(17);
                    editTextBoldCursor.setInputType(2);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setBackground(lvb.T(getParentActivity()));
                    editTextBoldCursor.addTextChangedListener(new hw2(editTextBoldCursor));
                    alertDialog$Builder2.n(editTextBoldCursor);
                } else {
                    editTextBoldCursor = null;
                }
                qdVar2.U = b0;
                alertDialog$Builder2.j(ag6.M0(2131747505, null), new bw2(this, user, editTextBoldCursor, (byte) 0));
                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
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
        iw2 iw2Var = this.V;
        if (iw2Var != null) {
            iw2Var.b(user);
            if (this.Q) {
                this.V = null;
            }
        }
        if (this.P) {
            finishFragment();
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new lwb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        }
        arrayList.add(new lwb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.d, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, lvb.n6));
        arrayList.add(new lwb(this.d, 262148, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.o6));
        at4 at4Var = this.s;
        if (at4Var != null) {
            arrayList.add(new lwb(at4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.P9));
            arrayList.add(new lwb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            lm6 lm6Var = this.a0;
            if (i < childCount) {
                View childAt = this.d.getChildAt(i);
                if (childAt instanceof kic) {
                    kic kicVar = (kic) childAt;
                    if (lm6Var.h(kicVar.getDialogId()) >= 0) {
                        kicVar.c(false, true);
                    }
                } else if (childAt instanceof t19) {
                    t19 t19Var = (t19) childAt;
                    if (lm6Var.h(t19Var.getDialogId()) >= 0) {
                        t19Var.w(false, true);
                    }
                }
                i++;
            } else {
                lm6Var.b();
                return;
            }
        }
    }

    public final void i0(int i) {
        boolean z;
        kh7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        rt7.f(this.currentAccount).k(rt7.U5, new Object[0]);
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
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", ix2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        String str;
        yd9 adapter = this.d.getAdapter();
        ew2 ew2Var = this.h;
        lm6 lm6Var = this.a0;
        if (adapter == ew2Var) {
            ew2Var.getClass();
            Object E = this.h.E(i2);
            if (!lm6Var.i() && (view instanceof t19)) {
                t19 t19Var = (t19) view;
                if (t19Var.getUser() != null && t19Var.getUser().contact) {
                    m0(t19Var);
                    return;
                }
                return;
            } else if (E instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) E;
                ew2 ew2Var2 = this.h;
                int size = ew2Var2.d.size();
                int size2 = ew2Var2.I.size();
                j2a j2aVar = ew2Var2.f;
                int size3 = j2aVar.e.size();
                int size4 = j2aVar.j.size();
                if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(user);
                    getMessagesController().k4(arrayList, false);
                    ak7.a0(this.currentAccount).o1(arrayList, null, false, true);
                }
                if (this.J) {
                    g0(user, true, null);
                    return;
                } else if (this.K) {
                    if (user.id != nic.h(this.currentAccount).e()) {
                        this.L = true;
                        p4a.i(this.currentAccount).A(getParentActivity(), user);
                        return;
                    }
                    return;
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    if (getMessagesController().C(bundle, this, null, null)) {
                        presentFragment(new bw1(bundle), this.P);
                        return;
                    }
                    return;
                }
            } else if (E instanceof String) {
                String str2 = (String) E;
                if (!str2.equals("section")) {
                    if (kh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    eq7 eq7Var = new eq7(this, getParentActivity());
                    eq7Var.C0(str2, true);
                    eq7Var.show();
                    return;
                }
                return;
            } else if (E instanceof fx2) {
                fx2 fx2Var = (fx2) E;
                rj.u(this, fx2Var.i, fx2Var.j, (String) fx2Var.e.get(0));
                return;
            } else {
                return;
            }
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q >= 0 && S >= 0) {
            if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof jx2)) {
                at4 at4Var = this.s;
                if (at4Var != null) {
                    at4Var.performClick();
                }
            } else if (!lm6Var.i() && (view instanceof kic)) {
                m0((kic) view);
            } else if ((!this.F || i != 0) && S == 0) {
                if (this.G) {
                    if (Q == 0) {
                        if (kh7.s1(this.currentAccount).x2()) {
                            i5.b(this.currentAccount);
                        } else {
                            presentFragment(new mw5());
                        }
                    } else if (Q == 1) {
                        presentFragment(new ja1(null));
                    }
                } else if (i != 0) {
                    if (Q == 0) {
                        if (kh7.s1(this.currentAccount).x2()) {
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
                    if (kh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                    } else {
                        presentFragment(new ug5(new Bundle()), false);
                    }
                } else if (Q == 1) {
                    if (kh7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    }
                    SharedPreferences e1 = kh7.e1();
                    boolean z = e21.a;
                    presentFragment(new v8(0));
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
                        p4a.i(this.currentAccount).A(getParentActivity(), user2);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user2.id);
                        if (getMessagesController().C(bundle2, this, null, null)) {
                            presentFragment(new bw1(bundle2), this.P);
                        }
                    }
                } else if (O instanceof fx2) {
                    ArrayList arrayList2 = ((fx2) O).e;
                    if (!arrayList2.isEmpty()) {
                        str = (String) arrayList2.get(0);
                    } else {
                        str = null;
                    }
                    if (str != null && getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        String M0 = ag6.M0(2131748852, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.U = M0;
                        qdVar.S = ag6.M0(2131689472, null);
                        alertDialog$Builder.j(ag6.M0(2131747505, null), new e92(this, str, (byte) 11));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        showDialog(qdVar);
                    }
                }
            }
        }
    }

    public final void l0() {
        if (kh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new eq7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof kic;
        boolean z3 = true;
        lm6 lm6Var = this.a0;
        if (z2) {
            kic kicVar = (kic) viewGroup;
            long dialogId = kicVar.getDialogId();
            if (lm6Var.h(dialogId) >= 0) {
                lm6Var.l(dialogId);
                kicVar.c(false, true);
            } else if (kicVar.getCurrentObject() instanceof TLRPC.User) {
                lm6Var.k(dialogId, (TLRPC.User) kicVar.getCurrentObject());
                kicVar.c(true, true);
                z = true;
            }
            z = false;
        } else if (viewGroup instanceof t19) {
            t19 t19Var = (t19) viewGroup;
            long dialogId2 = t19Var.getDialogId();
            if (lm6Var.h(dialogId2) >= 0) {
                lm6Var.l(dialogId2);
                t19Var.w(false, true);
            } else if (t19Var.getUser() != null) {
                lm6Var.k(dialogId2, t19Var.getUser());
                t19Var.w(true, true);
                z = true;
            }
            z = false;
        } else {
            return;
        }
        if (this.simpleActionBar.M()) {
            if (lm6Var.i()) {
                h0();
                return;
            }
        } else {
            if (z) {
                pl.v1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(lm6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        }
        this.simpleActionBar.Y(lm6Var.m(), z3);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                h0();
                return false;
            }
        } else {
            nsa nsaVar = this.simpleActionBar;
            if (nsaVar.N) {
                if (z) {
                    nsaVar.w(true);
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
                    qd qdVar = rj.v(parentActivity, new zv2(this, (byte) 0)).a;
                    this.X = qdVar;
                    showDialog(qdVar);
                    return;
                }
                b0(true);
            }
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        qd qdVar = this.X;
        if (qdVar != null && dialog == qdVar && getParentActivity() != null && this.Y) {
            b0(false);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        rt7.f(this.currentAccount).b(this, rt7.N);
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.c0);
        rt7.f(this.currentAccount).b(this, rt7.s);
        this.d0 = nic.h(this.currentAccount).V;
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
            this.r = tla.G0;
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
        rt7.f(this.currentAccount).n(this, rt7.N);
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.c0);
        rt7.f(this.currentAccount).n(this, rt7.s);
        this.V = null;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        dh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.w(true);
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        ix2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = kh7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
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
        fw2 fw2Var = this.b;
        if (fw2Var != null) {
            fw2Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                td9 td9Var = this.d;
                if (td9Var != null) {
                    td9Var.D1();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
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
    public final void p(tad tadVar) {
        this.m0 = tadVar.a.f(8).d;
        c0();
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
        p07 p07Var = this.e;
        p07Var.b = 1;
        p07Var.n(0, 0, false, false);
    }

    @Override
    public final void G() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void J(float f, int i) {
    }
}
