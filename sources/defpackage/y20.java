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
                nm3 nm3Var = (nm3) obj;
                t7 t7Var = nm3Var.F1;
                if (t7Var != null) {
                    t7Var.setVisibility(0);
                }
                if (nm3Var.p2 != null) {
                    nm3Var.finishFragment();
                    return false;
                }
                return true;
            case 19:
                ((ei8) obj).finishFragment();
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
                nm3 nm3Var = (nm3) this.b;
                aVar = ((e) nm3Var).actionBar;
                if (!aVar.C() && nm3Var.X3 == null) {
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
                    fva fvaVar = profileActivity.U0;
                    fvaVar.e.clearFocus();
                    bm.w1(fvaVar.e);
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
                s6d s6dVar = wallpapersListActivity.I;
                s6dVar.n = null;
                s6dVar.E(null, true);
                wallpapersListActivity.K.setSearchFieldHint(fi6.M0(2131745456, null));
                return;
            default:
                return;
        }
    }

    @Override
    public final void h() {
        j45 j45Var;
        byte b = this.a;
        oo4 oo4Var = null;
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
                ih1 ih1Var = (ih1) obj;
                ih1Var.x0 = "";
                ih1Var.J.setVisibility(0);
                if (ih1Var.V) {
                    ih1Var.V = false;
                    ih1Var.Y0(true);
                    return;
                }
                return;
            case 2:
                h52 h52Var = (h52) obj;
                h52Var.n0 = false;
                h52Var.S.setVisibility(0);
                v42 v42Var = h52Var.K;
                fg9 adapter = v42Var.getAdapter();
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
                i62Var.y0();
                i62Var.g0.setVisibility(0);
                i62Var.e0.setVisibility(0);
                i62Var.h0.setVisibility(8);
                i62Var.L.setVisibility(8);
                i62Var.z0();
                return;
            case 4:
                pc2 pc2Var = (pc2) obj;
                pc2Var.e.F(null);
                pc2Var.O = false;
                pc2Var.b.setAdapter(pc2Var.a);
                pc2Var.a.f();
                pc2Var.b.setFastScrollVisible(true);
                pc2Var.b.setVerticalScrollBarEnabled(false);
                pc2Var.d.setShowAtCenter(false);
                pc2Var.d.b();
                return;
            case 5:
                ji2 ji2Var = (ji2) obj;
                ji2Var.e.F(null);
                ji2Var.o1 = false;
                cv cvVar = ji2Var.c;
                cvVar.X1 = false;
                cvVar.Y1 = false;
                cvVar.setAdapter(ji2Var.a);
                ji2Var.a.f();
                ji2Var.c.setFastScrollVisible(true);
                ji2Var.c.setVerticalScrollBarEnabled(false);
                return;
            case 6:
                mj2 mj2Var = (mj2) obj;
                mj2Var.n = null;
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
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
                b13 b13Var = (b13) obj;
                z42 z42Var2 = b13Var.d;
                z42Var2.getClass();
                z42Var2.e = null;
                b13Var.f = false;
                b13Var.e = false;
                b13Var.a.setAdapter(b13Var.c);
                b13Var.a.setFastScrollVisible(true);
                return;
            case 9:
                wi3 wi3Var = (wi3) obj;
                wi3Var.a.getActionBar().r(false);
                wi3Var.b.getSimpleActionBar().x(false);
                return;
            case 10:
                nm3 nm3Var = (nm3) obj;
                am3 am3Var = nm3Var.Y;
                if (am3Var != null) {
                    ArrayList arrayList = am3Var.H;
                    if (!arrayList.isEmpty() && am3Var.J != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            if (((nl4) arrayList.get(i2)).h) {
                                ((rl3) am3Var.J).a((nl4) arrayList.get(i2));
                            }
                        }
                    }
                }
                nm3Var.l2 = false;
                nm3Var.m2 = false;
                mm3 mm3Var = nm3Var.f0[0];
                if (mm3Var != null) {
                    jm3 jm3Var = mm3Var.a;
                    if (nm3Var.Y2 == 0) {
                        oo4Var = mm3Var.x;
                    }
                    jm3Var.setEmptyView(oo4Var);
                    nm3Var.l5(false, false, true, false);
                }
                nm3Var.x5(false, false);
                ov7.e().k(274, Boolean.TRUE);
                nm3Var.Y.setCloseButtonVisible(false);
                nm3Var.w5(true);
                nm3Var.X2();
                j45Var = ((e) nm3Var).glassEngine;
                j45Var.g();
                return;
            case 11:
                ((r25) obj).Y0(null);
                return;
            case 12:
                uj5 uj5Var = (uj5) obj;
                if (uj5Var.N) {
                    uj5Var.f.E(null);
                    uj5Var.N = false;
                    uj5Var.d.setAdapter(uj5Var.e);
                    return;
                }
                return;
            case 13:
                ((qy5) obj).d0();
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
                lj6 lj6Var = (lj6) obj;
                lj6Var.u0 = false;
                lj6Var.v0 = false;
                lj6Var.T.G(null);
                lj6Var.P0();
                fva fvaVar = lj6Var.W;
                if (fvaVar != null) {
                    fvaVar.setVisibility(0);
                }
                lj6Var.R.setVisibility(0);
                lj6Var.P.setVisibility(0);
                lj6Var.S.setAdapter(null);
                lj6Var.S.setVisibility(8);
                lj6Var.O0(false);
                return;
            case 16:
                v67 v67Var = (v67) ((zv0) obj).b;
                v67Var.y = false;
                v67Var.j(null);
                return;
            case 17:
                pt7 pt7Var = (pt7) obj;
                pt7Var.G = false;
                pt7Var.i0(null);
                pt7Var.k0();
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                notificationsCustomSettingsActivity.d.F(null);
                notificationsCustomSettingsActivity.f = false;
                notificationsCustomSettingsActivity.c.setText(fi6.M0(2131747857, "NoExceptions"));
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
                vm9 vm9Var = (vm9) obj;
                vm9Var.f = null;
                if (vm9Var.b != null) {
                    vm9Var.d.setVisibility(8);
                    vm9Var.b.setAdapter(vm9Var.a);
                    return;
                }
                return;
            case 22:
                wka wkaVar = (wka) obj;
                wkaVar.a.a(false, true);
                wkaVar.p0(false, true);
                wkaVar.c.h3.O(false);
                return;
            case 23:
                w2c w2cVar = (w2c) obj;
                w2cVar.d = false;
                w2cVar.e = null;
                w2cVar.a.h3.O(true);
                w2cVar.a.A0(0);
                return;
            case 24:
                ((s9c) obj).y0(false);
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
    public final void j(nl4 nl4Var) {
        switch (this.a) {
            case 2:
                h52 h52Var = (h52) this.b;
                g52 g52Var = h52Var.P;
                g52Var.S.remove(nl4Var);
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
                ih1 ih1Var = (ih1) obj;
                ih1Var.V = true;
                ih1Var.x0 = editTextBoldCursor.getText().toString();
                ih1Var.Y0(true);
                return;
            case 19:
                ei8 ei8Var = (ei8) obj;
                ei8Var.a.getActionBar().H();
                ei8Var.b.getActionBar().H();
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ag9 ag9Var;
        int b;
        cv cvVar;
        ul3 ul3Var;
        z5a z5aVar;
        fg9 fg9Var;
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
                kd kdVar = i62Var.e0;
                cv cvVar2 = i62Var.g0;
                ag9 ag9Var2 = i62Var.h0;
                f62 f62Var = i62Var.i0;
                if (f62Var != null) {
                    String obj2 = editTextBoldCursor.getText().toString();
                    if (obj2.length() != 0) {
                        i62Var.v0 = true;
                        i62Var.N.setShowSearchProgress(true);
                        cvVar2.setVisibility(8);
                        kdVar.setVisibility(8);
                        i62Var.z0();
                        if (ag9Var2.getAdapter() != f62Var) {
                            ag9Var2.setAdapter(f62Var);
                        }
                        ag9Var2.setVisibility(0);
                        i62Var.w0 = f62Var.f.isEmpty();
                        i62Var.y0();
                    } else {
                        cvVar2.setVisibility(0);
                        kdVar.setVisibility(0);
                        ag9Var2.setAdapter(null);
                        i62Var.z0();
                        ag9Var2.setVisibility(8);
                        i62Var.L.setVisibility(8);
                    }
                    f62Var.G(obj2);
                    return;
                }
                return;
            case 4:
                pc2 pc2Var = (pc2) obj;
                if (pc2Var.e != null) {
                    String obj3 = editTextBoldCursor.getText().toString();
                    if (obj3.length() != 0 && (ag9Var = pc2Var.b) != null) {
                        fg9 adapter = ag9Var.getAdapter();
                        oc2 oc2Var = pc2Var.e;
                        if (adapter != oc2Var) {
                            pc2Var.b.setAdapter(oc2Var);
                            pc2Var.e.f();
                            pc2Var.b.setFastScrollVisible(false);
                            pc2Var.b.setVerticalScrollBarEnabled(true);
                            pc2Var.d.b();
                        }
                    }
                    pc2Var.e.F(obj3);
                    return;
                }
                return;
            case 5:
                ji2 ji2Var = (ji2) obj;
                if (ji2Var.e != null) {
                    String obj4 = editTextBoldCursor.getText().toString();
                    if (ji2Var.c.getAdapter() == null) {
                        b = 0;
                    } else {
                        b = ji2Var.c.getAdapter().b();
                    }
                    ji2Var.e.F(obj4);
                    if (TextUtils.isEmpty(obj4) && (cvVar = ji2Var.c) != null) {
                        fg9 adapter2 = cvVar.getAdapter();
                        fi2 fi2Var = ji2Var.a;
                        if (adapter2 != fi2Var) {
                            cv cvVar3 = ji2Var.c;
                            cvVar3.X1 = false;
                            cvVar3.Y1 = false;
                            cvVar3.setAdapter(fi2Var);
                            if (b == 0) {
                                ji2Var.D0(0);
                            }
                        }
                    }
                    ji2Var.D1.setVisibility(8);
                    ji2Var.C1.setVisibility(0);
                    return;
                }
                return;
            case 6:
                mj2 mj2Var = (mj2) obj;
                mj2Var.n = editTextBoldCursor.getText().toString();
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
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
                        ag9 ag9Var3 = contactsActivity.d;
                        if (ag9Var3 != null) {
                            ag9Var3.setAdapter(contactsActivity.h);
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
                    ag9 ag9Var4 = contactsActivity.d;
                    if (ag9Var4 != null) {
                        ag9Var4.setAdapter(contactsActivity.b);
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
                b13 b13Var = (b13) obj;
                z42 z42Var = b13Var.d;
                if (isEmpty) {
                    z42Var.getClass();
                    z42Var.e = null;
                    b13Var.e = false;
                    b13Var.a.setAdapter(b13Var.c);
                    b13Var.a.setFastScrollVisible(true);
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
                        zf4.g(e, true);
                    }
                    Timer timer2 = new Timer();
                    z42Var.h = timer2;
                    timer2.schedule(new z03(z42Var, obj6, (byte) 0), 100L, 300L);
                }
                if (obj6.length() != 0) {
                    b13Var.e = true;
                    return;
                }
                return;
            case 9:
                wi3 wi3Var = (wi3) obj;
                wi3Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                wi3Var.b.getSimpleActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 10:
                nm3 nm3Var = (nm3) obj;
                String obj7 = editTextBoldCursor.getText().toString();
                if (!obj7.isEmpty() || (((ul3Var = nm3Var.D0) != null && (z5aVar = ul3Var.e0) != null && z5aVar.M()) || nm3Var.v3 || nm3Var.L)) {
                    nm3Var.m2 = true;
                    if (!nm3Var.s3) {
                        nm3Var.l5(true, false, true, false);
                    }
                }
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null) {
                    View currentView = ul3Var2.getCurrentView();
                    boolean z2 = !ul3Var2.h0;
                    if (!TextUtils.isEmpty(ul3Var2.N0)) {
                        z = z2;
                    }
                    ul3Var2.N0 = obj7;
                    ul3Var2.P(currentView, ul3Var2.getCurrentPosition(), obj7, z);
                    return;
                }
                return;
            case 11:
                ((r25) obj).Y0(editTextBoldCursor.getText().toString());
                return;
            case 12:
                String obj8 = editTextBoldCursor.getText().toString();
                uj5 uj5Var = (uj5) obj;
                uj5Var.f.E(obj8);
                boolean isEmpty2 = TextUtils.isEmpty(obj8);
                boolean z3 = !isEmpty2;
                if (z3 != uj5Var.N) {
                    uj5Var.N = z3;
                    ag9 ag9Var5 = uj5Var.d;
                    if (ag9Var5 != null) {
                        if (!isEmpty2) {
                            fg9Var = uj5Var.f;
                        } else {
                            fg9Var = uj5Var.e;
                        }
                        ag9Var5.setAdapter(fg9Var);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                qy5 qy5Var = (qy5) obj;
                if (editTextBoldCursor.length() != 0) {
                    qy5Var.y = true;
                    ny5 ny5Var = qy5Var.s;
                    if (!ny5Var.h) {
                        ny5Var.h = true;
                        ny5Var.f();
                    }
                    qy5Var.s.E(editTextBoldCursor.getText().toString());
                    qy5Var.h.setFastScrollVisible(false);
                    qy5Var.h.setVerticalScrollBarEnabled(true);
                    qy5Var.r.e(true, true);
                    qy5Var.r.setStickerType(1);
                    qy5Var.r.d.setText(fi6.M0(2131747813, null));
                    qy5Var.r.e.setText(fi6.M0(2131745447, null));
                    return;
                }
                qy5Var.d0();
                return;
            case 14:
                String obj9 = editTextBoldCursor.getText().toString();
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj;
                languageSelectActivity.n0(obj9);
                int length2 = obj9.length();
                ag9 ag9Var6 = languageSelectActivity.b;
                if (length2 != 0) {
                    if (ag9Var6 != null) {
                        ag9Var6.setAdapter(languageSelectActivity.c);
                        return;
                    }
                    return;
                } else if (ag9Var6 != null) {
                    languageSelectActivity.d.setVisibility(8);
                    languageSelectActivity.b.setAdapter(languageSelectActivity.a);
                    return;
                } else {
                    return;
                }
            case 15:
                lj6 lj6Var = (lj6) obj;
                if (lj6Var.T != null) {
                    String obj10 = editTextBoldCursor.getText().toString();
                    if (obj10.length() != 0) {
                        lj6Var.v0 = true;
                        lj6Var.r.setShowSearchProgress(true);
                        fva fvaVar = lj6Var.W;
                        if (fvaVar != null) {
                            fvaVar.setVisibility(8);
                        }
                        lj6Var.R.setVisibility(8);
                        lj6Var.P.setVisibility(8);
                        fg9 adapter3 = lj6Var.S.getAdapter();
                        f62 f62Var2 = lj6Var.T;
                        if (adapter3 != f62Var2) {
                            lj6Var.S.setAdapter(f62Var2);
                        }
                        lj6Var.S.setVisibility(0);
                        if (lj6Var.T.b() != 0) {
                            z = false;
                        }
                        lj6Var.w0 = z;
                    } else {
                        fva fvaVar2 = lj6Var.W;
                        if (fvaVar2 != null) {
                            fvaVar2.setVisibility(0);
                        }
                        lj6Var.R.setVisibility(0);
                        lj6Var.P.setVisibility(0);
                        lj6Var.S.setAdapter(null);
                        lj6Var.S.setVisibility(8);
                    }
                    lj6Var.P0();
                    lj6Var.Q0();
                    lj6Var.T.G(obj10);
                    return;
                }
                return;
            case 16:
                ((v67) ((zv0) obj).b).j(editTextBoldCursor.getText().toString());
                return;
            case 17:
                ((pt7) obj).i0(editTextBoldCursor.getText().toString().trim());
                return;
            case 18:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (notificationsCustomSettingsActivity.d != null) {
                    String obj11 = editTextBoldCursor.getText().toString();
                    if (obj11.length() != 0 && notificationsCustomSettingsActivity.a != null) {
                        notificationsCustomSettingsActivity.c.setText(fi6.M0(2131747813, "NoResult"));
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
                ei8 ei8Var = (ei8) obj;
                ei8Var.a.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                ei8Var.b.getActionBar().setSearchFieldText(editTextBoldCursor.getText().toString());
                return;
            case 20:
                ((ProfileActivity) obj).e.J(editTextBoldCursor.getText().toString().toLowerCase());
                return;
            case 21:
                String obj12 = editTextBoldCursor.getText().toString();
                vm9 vm9Var = (vm9) obj;
                if (obj12 == null) {
                    vm9Var.f = null;
                } else {
                    String lowerCase = obj12.trim().toLowerCase();
                    ArrayList arrayList = vm9Var.f;
                    if (arrayList == null) {
                        vm9Var.f = new ArrayList();
                    } else {
                        arrayList.clear();
                    }
                    for (int i = 0; i < vm9Var.h.size(); i++) {
                        sec secVar = (sec) vm9Var.h.get(i);
                        if (secVar.d.startsWith(lowerCase)) {
                            vm9Var.f.add(0, secVar);
                        } else if (secVar.d.contains(lowerCase)) {
                            vm9Var.f.add(secVar);
                        }
                    }
                    vm9Var.c.f();
                }
                int length3 = obj12.length();
                ag9 ag9Var7 = vm9Var.b;
                if (length3 != 0) {
                    if (ag9Var7 != null) {
                        ag9Var7.setAdapter(vm9Var.c);
                        return;
                    }
                    return;
                } else if (ag9Var7 != null) {
                    vm9Var.d.setVisibility(8);
                    vm9Var.b.setAdapter(vm9Var.a);
                    return;
                } else {
                    return;
                }
            case 22:
                ((wka) obj).f.J(editTextBoldCursor.getText().toString());
                return;
            case 23:
                w2c w2cVar = (w2c) obj;
                w2cVar.e = editTextBoldCursor.getText().toString();
                w2cVar.a.h3.O(true);
                w2cVar.a.A0(0);
                return;
            case 24:
                String obj13 = editTextBoldCursor.getText().toString();
                o9c o9cVar = ((s9c) obj).s0;
                if (!o9cVar.e0.equals(obj13)) {
                    o9cVar.M(o9cVar.e[0], o9cVar.getCurrentPosition(), obj13, false);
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

    private final void r(nl4 nl4Var) {
    }
}
