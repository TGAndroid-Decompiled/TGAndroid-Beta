package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ze3 extends LinearLayout implements otb {
    public int E;
    public final mub a;
    public u86 b;
    public final cg2 c;
    public final k79 d;
    public final pqb e;
    public final pqb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public vtb w;
    public boolean x;
    public eg0 y;

    public ze3(Context context, e eVar, int i) {
        super(context);
        int i2;
        u86 u86Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, sye.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        cg2 cg2Var = new cg2(currentAccount, 0L, null, i2);
        this.c = cg2Var;
        mub mubVar = new mub(getContext(), null, (byte) 5);
        this.a = mubVar;
        mubVar.setAdapter(cg2Var);
        mubVar.setSelectorDrawableColor(0);
        mubVar.setClipChildren(false);
        mubVar.setClipToPadding(false);
        mubVar.setHasFixedSize(true);
        mubVar.setItemAnimator(null);
        mubVar.setNestedScrollingEnabled(false);
        b();
        mubVar.setFocusable(false);
        mubVar.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        mubVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        kn4 kn4Var = new kn4(getContext(), null);
        kn4Var.setViewType(14);
        kn4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(kn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(mubVar, sye.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(kn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(mubVar, sye.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        mubVar.setEmptyView(kn4Var);
        mubVar.X1 = true;
        mubVar.Y1 = false;
        if (i == 0) {
            k79 k79Var = new k79(2131624237, ol.M(28.0f), ol.M(28.0f), true, null);
            this.d = k79Var;
            k79Var.h = true;
            k79Var.a0 = true;
            k79Var.j();
            pqb pqbVar = new pqb(context);
            this.e = pqbVar;
            int i3 = wtb.i6;
            eg0 f0 = wtb.f0(wtb.w0(null, i3, false), 2, -1);
            qub M = uub.M(i3);
            pqbVar.setBackground(f0);
            uub.j(pqbVar, f0, null, M, null);
            addView(pqbVar, sye.c(-2.0f, -1));
            pqb pqbVar2 = new pqb(context);
            this.f = pqbVar2;
            pqbVar2.o(2131232105, of6.M0(2131745206, null), false);
            addView(pqbVar2, sye.c(-2.0f, -1));
            pqbVar.setOnClickListener(new xe3(this, eVar, (byte) 0));
            k79Var.h = true;
            pqbVar2.setOnClickListener(new r91(eVar, (byte) 27));
            if (!wtb.i1()) {
                k79Var.I(k79Var.e[0] - 1);
                pqbVar.p(of6.M0(2131745182, null), k79Var, true);
                pqbVar.x += 2;
            } else {
                pqbVar.p(of6.M0(2131745181, null), k79Var, true);
                pqbVar.x += 2;
            }
        }
        if (!gw6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(gw6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                h14 h14Var = new h14(eVar.getCurrentAccount());
                h14Var.e = "🎨";
                h14Var.c = zub.d("🎨");
                h14Var.d = TLRPC.ChatTheme.ofEmoticon(h14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && wtb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = wtb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    vtb O0 = wtb.O0(string);
                    if (O0 == null) {
                        i4 = 99;
                        string = "Blue";
                    } else {
                        i4 = O0.Z;
                    }
                    sharedPreferences.edit().putString("lastDayCustomTheme", string).apply();
                }
                if (i4 != -1) {
                    str = string;
                    i5 = i4;
                }
                String string2 = sharedPreferences.getString("lastDarkCustomTheme", null);
                int i6 = sharedPreferences.getInt("lastDarkCustomThemeAccentId", -1);
                String str2 = "Dark Blue";
                if (string2 != null && wtb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = wtb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    vtb O02 = wtb.O0(string2);
                    if (O02 == null) {
                        i6 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i6 = O02.Z;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                }
                if (i6 == -1) {
                    i6 = 0;
                } else {
                    str2 = string2;
                }
                g14 g14Var = new g14();
                g14Var.a = wtb.O0(str);
                g14Var.e = i5;
                h14Var.f.add(g14Var);
                h14Var.f.add(null);
                g14 g14Var2 = new g14();
                g14Var2.a = wtb.O0(str2);
                g14Var2.e = i6;
                h14Var.f.add(g14Var2);
                h14Var.f.add(null);
                h14Var.m(eVar.getCurrentAccount());
                dg2 dg2Var = new dg2(h14Var);
                dg2Var.c = wtb.i1() ? 0 : 2;
                arrayList.add(dg2Var);
            }
            cg2Var.d = arrayList;
            cg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (u86Var = this.b) != null) {
            u86Var.g1(i7, ol.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = wtb.I;
        this.x = wtb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (wtb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (wtb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (wtb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (wtb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (wtb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!wtb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (wtb.i1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        cg2 cg2Var = this.c;
        if (cg2Var.d != null) {
            int i = 0;
            while (true) {
                int size = cg2Var.d.size();
                arrayList = cg2Var.d;
                if (i >= size) {
                    break;
                }
                ((dg2) arrayList.get(i)).c = this.r;
                i++;
            }
            cg2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = ol.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        mub mubVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            u86 u86Var = this.b;
            if (u86Var instanceof l95) {
                ((l95) u86Var).x1(i);
            } else {
                mubVar.setHasFixedSize(false);
                getContext();
                l95 l95Var = new l95(i);
                l95Var.O = new ye3((byte) 0);
                this.b = l95Var;
                mubVar.setLayoutManager(l95Var);
            }
        } else if (this.b == null) {
            getContext();
            u86 u86Var2 = new u86(0, false);
            this.b = u86Var2;
            mubVar.setLayoutManager(u86Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        cg2 cg2Var = this.c;
        if (cg2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= cg2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).b;
            vtb i2 = ((dg2) cg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (wtb.I.a.equals(wtb.q0(tL_theme.settings.get(((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = wtb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    utb utbVar = (utb) longSparseArray.get(tL_theme.id);
                    if (utbVar != null && utbVar.a == wtb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (wtb.I.a.equals(i2.k())) {
                        if (((g14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).e == wtb.I.Z) {
                            this.h = i;
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
                i++;
            }
        }
        if (this.h == -1 && this.n != 3) {
            this.h = cg2Var.d.size() - 1;
        }
        for (int i3 = 0; i3 < cg2Var.d.size(); i3++) {
            dg2 dg2Var = (dg2) cg2Var.d.get(i3);
            if (i3 == this.h) {
                z = true;
            } else {
                z = false;
            }
            dg2Var.d = z;
        }
        cg2Var.E(this.h);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        b();
        super.onMeasure(i, i2);
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        updateColors();
    }

    @Override
    public final void updateColors() {
        vtb vtbVar;
        k79 k79Var;
        int i;
        int i2;
        if (this.c != null && (vtbVar = this.w) != null && (vtbVar != wtb.I || this.x != wtb.i1())) {
            a();
            if (this.e != null && (k79Var = this.d) != null) {
                if (!k79Var.l0) {
                    k79 k79Var2 = this.d;
                    if (wtb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    k79Var2.I(i2);
                }
                pqb pqbVar = this.e;
                if (wtb.i1()) {
                    i = 2131745181;
                } else {
                    i = 2131745182;
                }
                pqbVar.p(of6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            k79 k79Var3 = this.d;
            if (k79Var3 != null) {
                k79Var3.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            pqb pqbVar2 = this.e;
            if (pqbVar2 != null) {
                wtb.F1(pqbVar2.getBackground(), wtb.w0(null, wtb.i6, false), true);
                this.e.g(-1, wtb.q6);
            }
            if (this.f != null) {
                int w0 = wtb.w0(null, wtb.d6, false);
                int w02 = wtb.w0(null, wtb.i6, false);
                eg0 eg0Var = this.y;
                if (np8.A(eg0Var) && this.f.getBackground() == eg0Var && eg0Var.getNumberOfLayers() > 0 && (eg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) eg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        eg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    pqb pqbVar3 = this.f;
                    eg0 g0 = wtb.g0(w0, w02);
                    this.y = g0;
                    pqbVar3.setBackground(g0);
                    this.E = w02;
                }
                pqb pqbVar4 = this.f;
                int i3 = wtb.q6;
                pqbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
