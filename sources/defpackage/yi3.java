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
public final class yi3 extends LinearLayout implements e8c {
    public int H;
    public final b9c a;
    public di6 b;
    public final aj2 c;
    public final vj9 d;
    public final c5c e;
    public final c5c f;
    public int h;
    public final byte n;
    public byte r;
    public Boolean s;
    public k8c w;
    public boolean x;
    public l4a y;

    public yi3(Context context, e eVar, int i) {
        super(context);
        int i2;
        di6 di6Var;
        this.b = null;
        this.h = -1;
        this.s = null;
        this.n = i;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, mgf.c(-2.0f, -1));
        int currentAccount = eVar.getCurrentAccount();
        if (i != 0 && i != -1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        aj2 aj2Var = new aj2(currentAccount, 0L, null, i2);
        this.c = aj2Var;
        b9c b9cVar = new b9c(getContext(), null, (byte) 5);
        this.a = b9cVar;
        b9cVar.setAdapter(aj2Var);
        b9cVar.setSelectorDrawableColor(0);
        b9cVar.setClipChildren(false);
        b9cVar.setClipToPadding(false);
        b9cVar.setHasFixedSize(true);
        b9cVar.setItemAnimator(null);
        b9cVar.setNestedScrollingEnabled(false);
        b();
        b9cVar.setFocusable(false);
        b9cVar.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        b9cVar.setOnItemClickListener(new k0(this, eVar, (byte) 11));
        pt4 pt4Var = new pt4(getContext(), null);
        pt4Var.setViewType(14);
        pt4Var.setVisibility(0);
        if (i != 0 && i != -1) {
            frameLayout.addView(pt4Var, mgf.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(b9cVar, mgf.d(-1, -2.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        } else {
            frameLayout.addView(pt4Var, mgf.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
            frameLayout.addView(b9cVar, mgf.d(-1, 104.0f, 8388611, 0.0f, 8.0f, 0.0f, 8.0f));
        }
        b9cVar.setEmptyView(pt4Var);
        b9cVar.a2 = true;
        b9cVar.b2 = false;
        if (i == 0) {
            vj9 vj9Var = new vj9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
            this.d = vj9Var;
            vj9Var.h = true;
            vj9Var.d0 = true;
            vj9Var.j();
            c5c c5cVar = new c5c(context);
            this.e = c5cVar;
            int i3 = l8c.c6;
            l4a d0 = l8c.d0(l8c.v0(null, i3, false), 2, -1);
            j9c M = n9c.M(i3);
            c5cVar.setBackground(d0);
            n9c.j(c5cVar, d0, null, M, null);
            addView(c5cVar, mgf.c(-2.0f, -1));
            c5c c5cVar2 = new c5c(context);
            this.f = c5cVar2;
            c5cVar2.o(2131232112, xo6.M0(2131745044, null), false);
            addView(c5cVar2, mgf.c(-2.0f, -1));
            c5cVar.setOnClickListener(new wi3(this, eVar, (byte) 0));
            vj9Var.h = true;
            c5cVar2.setOnClickListener(new z91(eVar, (byte) 29));
            if (!l8c.j1()) {
                vj9Var.I(vj9Var.e[0] - 1);
                c5cVar.p(xo6.M0(2131745020, null), vj9Var, true);
                c5cVar.y += 2;
            } else {
                c5cVar.p(xo6.M0(2131745019, null), vj9Var, true);
                c5cVar.y += 2;
            }
        }
        if (!x57.e0(eVar.getCurrentAccount()).E0.isEmpty()) {
            ArrayList arrayList = new ArrayList(x57.e0(eVar.getCurrentAccount()).E0);
            if (i == 0) {
                h64 h64Var = new h64(eVar.getCurrentAccount());
                h64Var.e = "🎨";
                h64Var.c = s9c.d("🎨");
                h64Var.d = TLRPC.ChatTheme.ofEmoticon(h64Var.e);
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayCustomTheme", null);
                int i4 = sharedPreferences.getInt("lastDayCustomThemeAccentId", -1);
                int i5 = 99;
                String str = "Blue";
                if (string != null && l8c.Q0(string) != null) {
                    if (i4 == -1) {
                        i4 = l8c.Q0(string).j0;
                    }
                } else {
                    string = sharedPreferences.getString("lastDayTheme", "Blue");
                    k8c Q0 = l8c.Q0(string);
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
                if (string2 != null && l8c.Q0(string2) != null) {
                    if (i6 == -1) {
                        i6 = l8c.Q0(str).j0;
                    }
                } else {
                    string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    k8c Q02 = l8c.Q0(string2);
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
                g64 g64Var = new g64();
                g64Var.a = l8c.Q0(str);
                g64Var.e = i5;
                h64Var.f.add(g64Var);
                h64Var.f.add(null);
                g64 g64Var2 = new g64();
                g64Var2.a = l8c.Q0(str2);
                g64Var2.e = i6;
                h64Var.f.add(g64Var2);
                h64Var.f.add(null);
                h64Var.n(eVar.getCurrentAccount());
                bj2 bj2Var = new bj2(h64Var);
                bj2Var.c = l8c.j1() ? 0 : 2;
                arrayList.add(bj2Var);
            }
            aj2Var.d = arrayList;
            aj2Var.f();
        }
        a();
        c();
        updateColors();
        int i7 = this.h;
        if (i7 >= 0 && (di6Var = this.b) != null) {
            di6Var.g1(i7, cn.M(16.0f));
        }
    }

    public final void a() {
        ArrayList arrayList;
        byte b;
        byte b2;
        this.w = l8c.I;
        this.x = l8c.j1();
        byte b3 = 2;
        byte b4 = this.n;
        if (b4 != 0 && b4 != -1) {
            if (l8c.I.k().equals("Blue")) {
                this.r = (byte) 0;
            } else if (l8c.I.k().equals("Day")) {
                this.r = (byte) 1;
            } else if (l8c.I.k().equals("Night")) {
                this.r = (byte) 2;
            } else if (l8c.I.k().equals("Dark Blue")) {
                this.r = (byte) 3;
            } else {
                if (l8c.j1() && ((b2 = this.r) == 2 || b2 == 3)) {
                    this.r = (byte) 0;
                }
                if (!l8c.j1() && ((b = this.r) == 0 || b == 1)) {
                    this.r = (byte) 2;
                }
            }
        } else {
            if (l8c.j1()) {
                b3 = 0;
            }
            this.r = b3;
        }
        aj2 aj2Var = this.c;
        if (aj2Var.d != null) {
            int i = 0;
            while (true) {
                int size = aj2Var.d.size();
                arrayList = aj2Var.d;
                if (i >= size) {
                    break;
                }
                ((bj2) arrayList.get(i)).c = this.r;
                i++;
            }
            aj2Var.m(0, arrayList.size());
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
        b9c b9cVar = this.a;
        byte b = this.n;
        if (b != 0 && b != -1) {
            if (z) {
                i = 3;
            } else {
                i = 9;
            }
            di6 di6Var = this.b;
            if (di6Var instanceof ai5) {
                ((ai5) di6Var).x1(i);
            } else {
                b9cVar.setHasFixedSize(false);
                getContext();
                ai5 ai5Var = new ai5(i);
                ai5Var.O = new xi3((byte) 0);
                this.b = ai5Var;
                b9cVar.setLayoutManager(ai5Var);
            }
        } else if (this.b == null) {
            getContext();
            di6 di6Var2 = new di6(0, false);
            this.b = di6Var2;
            b9cVar.setLayoutManager(di6Var2);
        }
        this.s = Boolean.valueOf(z);
    }

    public final void c() {
        boolean z;
        aj2 aj2Var = this.c;
        if (aj2Var.d == null) {
            return;
        }
        this.h = -1;
        int i = 0;
        while (true) {
            if (i >= aj2Var.d.size()) {
                break;
            }
            TLRPC.TL_theme tL_theme = ((g64) ((bj2) aj2Var.d.get(i)).a.f.get(this.r)).b;
            k8c j = ((bj2) aj2Var.d.get(i)).a.j(this.r);
            if (tL_theme != null) {
                if (l8c.I.a.equals(l8c.p0(tL_theme.settings.get(((g64) ((bj2) aj2Var.d.get(i)).a.f.get(this.r)).d)))) {
                    LongSparseArray longSparseArray = l8c.I.g0;
                    if (longSparseArray == null) {
                        this.h = i;
                        break;
                    }
                    j8c j8cVar = (j8c) longSparseArray.get(tL_theme.id);
                    if (j8cVar != null && j8cVar.a == l8c.I.c0) {
                        this.h = i;
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j != null) {
                    if (l8c.I.a.equals(j.k())) {
                        if (((g64) ((bj2) aj2Var.d.get(i)).a.f.get(this.r)).e == l8c.I.c0) {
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
            this.h = aj2Var.d.size() - 1;
        }
        for (int i2 = 0; i2 < aj2Var.d.size(); i2++) {
            bj2 bj2Var = (bj2) aj2Var.d.get(i2);
            if (i2 == this.h) {
                z = true;
            } else {
                z = false;
            }
            bj2Var.d = z;
        }
        aj2Var.E(this.h);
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
        k8c k8cVar;
        vj9 vj9Var;
        int i;
        int i2;
        if (this.c != null && (k8cVar = this.w) != null && (k8cVar != l8c.I || this.x != l8c.j1())) {
            a();
            if (this.e != null && (vj9Var = this.d) != null) {
                if (!vj9Var.m0) {
                    vj9 vj9Var2 = this.d;
                    if (l8c.j1()) {
                        i2 = 0;
                    } else {
                        i2 = this.d.e[0] - 1;
                    }
                    vj9Var2.I(i2);
                }
                c5c c5cVar = this.e;
                if (l8c.j1()) {
                    i = 2131745019;
                } else {
                    i = 2131745020;
                }
                c5cVar.p(xo6.M0(i, null), this.d, true);
                this.e.y += 2;
            }
        }
        byte b = this.n;
        if (b == 0 || b == -1) {
            vj9 vj9Var3 = this.d;
            if (vj9Var3 != null) {
                vj9Var3.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.k6, false), PorterDuff.Mode.SRC_IN));
            }
            c5c c5cVar2 = this.e;
            if (c5cVar2 != null) {
                l8c.G1(c5cVar2.getBackground(), l8c.v0(null, l8c.c6, false), true);
                this.e.g(-1, l8c.k6);
            }
            if (this.f != null) {
                int v0 = l8c.v0(null, l8c.X5, false);
                int v02 = l8c.v0(null, l8c.c6, false);
                l4a l4aVar = this.y;
                if (j19.B(l4aVar) && this.f.getBackground() == l4aVar && l4aVar.getNumberOfLayers() > 0 && (l4aVar.getDrawable(0) instanceof ColorDrawable)) {
                    ((ColorDrawable) l4aVar.getDrawable(0)).setColor(v0);
                    if (v02 != this.H) {
                        this.H = v02;
                        l4aVar.setColor(ColorStateList.valueOf(v02));
                    }
                } else {
                    c5c c5cVar3 = this.f;
                    l4a e0 = l8c.e0(v0, v02);
                    this.y = e0;
                    c5cVar3.setBackground(e0);
                    this.H = v02;
                }
                c5c c5cVar4 = this.f;
                int i3 = l8c.k6;
                c5cVar4.g(i3, i3);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
