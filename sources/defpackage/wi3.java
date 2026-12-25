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
public final class wi3 extends LinearLayout implements w6c {
    public int H;
    public final t7c a;
    public bi6 b;
    public final yi2 c;
    public final vi9 d;
    public final w3c e;
    public final w3c f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public c7c w;
    public boolean x;
    public k3a y;

    public wi3(Context context, e eVar, int i) {
        super(context);
        int i2;
        bi6 bi6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, eff.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        yi2 yi2Var = new yi2(currentAccount, 0L, null, i2);
        this.c = yi2Var;
        t7c t7cVar = new t7c(getContext(), null, (byte) 5);
        this.a = t7cVar;
        t7cVar.setAdapter(yi2Var);
        t7cVar.setSelectorDrawableColor(0);
        t7cVar.setClipChildren(false);
        t7cVar.setClipToPadding(false);
        t7cVar.setHasFixedSize(true);
        t7cVar.setItemAnimator(null);
        t7cVar.setNestedScrollingEnabled(false);
        b();
        t7cVar.setFocusable(false);
        t7cVar.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        t7cVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        nt4 nt4Var = new nt4(getContext(), null);
        nt4Var.setViewType(14);
        nt4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(nt4Var, eff.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(t7cVar, eff.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(nt4Var, eff.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(t7cVar, eff.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        t7cVar.setEmptyView(nt4Var);
        t7cVar.a2 = true;
        t7cVar.b2 = false;
        if (i == 0) {
            vi9 vi9Var = new vi9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
            this.d = vi9Var;
            vi9Var.h = true;
            vi9Var.d0 = true;
            vi9Var.j();
            w3c w3cVar = new w3c(context);
            this.e = w3cVar;
            int i3 = d7c.c6;
            k3a d0 = d7c.d0(d7c.v0(null, i3, false), 2, -1);
            b8c M = f8c.M(i3);
            w3cVar.setBackground(d0);
            f8c.j(w3cVar, d0, null, M, null);
            addView(w3cVar, eff.c(-2.0f, -1));
            w3c w3cVar2 = new w3c(context);
            this.f = w3cVar2;
            w3cVar2.o(2131232112, uo6.M0(2131745047, null), false);
            addView(w3cVar2, eff.c(-2.0f, -1));
            w3cVar.setOnClickListener(new ui3(this, eVar, (byte) 0));
            vi9Var.h = true;
            w3cVar2.setOnClickListener(new x91(eVar, (byte) 29));
            if (!d7c.j1()) {
                vi9Var.I(vi9Var.e[0] - 1);
                w3cVar.p(uo6.M0(2131745023, null), vi9Var, true);
                w3cVar.y += 2;
            } else {
                w3cVar.p(uo6.M0(2131745022, null), vi9Var, true);
                w3cVar.y += 2;
            }
        }
        if (!i57.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(i57.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                f64 f64Var = new f64(eVar.getCurrentAccount());
                f64Var.e = "🎨";
                f64Var.c = k8c.d("🎨");
                f64Var.d = TLRPC.ChatTheme.ofEmoticon(f64Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && d7c.Q0(string) != null) {
                    if (i4 == -1) {
                        i4 = d7c.Q0(string).j0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    c7c Q0 = d7c.Q0(string);
                    if (Q0 == null) {
                        i4 = 99;
                        string = "Blue";
                    } else {
                        i4 = Q0.c0;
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
                if (string2 != null && d7c.Q0(string2) != null) {
                    if (i6 == -1) {
                        i6 = d7c.Q0(str).j0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    c7c Q02 = d7c.Q0(string2);
                    if (Q02 == null) {
                        i6 = 0;
                        string2 = "Dark Blue";
                    } else {
                        i6 = Q02.c0;
                    }
                    sharedPreferences.edit().putString("lastDarkCustomTheme", string2).apply();
                }
                if (i6 == -1) {
                    i6 = 0;
                } else {
                    str2 = string2;
                }
                e64 e64Var = new e64();
                e64Var.a = d7c.Q0(str);
                e64Var.e = i5;
                f64Var.f.add(e64Var);
                f64Var.f.add(null);
                e64 e64Var2 = new e64();
                e64Var2.a = d7c.Q0(str2);
                e64Var2.e = i6;
                f64Var.f.add(e64Var2);
                f64Var.f.add(null);
                f64Var.n(eVar.getCurrentAccount());
                zi2 zi2Var = new zi2(f64Var);
                zi2Var.c = d7c.j1() ? 0 : 2;
                arrayList.add(zi2Var);
            }
            yi2Var.d = arrayList;
            yi2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (bi6Var = this.b) != null) {
            bi6Var.g1(i7, cn.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = d7c.I;
        this.x = d7c.j1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (d7c.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (d7c.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (d7c.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (d7c.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (d7c.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!d7c.j1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (d7c.j1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        yi2 yi2Var = this.c;
        if (yi2Var.d != null) {
            int i = 0;
            while (true) {
                int size = yi2Var.d.size();
                arrayList = yi2Var.d;
                if (i >= size) {
                    break;
                }
                ((zi2) arrayList.get(i)).c = this.r;
                i++;
            }
            yi2Var.m(0, arrayList.size());
        }
        c();
    }

    public final void b() {
        boolean z;
        int i;
        Point point = cn.q;
        if (point.y > point.x) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z) {
            return;
        }
        t7c t7cVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            bi6 bi6Var = this.b;
            if (bi6Var instanceof wh5) {
                ((wh5) bi6Var).x1(i);
            } else {
                t7cVar.setHasFixedSize(false);
                getContext();
                wh5 wh5Var = new wh5(i);
                wh5Var.O = new vi3((byte) 0);
                this.b = wh5Var;
                t7cVar.setLayoutManager(wh5Var);
            }
        } else if (this.b == null) {
            getContext();
            bi6 bi6Var2 = new bi6(0, false);
            this.b = bi6Var2;
            t7cVar.setLayoutManager(bi6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        yi2 yi2Var = this.c;
        if (yi2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= yi2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((e64) ((zi2) yi2Var.d.get(i)).a.f.get(this.r)).b;
            c7c j = ((zi2) yi2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (d7c.I.a.equals(d7c.p0(tL_theme.settings.get(((e64) ((zi2) yi2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = d7c.I.g0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    b7c b7cVar = (b7c) longSparseArray.get(tL_theme.id);
                    if (b7cVar != null && b7cVar.a == d7c.I.c0) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j != null) {
                    if (d7c.I.a.equals(j.k())) {
                        if (((e64) ((zi2) yi2Var.d.get(i)).a.f.get(this.r)).e == d7c.I.c0) {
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
            this.h = yi2Var.d.size() - 1;
        }
        for (int i2 = 0; i2 < yi2Var.d.size(); i2++) {
            zi2 zi2Var = (zi2) yi2Var.d.get(i2);
            if (i2 == this.h) {
                z = true;
            } else {
                z = false;
            }
            zi2Var.d = z;
        }
        yi2Var.E(this.h);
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
        c7c c7cVar;
        vi9 vi9Var;
        int i;
        int i2;
        if (this.c != null && (c7cVar = this.w) != null && (c7cVar != d7c.I || this.x != d7c.j1())) {
            a();
            if (this.e != null && (vi9Var = this.d) != null) {
                if (!vi9Var.m0) {
                    vi9 vi9Var2 = this.d;
                    if (d7c.j1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    vi9Var2.I(i2);
                }
                w3c w3cVar = this.e;
                if (d7c.j1()) {
                    i = 2131745022;
                } else {
                    i = 2131745023;
                }
                w3cVar.p(uo6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            vi9 vi9Var3 = this.d;
            if (vi9Var3 != null) {
                vi9Var3.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.k6, false), PorterDuff.Mode.SRC_IN));
            }
            w3c w3cVar2 = this.e;
            if (w3cVar2 != null) {
                d7c.G1(w3cVar2.getBackground(), d7c.v0(null, d7c.c6, false), true);
                this.e.g(-1, d7c.k6);
            }
            if (this.f != null) {
                int v0 = d7c.v0(null, d7c.X5, false);
                int v02 = d7c.v0(null, d7c.c6, false);
                k3a k3aVar = this.y;
                if (k09.B(k3aVar) && this.f.getBackground() == k3aVar && k3aVar.getNumberOfLayers() > 0 && (k3aVar.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) k3aVar.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        k3aVar.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    w3c w3cVar3 = this.f;
                    k3a e0 = d7c.e0(v0, v02);
                    this.y = e0;
                    w3cVar3.setBackground(e0);
                    this.H = v02;
                }
                w3c w3cVar4 = this.f;
                int i3 = d7c.k6;
                w3cVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
