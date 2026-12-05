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
public final class ze3 extends LinearLayout implements evb {
    public int E;
    public final bwb a;
    public g96 b;
    public final cg2 c;
    public final u89 d;
    public final dsb e;
    public final dsb f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public kvb w;
    public boolean x;
    public fg0 y;

    public ze3(Context context, e eVar, int i) {
        super(context);
        int i2;
        g96 g96Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, j0f.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        cg2 cg2Var = new cg2(currentAccount, 0L, null, i2);
        this.c = cg2Var;
        bwb bwbVar = new bwb(getContext(), null, (byte) 5);
        this.a = bwbVar;
        bwbVar.setAdapter(cg2Var);
        bwbVar.setSelectorDrawableColor(0);
        bwbVar.setClipChildren(false);
        bwbVar.setClipToPadding(false);
        bwbVar.setHasFixedSize(true);
        bwbVar.setItemAnimator(null);
        bwbVar.setNestedScrollingEnabled(false);
        b();
        bwbVar.setFocusable(false);
        bwbVar.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        bwbVar.setOnItemClickListener(new l0(this, eVar, (byte) 11));
        vn4 vn4Var = new vn4(getContext(), null);
        vn4Var.setViewType(14);
        vn4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(vn4Var, j0f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(bwbVar, j0f.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(vn4Var, j0f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(bwbVar, j0f.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        bwbVar.setEmptyView(vn4Var);
        bwbVar.X1 = true;
        bwbVar.Y1 = false;
        if (i == 0) {
            u89 u89Var = new u89(2131624237, pl.M(28.0f), pl.M(28.0f), true, null);
            this.d = u89Var;
            u89Var.h = true;
            u89Var.a0 = true;
            u89Var.j();
            dsb dsbVar = new dsb(context);
            this.e = dsbVar;
            int i3 = lvb.i6;
            fg0 f0 = lvb.f0(lvb.w0(null, i3, false), 2, -1);
            fwb M = jwb.M(i3);
            dsbVar.setBackground(f0);
            jwb.j(dsbVar, f0, null, M, null);
            addView(dsbVar, j0f.c(-2.0f, -1));
            dsb dsbVar2 = new dsb(context);
            this.f = dsbVar2;
            dsbVar2.o(2131232105, ag6.M0(2131745163, null), false);
            addView(dsbVar2, j0f.c(-2.0f, -1));
            dsbVar.setOnClickListener(new xe3(this, eVar, (byte) 0));
            u89Var.h = true;
            dsbVar2.setOnClickListener(new s91(eVar, (byte) 27));
            if (!lvb.i1()) {
                u89Var.I(u89Var.e[0] - 1);
                dsbVar.p(ag6.M0(2131745139, null), u89Var, true);
                dsbVar.x += 2;
            } else {
                dsbVar.p(ag6.M0(2131745138, null), u89Var, true);
                dsbVar.x += 2;
            }
        }
        if (!sw6.d0(eVar.getCurrentAccount()).B0.isEmpty()) {
            ArrayList arrayList = new ArrayList(sw6.d0(eVar.getCurrentAccount()).B0);
            if (i == 0) {
                i14 i14Var = new i14(eVar.getCurrentAccount());
                i14Var.e = "🎨";
                i14Var.c = owb.d("🎨");
                i14Var.d = TLRPC.ChatTheme.ofEmoticon(i14Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && lvb.O0(string) != null) {
                    if (i4 == -1) {
                        i4 = lvb.O0(string).g0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    kvb O0 = lvb.O0(string);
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
                if (string2 != null && lvb.O0(string2) != null) {
                    if (i6 == -1) {
                        i6 = lvb.O0(str).g0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    kvb O02 = lvb.O0(string2);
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
                h14 h14Var = new h14();
                h14Var.a = lvb.O0(str);
                h14Var.e = i5;
                i14Var.f.add(h14Var);
                i14Var.f.add(null);
                h14 h14Var2 = new h14();
                h14Var2.a = lvb.O0(str2);
                h14Var2.e = i6;
                i14Var.f.add(h14Var2);
                i14Var.f.add(null);
                i14Var.m(eVar.getCurrentAccount());
                dg2 dg2Var = new dg2(i14Var);
                dg2Var.c = lvb.i1() ? 0 : 2;
                arrayList.add(dg2Var);
            }
            cg2Var.d = arrayList;
            cg2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (g96Var = this.b) != null) {
            g96Var.g1(i7, pl.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = lvb.I;
        this.x = lvb.i1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (lvb.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (lvb.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (lvb.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (lvb.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (lvb.i1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!lvb.i1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (lvb.i1()) {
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
        Point point = pl.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        bwb bwbVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            g96 g96Var = this.b;
            if (g96Var instanceof v95) {
                ((v95) g96Var).x1(i);
            } else {
                bwbVar.setHasFixedSize(false);
                getContext();
                v95 v95Var = new v95(i);
                v95Var.O = new ye3((byte) 0);
                this.b = v95Var;
                bwbVar.setLayoutManager(v95Var);
            }
        } else if (this.b == null) {
            getContext();
            g96 g96Var2 = new g96(0, false);
            this.b = g96Var2;
            bwbVar.setLayoutManager(g96Var2);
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
            TLRPC.TL_theme tL_theme = ((h14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).b;
            kvb i2 = ((dg2) cg2Var.d.get(i)).a.i(this.r);
            if (tL_theme != null) {
                if (lvb.I.a.equals(lvb.q0(tL_theme.settings.get(((h14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = lvb.I.d0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    jvb jvbVar = (jvb) longSparseArray.get(tL_theme.id);
                    if (jvbVar != null && jvbVar.a == lvb.I.Z) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (i2 != null) {
                    if (lvb.I.a.equals(i2.k())) {
                        if (((h14) ((dg2) cg2Var.d.get(i)).a.f.get(this.r)).e == lvb.I.Z) {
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
        kvb kvbVar;
        u89 u89Var;
        int i;
        int i2;
        if (this.c != null && (kvbVar = this.w) != null && (kvbVar != lvb.I || this.x != lvb.i1())) {
            a();
            if (this.e != null && (u89Var = this.d) != null) {
                if (!u89Var.l0) {
                    u89 u89Var2 = this.d;
                    if (lvb.i1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    u89Var2.I(i2);
                }
                dsb dsbVar = this.e;
                if (lvb.i1()) {
                    i = 2131745138;
                } else {
                    i = 2131745139;
                }
                dsbVar.p(ag6.M0(i, null), this.d, true);
                this.e.x += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            u89 u89Var3 = this.d;
            if (u89Var3 != null) {
                u89Var3.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.q6, false), PorterDuff.Mode.SRC_IN));
            }
            dsb dsbVar2 = this.e;
            if (dsbVar2 != null) {
                lvb.F1(dsbVar2.getBackground(), lvb.w0(null, lvb.i6, false), true);
                this.e.g(-1, lvb.q6);
            }
            if (this.f != null) {
                int w0 = lvb.w0(null, lvb.d6, false);
                int w02 = lvb.w0(null, lvb.i6, false);
                fg0 fg0Var = this.y;
                if (xq8.A(fg0Var) && this.f.getBackground() == fg0Var && fg0Var.getNumberOfLayers() > 0 && (fg0Var.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) fg0Var.getDrawable(0)).setColor(w0);
                    if (w02 != this.E) {
                        this.E = w02;
                        fg0Var.setColor(ColorStateList.valueOf(w02));
                    }
                } else {
                    dsb dsbVar3 = this.f;
                    fg0 g0 = lvb.g0(w0, w02);
                    this.y = g0;
                    dsbVar3.setBackground(g0);
                    this.E = w02;
                }
                dsb dsbVar4 = this.f;
                int i3 = lvb.q6;
                dsbVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
