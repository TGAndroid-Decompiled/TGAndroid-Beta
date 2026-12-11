package defpackage;

import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.WallpapersListActivity;
public final class y20 extends p7 {
    public final byte a;
    public final Object b;

    public y20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                am3 am3Var = (am3) obj;
                t7 t7Var = am3Var.F1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (am3Var.p2 != null) {
                    am3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((dh8) obj).finishFragment();
                return false;
            default:
                return super.b();
        }
    }

    @Override
    public final boolean c() {
        a aVar;
        switch (this.a) {
            case 10:
                am3 am3Var = (am3) this.b;
                aVar = ((e) am3Var).actionBar;
                if (!aVar.C() && am3Var.X3 == null) {
                    return true;
                }
                return false;
            default:
                return super.c();
        }
    }

    @Override
    public final Animator e() {
        switch (this.a) {
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                boolean z = profileActivity.X1;
                profileActivity.X1 = !z;
                if (z) {
                    xta xtaVar = profileActivity.U0;
                    xtaVar.e.clearFocus();
                    am.w1(xtaVar.e);
                }
                if (profileActivity.X1) {
                    profileActivity.U0.getSearchField().setText("");
                }
                return profileActivity.w3(profileActivity.X1);
            default:
                return super.e();
        }
    }

    @Override
    public final void f() {
        switch (this.a) {
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.b;
                z4d z4dVar = wallpapersListActivity.I;
                z4dVar.n = null;
                z4dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(jh6.M0(2131745472, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        y35 y35Var;
        byte b = this.a;
        ao4 ao4Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                p30 p30Var = (p30) obj;
                if (p30Var.m1) {
                    p30Var.l1 = false;
                    p30Var.m1 = false;
                    p30Var.p0 = true;
                    p30Var.p1.E(null);
                    t7 t7Var = p30Var.Z1;
                    if (t7Var != null) {
                        t7Var.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fh1 fh1Var = (fh1) obj;
                fh1Var.x0 = "";
                fh1Var.J.setVisibility(0);
                if (fh1Var.V) {
                    fh1Var.V = false;
                    fh1Var.Y0(true);
                    return;
                }
                return;
            case 2:
                h52 h52Var = (h52) obj;
                h52Var.n0 = false;
                h52Var.S.setVisibility(0);
                v42 v42Var = h52Var.K;
                df9 adapter = v42Var.getAdapter();
                z42 z42Var = h52Var.M;
                if (adapter != z42Var) {
                    v42Var.setAdapter(z42Var);
                    int i = h52Var.o0;
                    if (i != -1 && i < z42Var.b()) {
                        h52Var.Q.g1(h52Var.o0, h52Var.p0);
                    }
                }
                h52Var.o0 = -1;
                z42Var.f();
                h52Var.P.Y(null, true);
                return;
            case 3:
                i62 i62Var = (i62) obj;
                i62Var.u0 = false;
                i62Var.v0 = false;
                i62Var.i0.G(null);
                i62Var.x0();
                i62Var.g0.setVisibility(0);
                i62Var.e0.setVisibility(0);
                i62Var.h0.setVisibility(8);
                i62Var.L.setVisibility(8);
                i62Var.y0();
                return;
            case 4:
                kc2 kc2Var = (kc2) obj;
                kc2Var.e.F(null);
                kc2Var.O = false;
                kc2Var.b.setAdapter(kc2Var.a);
                kc2Var.a.f();
                kc2Var.b.setFastScrollVisible(true);
                kc2Var.b.setVerticalScrollBarEnabled(false);
                kc2Var.d.setShowAtCenter(false);
                kc2Var.d.b();
                return;
            case 5:
                zh2 zh2Var = (zh2) obj;
                zh2Var.e.F(null);
                zh2Var.o1 = false;
                bv bvVar = zh2Var.c;
                bvVar.X1 = false;
                bvVar.Y1 = false;
                bvVar.setAdapter(zh2Var.a);
                zh2Var.a.f();
                zh2Var.c.setFastScrollVisible(true);
                zh2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                aj2 aj2Var = (aj2) obj;
                aj2Var.n = null;
                ya yaVar = aj2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.h.G(null);
                contactsActivity.c0 = null;
                contactsActivity.E = false;
                contactsActivity.y = false;
                contactsActivity.d.setAdapter(contactsActivity.b);
                contactsActivity.d.setSectionsType(1);
                contactsActivity.b.f();
                contactsActivity.d.setFastScrollVisible(true);
                contactsActivity.d.setVerticalScrollBarEnabled(false);
                contactsActivity.f0();
                return;
            case 8:
                o03 o03Var = (o03) obj;
                z42 z42Var2 = o03Var.d;
                z42Var2.getClass();
                z42Var2.e = null;
                o03Var.f = false;
                o03Var.e = false;
                o03Var.a.setAdapter(o03Var.c);
                o03Var.a.setFastScrollVisible(true);
                return;
            case 9:
                ki3 ki3Var = (ki3) obj;
                ki3Var.a.getActionBar().s(false);
                ki3Var.b.getSimpleActionBar().x(false);
                return;
            case 10:
                am3 am3Var = (am3) obj;
                nl3 nl3Var = am3Var.Y;
                if (nl3Var != null) {
                    ArrayList arrayList = nl3Var.H;
                    if (!arrayList.isEmpty() && nl3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((bl4) arrayList.get(i2)).h) {
                                ((el3) nl3Var.J).a((bl4) arrayList.get(i2));
                            }
                        }
                    }
                }
                am3Var.l2 = false;
                am3Var.m2 = false;
                zl3 zl3Var = am3Var.f0[0];
                if (zl3Var != null) {
                    wl3 wl3Var = zl3Var.a;
                    if (am3Var.Y2 == 0) {
                        ao4Var = zl3Var.x;
                    }
                    wl3Var.setEmptyView(ao4Var);
                    am3Var.l5(false, false, true, false);
                }
                am3Var.x5(false, false);
                ru7.e().k(274, Boolean.TRUE);
                am3Var.Y.setCloseButtonVisible(false);
                am3Var.w5(true);
                am3Var.X2();
                y35Var = ((e) am3Var).glassEngine;
                y35Var.g();
                return;
            case 11:
                ((d25) obj).Y0(null);
                return;
            case 12:
                zi5 zi5Var = (zi5) obj;
                if (zi5Var.N) {
                    zi5Var.f.E(null);
                    zi5Var.N = false;
                    zi5Var.d.setAdapter(zi5Var.e);
                    return;
                }
                return;
            case 13:
                ((ux5) obj).d0();
                return;
            case 14:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(null);
                if (languageSelectActivity.b != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                }
                return;
            case 15:
                pi6 pi6Var = (pi6) obj;
                pi6Var.u0 = false;
                pi6Var.v0 = false;
                pi6Var.T.G(null);
                pi6Var.P0();
                xta xtaVar = pi6Var.W;
                if (xtaVar != null) {
                    xtaVar.setVisibility(0);
                }
                pi6Var.R.setVisibility(0);
                pi6Var.P.setVisibility(0);
                pi6Var.S.setAdapter(null);
                pi6Var.S.setVisibility(8);
                pi6Var.O0(false);
                return;
            case 16:
                a67 a67Var = (a67) ((zv0) obj).b;
                a67Var.y = false;
                a67Var.j(null);
                return;
            case 17:
                ss7 ss7Var = (ss7) obj;
                ss7Var.G = false;
                ss7Var.i0(null);
                ss7Var.k0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(jh6.M0(2131747873, "NoExceptions"));
                notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.b);
                notificationsCustomSettingsActivity.b.f();
                notificationsCustomSettingsActivity.a.setFastScrollVisible(true);
                notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(false);
                notificationsCustomSettingsActivity.c.setShowAtCenter(false);
                return;
            case 19:
            case 20:
            default:
                return;
            case 21:
                sl9 sl9Var = (sl9) obj;
                sl9Var.f = null;
                if (sl9Var.b != null) {
                    sl9Var.d.setVisibility(8);
                    sl9Var.b.setAdapter(sl9Var.a);
                    return;
                }
                return;
            case 22:
                mja mjaVar = (mja) obj;
                mjaVar.a.a(false, true);
                mjaVar.p0(false, true);
                mjaVar.c.h3.O(false);
                return;
            case 23:
                e1c e1cVar = (e1c) obj;
                e1cVar.d = false;
                e1cVar.e = null;
                e1cVar.a.h3.O(true);
                e1cVar.a.z0(0);
                return;
            case 24:
                ((z7c) obj).y0(false);
                return;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.G.setAdapter(wallpapersListActivity.H);
                wallpapersListActivity.G.invalidate();
                wallpapersListActivity.I.E(null, true);
                wallpapersListActivity.K.setSearchFieldCaption(null);
                f();
                return;
        }
    }

    @Override
    public final void i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y20.i():void");
    }

    @Override
    public final void j(bl4 bl4Var) {
        switch (this.a) {
            case 2:
                h52 h52Var = (h52) this.b;
                g52 g52Var = h52Var.P;
                g52Var.S.remove(bl4Var);
                g52Var.Y(h52Var.R.getSearchField().getText().toString(), false);
                g52Var.a0(null, null, true);
                return;
            case 24:
            default:
                return;
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                fh1 fh1Var = (fh1) obj;
                fh1Var.V = true;
                fh1Var.x0 = editTextBoldCursor.getText().toString();
                fh1Var.Y0(true);
                return;
            case 19:
                dh8 dh8Var = (dh8) obj;
                dh8Var.a.getActionBar().G();
                dh8Var.b.getActionBar().G();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ye9 ye9Var;
        int b;
        bv bvVar;
        hl3 hl3Var;
        v4a v4aVar;
        df9 df9Var;
        byte b2 = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                int length = editTextBoldCursor.length();
                p30 p30Var = (p30) obj;
                o30 o30Var = p30Var.p1;
                if (length > 0) {
                    o30Var.E(editTextBoldCursor.getText().toString());
                    return;
                }
                p30Var.l1 = false;
                o30Var.E(null);
                return;
            case 1:
            default:
                return;
            case 2:
                ((h52) obj).P.Y(editTextBoldCursor.getText().toString(), false);
                return;
            case 3:
                i62 i62Var = (i62) obj;
                jd jdVar = i62Var.e0;
                bv bvVar2 = i62Var.g0;
                ye9 ye9Var2 = i62Var.h0;
                f62 f62Var = i62Var.i0;
                if (f62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        i62Var.v0 = true;
                        i62Var.N.setShowSearchProgress(true);
                        bvVar2.setVisibility(8);
                        jdVar.setVisibility(8);
                        i62Var.y0();
                        if (ye9Var2.getAdapter() != f62Var) {
                            ye9Var2.setAdapter(f62Var);
                        }
                        ye9Var2.setVisibility(0);
                        i62Var.w0 = f62Var.f.isEmpty();
                        i62Var.x0();
                    } else {
                        bvVar2.setVisibility(0);
                        jdVar.setVisibility(0);
                        ye9Var2.setAdapter(null);
                        i62Var.y0();
                        ye9Var2.setVisibility(8);
                        i62Var.L.setVisibility(8);
                    }
                    f62Var.G(obj2);
                    return;
                }
                return;
            case 4:
                kc2 kc2Var = (kc2) obj;
                if (kc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ye9Var = kc2Var.b) != null) {
                        df9 adapter = ye9Var.getAdapter();
                        jc2 jc2Var = kc2Var.e;
                        if (adapter != jc2Var) {
                            kc2Var.b.setAdapter(jc2Var);
                            kc2Var.e.f();
                            kc2Var.b.setFastScrollVisible(false);
                            kc2Var.b.setVerticalScrollBarEnabled(true);
                            kc2Var.d.b();
                        }
                    }
                    kc2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                zh2 zh2Var = (zh2) obj;
                if (zh2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (zh2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = zh2Var.c.getAdapter().b();
                    }
                    zh2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (bvVar = zh2Var.c) != null) {
                        df9 adapter2 = bvVar.getAdapter();
                        vh2 vh2Var = zh2Var.a;
                        if (adapter2 != vh2Var) {
                            bv bvVar3 = zh2Var.c;
                            bvVar3.X1 = false;
                            bvVar3.Y1 = false;
                            bvVar3.setAdapter(vh2Var);
                            if (b == 0) {
                                zh2Var.D0(0);
                            }
                        }
                    }
                    zh2Var.D1.setVisibility(8);
                    zh2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                aj2 aj2Var = (aj2) obj;
                aj2Var.n = editTextBoldCursor.getText().toString();
                ya yaVar = aj2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (contactsActivity.h != null) {
                    String obj5 = editTextBoldCursor.getText().toString();
                    contactsActivity.c0 = obj5;
                    if (!obj5.isEmpty()) {
                        contactsActivity.y = true;
                        ye9 ye9Var3 = contactsActivity.d;
                        if (ye9Var3 != null) {
                            ye9Var3.setAdapter(contactsActivity.h);
                            contactsActivity.d.setSectionsType(0);
                            contactsActivity.h.f();
                            contactsActivity.d.setFastScrollVisible(false);
                            contactsActivity.d.setVerticalScrollBarEnabled(true);
                        }
                        contactsActivity.c.e(true, true);
                        contactsActivity.h.G(obj5);
                        return;
                    }
                    contactsActivity.y = false;
                    contactsActivity.h.G(null);
                    ye9 ye9Var4 = contactsActivity.d;
                    if (ye9Var4 != null) {
                        ye9Var4.setAdapter(contactsActivity.b);
                        contactsActivity.d.setSectionsType(1);
                        contactsActivity.d.setFastScrollVisible(true);
                        contactsActivity.d.setVerticalScrollBarEnabled(false);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                String obj6 = editTextBoldCursor.getText().toString();
                boolean isEmpty = TextUtils.isEmpty(obj6);
                o03 o03Var = (o03) obj;
                z42 z42Var = o03Var.d;
                if (isEmpty) {
                    z42Var.getClass();
                    z42Var.e = null;
                    o03Var.e = false;
                    o03Var.a.setAdapter(o03Var.c);
                    o03Var.a.setFastScrollVisible(true);
                    return;
                }
                z42Var.getClass();
                if (obj6 == null) {
                    z42Var.e = null;
                } else {
                    try {
                        Timer timer = (Timer) z42Var.h;
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    z42Var.h = timer2;
                    timer2.schedule(new m03(z42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    o03Var.e = true;
                    return;
                }
                return;
            case 9:
                ki3 ki3Var = (ki3) obj;
                ki3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ki3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                am3 am3Var = (am3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((hl3Var = am3Var.D0) != null && (v4aVar = hl3Var.e0) != null && v4aVar.M()) || am3Var.v3 || am3Var.L)) {
                    am3Var.m2 = true;
                    if (!am3Var.s3) {
                        am3Var.l5(true, false, true, false);
                    }
                }
                hl3 hl3Var2 = am3Var.D0;
                if (hl3Var2 != null) {
                    View currentView = hl3Var2.getCurrentView();
                    boolean z2 = !hl3Var2.h0;
                    if (!TextUtils.isEmpty(hl3Var2.N0)) {
                        z = z2;
                    }
                    hl3Var2.N0 = obj7;
                    hl3Var2.O(currentView, hl3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((d25) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                zi5 zi5Var = (zi5) obj;
                zi5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != zi5Var.N) {
                    zi5Var.N = z3;
                    ye9 ye9Var5 = zi5Var.d;
                    if (ye9Var5 != null) {
                        if (!isEmpty2) {
                            df9Var = zi5Var.f;
                        } else {
                            df9Var = zi5Var.e;
                        }
                        ye9Var5.setAdapter(df9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ux5 ux5Var = (ux5) obj;
                if (editTextBoldCursor.length() != 0) {
                    ux5Var.y = true;
                    rx5 rx5Var = ux5Var.s;
                    if (!rx5Var.h) {
                        rx5Var.h = true;
                        rx5Var.f();
                    }
                    ux5Var.s.E(editTextBoldCursor.getText().toString());
                    ux5Var.h.setFastScrollVisible(false);
                    ux5Var.h.setVerticalScrollBarEnabled(true);
                    ux5Var.r.e(true, true);
                    ux5Var.r.setStickerType(1);
                    ux5Var.r.d.setText(jh6.M0(2131747829, null));
                    ux5Var.r.e.setText(jh6.M0(2131745463, null));
                    return;
                }
                ux5Var.d0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(obj9);
                int length2 = obj9.length();
                ye9 ye9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ye9Var6 != null) {
                        ye9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (ye9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                pi6 pi6Var = (pi6) obj;
                if (pi6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        pi6Var.v0 = true;
                        pi6Var.r.setShowSearchProgress(true);
                        xta xtaVar = pi6Var.W;
                        if (xtaVar != null) {
                            xtaVar.setVisibility(8);
                        }
                        pi6Var.R.setVisibility(8);
                        pi6Var.P.setVisibility(8);
                        df9 adapter3 = pi6Var.S.getAdapter();
                        f62 f62Var2 = pi6Var.T;
                        if (adapter3 != f62Var2) {
                            pi6Var.S.setAdapter(f62Var2);
                        }
                        pi6Var.S.setVisibility(0);
                        if (pi6Var.T.b() != 0) {
                            z = false;
                        }
                        pi6Var.w0 = z;
                    } else {
                        xta xtaVar2 = pi6Var.W;
                        if (xtaVar2 != null) {
                            xtaVar2.setVisibility(0);
                        }
                        pi6Var.R.setVisibility(0);
                        pi6Var.P.setVisibility(0);
                        pi6Var.S.setAdapter(null);
                        pi6Var.S.setVisibility(8);
                    }
                    pi6Var.P0();
                    pi6Var.Q0();
                    pi6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((a67) ((zv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((ss7) obj).i0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(jh6.M0(2131747829, "NoResult"));
                        notificationsCustomSettingsActivity.c.b();
                        notificationsCustomSettingsActivity.a.setAdapter(notificationsCustomSettingsActivity.d);
                        notificationsCustomSettingsActivity.d.f();
                        notificationsCustomSettingsActivity.a.setFastScrollVisible(false);
                        notificationsCustomSettingsActivity.a.setVerticalScrollBarEnabled(true);
                    }
                    notificationsCustomSettingsActivity.d.F(obj11);
                    return;
                }
                return;
            case 19:
                dh8 dh8Var = (dh8) obj;
                dh8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                dh8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                sl9 sl9Var = (sl9) obj;
                if (obj12 == null) {
                    sl9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = sl9Var.f;
                    if (arrayList == null) {
                        sl9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < sl9Var.h.size(); i++) {
                        zcc zccVar = (zcc) sl9Var.h.get(i);
                        if (zccVar.d.startsWith(lowerCase)) {
                            sl9Var.f.add(0, zccVar);
                        } else if (zccVar.d.contains(lowerCase)) {
                            sl9Var.f.add(zccVar);
                        }
                    }
                    sl9Var.c.f();
                }
                int length3 = obj12.length();
                ye9 ye9Var7 = sl9Var.b;
                if (length3 != 0) {
                    if (ye9Var7 != null) {
                        ye9Var7.setAdapter(sl9Var.c);
                        return;
                    }
                    return;
                } else if (ye9Var7 != null) {
                    sl9Var.d.setVisibility(8);
                    sl9Var.b.setAdapter(sl9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((mja) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                e1c e1cVar = (e1c) obj;
                e1cVar.e = editTextBoldCursor.getText().toString();
                e1cVar.a.h3.O(true);
                e1cVar.a.z0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                v7c v7cVar = ((z7c) obj).s0;
                if (!v7cVar.e0.equals(obj13)) {
                    v7cVar.L(v7cVar.e[0], v7cVar.getCurrentPosition(), obj13, false);
                    return;
                }
                return;
            case 25:
                ((WallpapersListActivity) obj).I.E(editTextBoldCursor.getText().toString(), false);
                return;
        }
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r(bl4 bl4Var) {
    }
}
